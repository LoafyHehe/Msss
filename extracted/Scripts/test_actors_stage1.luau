--!nocheck
--!nolint

-- Stage 1: proves the actor VM-state enumeration works before any
-- marshalling is built on top of it. If VmStatesList (0x550) or the
-- state decrypt is wrong, everything here reports 0 and nothing below
-- Stage 1 is worth writing yet.

local pass, fail = 0, 0

local function ok(m) pass += 1 print("  [PASS] " .. m) end
local function bad(m, d) fail += 1 print("  [FAIL] " .. m .. (d and (" — " .. tostring(d)) or "")) end
local function check(m, c, d) if c then ok(m) else bad(m, d) end end
local function section(n) print(("\n===== %s ====="):format(n)) end

section("globals")
for _, g in ipairs({ "getactors", "getactorthreads", "isparallel" }) do
    check(g .. " exists", type(getgenv()[g] or _G[g]) == "function")
end

if type(getactors) ~= "function" then
    print("\naborting — getactors missing")
    return
end

-- enumeration ---------------------------------------------------------
section("getactors()")

local okA, actors = pcall(getactors)
if not okA then
    bad("getactors() did not error", actors)
    return
end

check("returns a table", type(actors) == "table", type(actors))
print(("      #actors = %d"):format(#actors))

-- Always walk the tree, so a 0 result distinguishes "offset wrong" from
-- "this place simply has no Actor instances".
local walked = {}
for _, d in ipairs(game:GetDescendants()) do
    if d:IsA("Actor") then table.insert(walked, d) end
end
print(("      actors found by tree walk = %d"):format(#walked))

if #walked == 0 then
    print("      -> place has NO Actors; getactors()==0 is CORRECT here")
else
    print("      -> place HAS Actors; getactors() must be non-zero")
end

if #actors == 0 then
    if #walked == 0 then
        print("  [SKIP] found at least one actor — place has no Actor instances")
    else
        bad("found at least one actor",
            ("tree walk sees %d Actor(s) but getactors() returned 0"):format(#walked))
    end
else
    ok("found at least one actor")

    local allInstances, allActorClass = true, true
    for _, a in ipairs(actors) do
        if typeof(a) ~= "Instance" then allInstances = false end
        if typeof(a) == "Instance" and not a:IsA("Actor") then allActorClass = false end
    end
    check("every entry is an Instance", allInstances)
    check("every entry IsA(\"Actor\")", allActorClass)

    if #walked > 0 then
        local matched = 0
        for _, w in ipairs(walked) do
            for _, a in ipairs(actors) do
                if a == w then
                    matched += 1
                    break
                end
            end
        end
        print(("      matched %d/%d walked actors"):format(matched, #walked))
        check("getactors() entries compare equal to walked Actor instances", matched > 0,
            "no overlap — instances are being pushed on the wrong VM or not translated")
    end

    local dupes = false
    for i = 1, #actors do
        for j = i + 1, #actors do
            if actors[i] == actors[j] then dupes = true end
        end
    end
    check("no duplicate actors returned", not dupes)

    local second = getactors()
    check("repeat call returns the same count", #second == #actors,
        ("%d vs %d"):format(#second, #actors))

    if #second > 0 and #actors > 0 then
        check("repeat call preserves identity", second[1] == actors[1])
    end
end

-- threads -------------------------------------------------------------
section("getactorthreads()")

if type(getactorthreads) == "function" then
    local okT, threads = pcall(getactorthreads)
    if not okT then
        bad("getactorthreads() did not error", threads)
    else
        check("returns a table", type(threads) == "table", type(threads))
        print(("      #threads = %d"):format(#threads))

        local allThreads = true
        for _, t in ipairs(threads) do
            if type(t) ~= "thread" then allThreads = false end
        end
        check("every entry is a thread", allThreads)
        check("thread count >= actor count", #threads >= #actors,
            ("%d threads vs %d actors"):format(#threads, #actors))
    end
else
    bad("getactorthreads missing")
end

-- isparallel ----------------------------------------------------------
section("isparallel()")

local okP, parallel = pcall(isparallel)
if not okP then
    bad("isparallel() did not error", parallel)
else
    check("returns a boolean", type(parallel) == "boolean", type(parallel))
    check("false on this serial executor thread", parallel == false, tostring(parallel))
end

local okP2, p2 = pcall(function()
    local out
    local c
    c = game:GetService("RunService").Heartbeat:Connect(function()
        c:Disconnect()
        out = isparallel()
    end)
    local deadline = os.clock() + 5
    while out == nil and os.clock() < deadline do task.wait() end
    return out
end)

if okP2 and type(p2) == "boolean" then
    check("false inside a Heartbeat callback too", p2 == false, tostring(p2))
else
    print("  [SKIP] Heartbeat isparallel probe — " .. tostring(p2))
end

-- summary -------------------------------------------------------------
section("SUMMARY")
print(("passed = %d"):format(pass))
print(("failed = %d"):format(fail))

if #actors == 0 then
    print("\nNOTE: 0 actors. Run this in a place that HAS Actor instances")
    print("(the sUNC test place does). If the tree walk above also found 0,")
    print("the offset is fine and the place just has none.")
end

print("\ndone")
