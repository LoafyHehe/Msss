--!nocheck
--!nolint

-- Tests getcallbackvalue / getcallbackmember.
--
-- The resolver no longer branches on a descriptor family. It reads the int32
-- member offset at descriptor+CallbackMember and tries the interpretations the
-- client itself uses (setGenericCallback, sub_1619A50):
--
--     instance + member
--     instance + member - AsyncMember      (subobject bias)
--     member                               (absolute; the !object case)
--
-- then walks both capture layouts, and accepts a result only if it terminates
-- at a LiveLuaRef whose lua_State belongs to OUR global_State.
--
-- What that means for testing: the interesting question is no longer "does the
-- family flag get read correctly", it is "does the candidate walk resolve, and
-- does it ever resolve to the WRONG thing". So the identity checks matter more
-- than coverage of any one callback type -- a walk that lands somewhere bogus
-- would return a function that is not the one we assigned.

local pass, fail = 0, 0
local lines = {}

local function log(s)
    table.insert(lines, s)
    print(s)
end

local function check(name, ok, detail)
    if ok then
        pass += 1
        log(("  [ok]   %s"):format(name))
    else
        fail += 1
        log(("  [FAIL] %s -- %s"):format(name, tostring(detail)))
    end
end

assert(getcallbackvalue, "getcallbackvalue missing")
check("getcallbackmember alias", getcallbackmember ~= nil, "alias not registered")

-- assign a fresh closure, read it back, require IDENTITY, restore
local function roundTrip(label, inst, member)
    local marker = function() return "marker" end

    local okSet, setErr = pcall(function() inst[member] = marker end)
    if not okSet then
        log(("  [skip] %s.%s -- cannot assign: %s"):format(label, member, tostring(setErr)))
        return nil
    end

    local okGet, got = pcall(getcallbackvalue, inst, member)
    if not okGet then
        check(("%s.%s"):format(label, member), false, "errored: " .. tostring(got))
    elseif got == nil then
        check(("%s.%s"):format(label, member), false, "returned nil -- walk did not resolve")
    else
        check(("%s.%s"):format(label, member), got == marker,
            "returned a DIFFERENT function -- walk resolved to the wrong place")
    end

    pcall(function() inst[member] = nil end)
    return okGet and got or nil
end

--------------------------------------------------------------- instance-level

log("=== instance callbacks ===")

do
    roundTrip("BindableFunction", Instance.new("BindableFunction"), "OnInvoke")
    roundTrip("RemoteFunction",   Instance.new("RemoteFunction"),   "OnClientInvoke")
end

-- unset must be nil, not a stale or garbage function
do
    local bf = Instance.new("BindableFunction")
    local ok, got = pcall(getcallbackvalue, bf, "OnInvoke")
    check("unset callback -> nil", ok and got == nil,
        ok and ("returned " .. tostring(got)) or got)
end

-- the returned closure must really be ours: callable, correct upvalues
do
    local bf = Instance.new("BindableFunction")
    local captured = "upvalue-intact"
    bf.OnInvoke = function(n) return captured .. ":" .. tostring(n) end

    local ok, got = pcall(getcallbackvalue, bf, "OnInvoke")
    if ok and type(got) == "function" then
        local okCall, result = pcall(got, 42)
        check("returned closure keeps upvalues",
            okCall and result == "upvalue-intact:42", tostring(result))
    else
        check("returned closure keeps upvalues", false, "did not get a function")
    end
end

-- must track reassignment rather than returning the first one
do
    local bf = Instance.new("BindableFunction")
    local first  = function() return 1 end
    local second = function() return 2 end

    bf.OnInvoke = first
    local _, a = pcall(getcallbackvalue, bf, "OnInvoke")
    bf.OnInvoke = second
    local _, b = pcall(getcallbackvalue, bf, "OnInvoke")

    check("reassignment tracked", a == first and b == second,
        ("first=%s second=%s"):format(tostring(a == first), tostring(b == second)))
end

-- two instances must not bleed into each other
do
    local x, y = Instance.new("BindableFunction"), Instance.new("BindableFunction")
    local fx = function() return "x" end
    local fy = function() return "y" end
    x.OnInvoke, y.OnInvoke = fx, fy

    local _, gx = pcall(getcallbackvalue, x, "OnInvoke")
    local _, gy = pcall(getcallbackvalue, y, "OnInvoke")

    check("per-instance isolation", gx == fx and gy == fy,
        ("x=%s y=%s"):format(tostring(gx == fx), tostring(gy == fy)))
end

---------------------------------------------------------------- service-level

log("")
log("=== service callbacks (other descriptor families) ===")
log("  these exercise the bias / absolute interpretations")

local services = {
    { "AdService",       "OnImmersiveBrandedAdDisclosureButtonActivated" },
    { "TextChatService", "OnIncomingMessage" },
    { "TextChatService", "OnBubbleAdded" },
    { "TextChatService", "OnChatWindowAdded" },
}

local serviceResolved = 0

for _, entry in ipairs(services) do
    local svcName, member = entry[1], entry[2]

    local okSvc, svc = pcall(game.GetService, game, svcName)
    if not okSvc or not svc then
        log(("  [skip] %s.%s -- service unavailable"):format(svcName, member))
        continue
    end

    if roundTrip(svcName, svc, member) ~= nil then
        serviceResolved += 1
    end
end

if serviceResolved == 0 then
    log("  note: no service callback resolved. Not necessarily a bug -- these may")
    log("  be unassignable from a LocalScript. Reaching here without a crash means")
    log("  no candidate interpretation walked into bad memory.")
end

--------------------------------------------------------------------- rejection

log("")
log("=== rejection ===")

do
    local bf = Instance.new("BindableFunction")
    local part = Instance.new("Part")

    local okProp, errProp = pcall(getcallbackvalue, bf, "Name")
    check("property rejected",
        not okProp and tostring(errProp):find("not a callback") ~= nil, tostring(errProp))

    local okEvt, errEvt = pcall(getcallbackvalue, part, "Changed")
    check("event rejected",
        not okEvt and tostring(errEvt):find("not a callback") ~= nil, tostring(errEvt))

    check("method rejected", not pcall(getcallbackvalue, part, "GetChildren"), "should error")

    local okUnknown, unknownVal = pcall(getcallbackvalue, bf, "NoSuchMember")
    check("unknown member -> nil", okUnknown and unknownVal == nil, tostring(unknownVal))

    check("non-instance arg 1 rejected", not pcall(getcallbackvalue, "nope", "OnInvoke"), "should error")
    check("non-string arg 2 rejected",  not pcall(getcallbackvalue, bf, 123), "should error")
end

----------------------------------------------------------------------- stress

log("")
log("=== stress ===")

do
    local bf = Instance.new("BindableFunction")
    local bad = 0

    for i = 1, 300 do
        local f = function() return i end
        bf.OnInvoke = f
        local ok, got = pcall(getcallbackvalue, bf, "OnInvoke")
        if not ok or got ~= f then bad += 1 end
    end

    check("300 assign/read cycles", bad == 0, bad .. " mismatched")
end

do
    local bad = 0
    for i = 1, 200 do
        local bf = Instance.new("BindableFunction")
        local f = function() return i end
        bf.OnInvoke = f
        local ok, got = pcall(getcallbackvalue, bf, "OnInvoke")
        if not ok or got ~= f then bad += 1 end
    end
    check("200 distinct instances", bad == 0, bad .. " mismatched")
end

--------------------------------------------------------------------- summary

log("")
log(("=== %d passed, %d failed ==="):format(pass, fail))

if writefile then
    writefile("test_getcallbackvalue.txt", table.concat(lines, "\n"))
    print("written -> test_getcallbackvalue.txt")
end
