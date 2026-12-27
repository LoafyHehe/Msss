--!nocheck

local RunService = game:GetService("RunService")

local URL = "https://raw.githubusercontent.com/unified-naming-convention/NamingStandard/main/README.md"
local BAD = "https://this.host.does.not.exist.invalid/nope"

local stats = { ok = 0, err = 0, notYieldable = 0 }
local errorSamples = {}

local function record(ok, err)
    if ok then
        stats.ok += 1
        return
    end

    stats.err += 1
    local msg = tostring(err)
    if msg:find("not yieldable") or msg:find("cannot resume") then
        stats.notYieldable += 1
    end
    if #errorSamples < 8 then
        table.insert(errorSamples, msg)
    end
end

local function yielder()
    return HttpGet(URL)
end

local function section(name)
    print(("\n===== %s ====="):format(name))
end

local function waitFor(pred, seconds)
    local deadline = os.clock() + (seconds or 20)
    while not pred() and os.clock() < deadline do
        task.wait()
    end
    return pred()
end

-- A ------------------------------------------------------------------
section("A: baseline single yield")
local t0 = os.clock()
local ok, res = pcall(yielder)
record(ok, res)
print(("ok=%s  %.0fms  %d bytes"):format(tostring(ok), (os.clock() - t0) * 1000,
    ok and #res or 0))

if not ok then
    print("baseline failed, aborting: " .. tostring(res))
    return
end

-- B ------------------------------------------------------------------
section("B: 25 concurrent yields via task.spawn")
local doneB = 0
for _ = 1, 25 do
    task.spawn(function()
        record(pcall(yielder))
        doneB += 1
    end)
end
print("all resumed =", waitFor(function() return doneB >= 25 end, 30), "count =", doneB)

-- C ------------------------------------------------------------------
section("C: yields from engine callbacks (the 'not yieldable' case)")
local doneC = 0
local conns = {}

for _, sig in { RunService.Heartbeat, RunService.RenderStepped, RunService.Stepped } do
    local fired = false
    local c
    c = sig:Connect(function()
        if fired then return end
        fired = true
        c:Disconnect()
        record(pcall(yielder))
        doneC += 1
    end)
    table.insert(conns, c)
end

print("engine-callback yields resumed =", waitFor(function() return doneC >= 3 end, 30),
    "count =", doneC, "/3")
for _, c in conns do
    if c.Connected then c:Disconnect() end
end

-- D ------------------------------------------------------------------
section("D: nested yields (yield inside a resumed thread)")
local doneD = false
task.spawn(function()
    record(pcall(function()
        yielder()
        yielder()
        yielder()
        return true
    end))
    doneD = true
end)
print("nested chain finished =", waitFor(function() return doneD end, 40))

-- E ------------------------------------------------------------------
section("E: error propagation from a yielding call")
local okE, errE = pcall(function() return HttpGet(BAD) end)
print("bad url rejected =", not okE)
print("error =", tostring(errE):sub(1, 120))
if okE then record(false, "bad url did not error") end

local stillAlive = pcall(yielder)
print("VM still usable after a yield error =", stillAlive)
record(stillAlive, "post-error yield failed")

-- F ------------------------------------------------------------------
section("F: yield inside coroutine.create + resume")
local co = coroutine.create(function()
    return HttpGet(URL)
end)
local okF, resF = coroutine.resume(co)
local statusF = coroutine.status(co)
print("resume returned =", okF, "status =", statusF)

if statusF == "suspended" then
    print("waiting for the yielded coroutine to finish...")
    print("finished =", waitFor(function() return coroutine.status(co) == "dead" end, 30),
        "final status =", coroutine.status(co))
else
    record(okF, resF)
end

-- G ------------------------------------------------------------------
section("G: 40 rapid sequential yields")
local t1 = os.clock()
for _ = 1, 40 do
    record(pcall(yielder))
end
print(("40 sequential in %.1fs (%.0fms each)"):format(
    os.clock() - t1, (os.clock() - t1) * 1000 / 40))

-- H ------------------------------------------------------------------
section("H: interleaved good and bad, 20 pairs")
local doneH = 0
for i = 1, 20 do
    task.spawn(function()
        record(pcall(function() return HttpGet(i % 2 == 0 and BAD or URL) end))
        doneH += 1
    end)
end
waitFor(function() return doneH >= 20 end, 40)
print("interleaved finished =", doneH, "/20")

-- I ------------------------------------------------------------------
section("I: yield then immediately disconnect the calling context")
local doneI = false
task.spawn(function()
    local c
    c = RunService.Heartbeat:Connect(function()
        c:Disconnect()
        task.spawn(function()
            record(pcall(yielder))
            doneI = true
        end)
    end)
end)
print("finished =", waitFor(function() return doneI end, 30))

-- summary ------------------------------------------------------------
section("SUMMARY")
print(("ok            = %d"):format(stats.ok))
print(("errors        = %d"):format(stats.err))
print(("not yieldable = %d   <-- must be 0"):format(stats.notYieldable))

if #errorSamples > 0 then
    print("\nerror samples:")
    for _, e in errorSamples do
        print("  " .. e:sub(1, 140))
    end
end

print("\ndone")
