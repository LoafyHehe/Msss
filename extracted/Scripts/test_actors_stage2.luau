--!nocheck
--!nolint

-- Stage 2: run_on_actor + cross-VM marshalling.
-- Mirrors the sUNC assertions: fresh table identity, translated Instances,
-- exact vararg count, executor globals reachable inside the actor.

local pass, fail = 0, 0

local function ok(m) pass += 1 print("  [PASS] " .. m) end
local function bad(m, d) fail += 1 print("  [FAIL] " .. m .. (d and (" — " .. tostring(d)) or "")) end
local function check(m, c, d) if c then ok(m) else bad(m, d) end end
local function section(n) print(("\n===== %s ====="):format(n)) end

section("prerequisites")
for _, g in ipairs({ "getactors", "run_on_actor" }) do
    check(g .. " exists", type(getgenv()[g] or _G[g]) == "function")
end

if type(run_on_actor) ~= "function" or type(getactors) ~= "function" then
    print("\naborting — missing globals")
    return
end

-- Prefer a LIVE game actor. StarterPlayerScripts holds templates that are
-- copied into PlayerScripts at runtime; a template never executes, so it has
-- no VM and can never be dispatched to. Taking getactors()[1] blindly picks
-- one and makes every dispatch look broken.
local actor
for _, a in ipairs(getactors()) do
    if not a:GetFullName():find("^StarterPlayer") then
        actor = a
        break
    end
end

local ownActor = false

if not actor then
    actor = Instance.new("Actor")
    actor.Parent = workspace
    ownActor = true

    -- An Actor with no script has no VM, so give it one and let it register.
    local s = Instance.new("Script")
    s.Parent = actor
    task.wait(0.3)

    local found = false
    for _, a in ipairs(getactors()) do
        if a == actor then
            found = true
            break
        end
    end
    check("freshly created Actor becomes enumerable", found,
        "getactors() never saw it — an Actor may need a running script first")
    if not found then
        for _, a in ipairs(getactors()) do
            if not a:GetFullName():find("^StarterPlayer") then
                actor = a
                break
            end
        end
    end
end

if not actor then
    print("\naborting — no usable actor")
    return
end

print("      using actor: " .. tostring(actor:GetFullName()))

local bin = Instance.new("Folder")
bin.Name = "VEL_ACTOR_TEST_" .. tostring(math.random(100000, 999999))
bin.Parent = workspace

local function waitAttr(name, seconds)
    local deadline = os.clock() + (seconds or 3)
    while os.clock() < deadline do
        local v = workspace:GetAttribute(name)
        if v ~= nil then
            workspace:SetAttribute(name, nil)
            return v
        end
        task.wait()
    end
    return nil
end

-- 1 -------------------------------------------------------------------
section("1: it runs at all")

local okRun, err = pcall(run_on_actor, actor, [[
    workspace:SetAttribute("VEL_A1", true)
]])

check("run_on_actor did not error", okRun, err)
check("chunk executed inside the actor", waitAttr("VEL_A1") == true,
    "no attribute written — the chunk never ran")

-- 2 -------------------------------------------------------------------
section("2: single table argument")

local okT, errT = pcall(run_on_actor, actor, [[
    local t = ...
    workspace:SetAttribute("VEL_A2", type(t) == "table")
]], {})

check("run_on_actor accepts a table arg", okT, errT)
check("actor received it as a table", waitAttr("VEL_A2") == true)

-- 3 -------------------------------------------------------------------
section("3: xref semantics + vararg count")

local probe = {}
local payload = {
    GAME = game,
    TABLE = probe,
    TABLE_STR = tostring(probe),
}

local okX, errX = pcall(run_on_actor, actor, [[
    local data = ({...})[1]
    local verdict

    if not data or type(data) ~= "table" then
        verdict = "ONE_ARG"
    elseif tostring(data.TABLE) == data.TABLE_STR then
        verdict = "SAME_XREF"
    elseif data.GAME ~= game then
        verdict = "GAME_XREF"
    elseif select("#", ...) ~= 5 then
        verdict = "MULTI_ARGS(" .. tostring(select("#", ...)) .. ")"
    else
        verdict = "SUCCESS"
    end

    workspace:SetAttribute("VEL_A3", verdict)
]], payload, 1, 2, 3, 4)

check("run_on_actor did not error", okX, errX)

local verdict = waitAttr("VEL_A3")
print("      verdict = " .. tostring(verdict))

if verdict == "SUCCESS" then
    ok("tables deep-copied, Instances translated, 5 varargs preserved")
elseif verdict == "SAME_XREF" then
    bad("tables must deep-copy", "actor saw the SAME table identity as this VM")
elseif verdict == "GAME_XREF" then
    bad("Instances must translate", "data.GAME ~= game inside the actor")
elseif verdict == "ONE_ARG" then
    bad("single argument lost", "first vararg was not the payload table")
elseif verdict and verdict:find("MULTI_ARGS") then
    bad("vararg count wrong", verdict .. " — expected 5")
else
    bad("chunk produced no verdict", tostring(verdict))
end

-- 4 -------------------------------------------------------------------
section("4: cycles and shared subtables survive")

local shared = { tag = "shared" }
local cyclic = { a = shared, b = shared }
cyclic.self = cyclic

local okC, errC = pcall(run_on_actor, actor, [[
    local t = ...
    workspace:SetAttribute("VEL_A4",
        (t.a == t.b) and (t.self == t) and (t.a.tag == "shared"))
]], cyclic)

check("run_on_actor accepted a cyclic table", okC, errC)
check("t.a == t.b, t.self == t, contents intact", waitAttr("VEL_A4") == true,
    "shared/cyclic references were not preserved")

-- 5 -------------------------------------------------------------------
section("5: trailing nils")

local okN, errN = pcall(run_on_actor, actor, [[
    workspace:SetAttribute("VEL_A5", select("#", ...))
]], 1, nil, nil)

check("run_on_actor accepted trailing nils", okN, errN)
local n = waitAttr("VEL_A5")
check("select('#', ...) == 3 with trailing nils", n == 3, tostring(n))

-- 6 -------------------------------------------------------------------
section("6: executor globals reachable in the actor")

local okG, errG = pcall(run_on_actor, actor, [[
    workspace:SetAttribute("VEL_A6",
        type(getgenv) == "function" and type(loadstring) == "function")
]])

check("run_on_actor did not error", okG, errG)
check("getgenv + loadstring present inside the actor", waitAttr("VEL_A6") == true,
    "transferGlobals did not reach the actor VM")

local okL, errL = pcall(run_on_actor, actor, [[
    local f = loadstring("return 1 + 1")
    workspace:SetAttribute("VEL_A6B", f ~= nil and f() == 2)
]])

check("run_on_actor did not error", okL, errL)
check("our loadstring works inside the actor (Roblox's is neutered)",
    waitAttr("VEL_A6B") == true)

-- 7 -------------------------------------------------------------------
section("7: isparallel inside a desynchronized actor thread")

local okP, errP = pcall(run_on_actor, actor, [[
    local onEntry = isparallel()
    task.desynchronize()
    local afterDesync = isparallel()
    task.synchronize()
    workspace:SetAttribute("VEL_A7", tostring(onEntry) .. "/" .. tostring(afterDesync))
]])

check("run_on_actor did not error", okP, errP)

local state = waitAttr("VEL_A7", 5)
print("      isparallel() on entry / after desynchronize = " .. tostring(state))

if state == nil then
    bad("actor reported its parallel state", "no attribute written")
else
    local onEntry, afterDesync = state:match("^(%a+)/(%a+)$")
    check("isparallel() returns a boolean inside the actor",
        onEntry ~= nil and afterDesync ~= nil, state)
    check("isparallel() is true in a desynchronized actor thread",
        afterDesync == "true",
        "the ScriptContext parallel chain may be wrong")

    if onEntry == "true" then
        print("      -> actor threads are already parallel on entry")
    else
        print("      -> actor thread entered serial; only desynchronize flips it")
    end
end

-- 8 -------------------------------------------------------------------
section("8: repeated dispatch is stable")

local okR = true
for i = 1, 5 do
    local o = pcall(run_on_actor, actor, [[
        workspace:SetAttribute("VEL_A8", (workspace:GetAttribute("VEL_A8") or 0) + 1)
    ]])
    if not o then okR = false end
end
task.wait(0.4)

local count = workspace:GetAttribute("VEL_A8")
workspace:SetAttribute("VEL_A8", nil)

check("5 back-to-back dispatches all succeeded", okR)
check("all 5 ran", count == 5, tostring(count))

-- 9 -------------------------------------------------------------------
section("9: bad input is rejected cleanly")

check("empty source rejected", not pcall(run_on_actor, actor, ""))
check("non-Actor first arg rejected", not pcall(run_on_actor, workspace, "print(1)"))
check("missing source rejected", not pcall(run_on_actor, actor))

-- cleanup --------------------------------------------------------------
bin:Destroy()
if ownActor and actor and actor.Parent then actor:Destroy() end

section("SUMMARY")
print(("passed = %d"):format(pass))
print(("failed = %d"):format(fail))
print("\ndone")
