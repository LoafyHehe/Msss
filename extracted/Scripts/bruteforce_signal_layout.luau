--!nocheck
--!nolint

local RunService = game:GetService("RunService")
local Players = game:GetService("Players")
local UIS = game:GetService("UserInputService")

local LOG = "bruteforce_signal.log"
local buffered = ""

local function w(s)
    buffered = buffered .. s .. "\n"
    if writefile then pcall(writefile, LOG, buffered) end
    print(s)
end

if type(bruteforce_signal_layout) ~= "function" then
    w("[!] bruteforce_signal_layout is not registered — rebuild with VEL_SIGNAL_BRUTEFORCE defined")
    return
end

local probes = {
    { name = "RunService.Heartbeat",     sig = RunService.Heartbeat,     expect = { "deltaTime" } },
    { name = "RunService.Stepped",       sig = RunService.Stepped,       expect = { "time", "deltaTime" } },
    { name = "RunService.RenderStepped", sig = RunService.RenderStepped, expect = { "deltaTime" } },
    { name = "Players.PlayerAdded",      sig = Players.PlayerAdded,      expect = { "player" } },
    { name = "UIS.InputBegan",           sig = UIS.InputBegan,           expect = { "input", "gameProcessedEvent" } },
    { name = "workspace.ChildAdded",     sig = workspace.ChildAdded,     expect = { "child" } },
    { name = "Part.Touched",             sig = Instance.new("Part").Touched, expect = { "otherPart" } },
}

local function key(c)
    return string.format(
        "base=0x%X stride=0x%X name=0x%X type=0x%X tname=0x%X",
        c.base, c.stride, c.nameOffset, c.typeOffset, c.typeNameOffset)
end

w("=========================================================")
w("bruteforce_signal_layout — cross-probe agreement search")
w("=========================================================")

local tally = {}

for _, probe in ipairs(probes) do
    w("")
    w(("--- %s  expect { %s } ---"):format(probe.name, table.concat(probe.expect, ", ")))

    local ok, results = pcall(bruteforce_signal_layout, probe.sig, probe.expect)
    if not ok then
        w("  errored: " .. tostring(results))
        continue
    end
    if type(results) ~= "table" or #results == 0 then
        w("  no candidates")
        continue
    end

    for i = 1, math.min(3, #results) do
        local c = results[i]
        local k = key(c)

        local entry = tally[k]
        if not entry then
            entry = { total = 0, hits = 0, probes = {}, cfg = c }
            tally[k] = entry
        end
        entry.total = entry.total + c.score
        entry.hits = entry.hits + 1
        table.insert(entry.probes, probe.name)

        w(("  #%d score=%-5d argc=%d  %s"):format(i, c.score, c.argCount, k))
        w(("      names = { %s }"):format(table.concat(c.names, ", ")))
        w(("      types = { %s }"):format(table.concat(c.types, ", ")))
    end
end

local ranked = {}
for k, v in pairs(tally) do
    table.insert(ranked, { key = k, entry = v })
end

table.sort(ranked, function(a, b)
    if a.entry.hits ~= b.entry.hits then return a.entry.hits > b.entry.hits end
    return a.entry.total > b.entry.total
end)

w("")
w("=========================================================")
w("AGREEMENT RANKING (hits across probes, then total score)")
w("=========================================================")

for i = 1, math.min(8, #ranked) do
    local r = ranked[i]
    w(("#%d  hits=%d/%d  total=%d"):format(i, r.entry.hits, #probes, r.entry.total))
    w("     " .. r.key)
    w("     agreed on: " .. table.concat(r.entry.probes, ", "))
end

if #ranked > 0 then
    local best = ranked[1]
    w("")
    w("WINNER — paste into vendor/include/Roblox/Update/Client/Offsets.h:")
    w(("  EventDescriptor::ArgumentsA = 0x%X"):format(best.entry.cfg.base))
    w(("  SignatureArgument::Name     = 0x%X"):format(best.entry.cfg.nameOffset))
    w(("  SignatureArgument::Type     = 0x%X"):format(best.entry.cfg.typeOffset))
    w(("  SignatureArgument::StrideA  = 0x%X"):format(best.entry.cfg.stride))
    w(("  ReflectionType::Name        = 0x%X"):format(best.entry.cfg.typeNameOffset))

    if best.entry.hits < 2 then
        w("")
        w("[!] winner agreed on only ONE probe — do not trust it, widen the sweep or add probes")
    end
end

w("")
w("done — log at " .. LOG)
