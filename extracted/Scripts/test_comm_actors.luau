--!nocheck
--!nolint

local pass, fail, skipped = 0, 0, 0

local function ok(m) pass += 1 print("  [PASS] " .. m) end
local function bad(m, d) fail += 1 print("  [FAIL] " .. m .. (d ~= nil and ("  -> " .. tostring(d)) or "")) end
local function check(m, c, d) if c then ok(m) else bad(m, d) end end
local function skip(m, d) skipped += 1 print("  [SKIP] " .. m .. (d ~= nil and ("  -> " .. tostring(d)) or "")) end
local function note(m, v) print(("  [NOTE] %s = %s"):format(m, tostring(v))) end
local function section(n) print(("\n===== %s ====="):format(n)) end

local function waitFor(fn, timeout)
    local deadline = os.clock() + (timeout or 5)
    repeat
        local v = fn()
        if v ~= nil and v ~= false then return v end
        task.wait(0.05)
    until os.clock() >= deadline
    return nil
end

section("preflight")
for _, g in ipairs({ "create_comm_channel", "get_comm_channel", "run_on_actor", "getactors" }) do
    check(g .. " exists", type(getgenv()[g] or _G[g]) == "function")
end
if type(create_comm_channel) ~= "function" or type(run_on_actor) ~= "function"
    or type(getactors) ~= "function" then
    print("\naborting -- missing api")
    return
end

local okA, actors = pcall(getactors)
if not okA then
    bad("getactors() raised", actors)
    return
end

local walked = 0
for _, d in ipairs(game:GetDescendants()) do
    if d:IsA("Actor") then walked += 1 end
end
note("getactors() count", #actors)
note("Actor instances in tree", walked)

if #actors == 0 then
    if walked == 0 then
        skip("cross-actor comm", "this place has NO Actor instances -- run in a place that does")
    else
        bad("getactors() found none but the tree has Actors", walked)
    end
    print(("\n===== SUMMARY =====\npassed = %d  failed = %d  skipped = %d"):format(pass, fail, skipped))
    return
end

local actor = actors[1]
note("using actor", actor:GetFullName())

section("setup")
local old = workspace:FindFirstChild("VelCommActorProbe")
if old then old:Destroy() end

local marker = Instance.new("Folder")
marker.Name = "VelCommActorProbe"
marker.Parent = workspace

local id, chan = create_comm_channel()
chan.Name = "VelChan_" .. tostring(id)
check("channel created", typeof(chan) == "Instance" and chan.ClassName == "BindableEvent", typeof(chan))
note("channel id", id)
note("channel tag name", chan.Name)

section("A: the actor VM resolves the SAME channel Instance")

local srcA = [==[
local id, marker, tag = ...
local function report(k, v) pcall(function() marker:SetAttribute(k, v) end) end

report("ran", true)

local good, err = pcall(function()
    report("hasGetter", type(get_comm_channel) == "function")

    local chan = get_comm_channel(id)
    report("gotChannel", chan ~= nil)
    if chan == nil then return end

    report("typeofChannel", typeof(chan))
    report("className", tostring(chan.ClassName))
    report("nameMatches", chan.Name == tag)

    chan.Event:Connect(function(v)
        report("mainToActor", v)
    end)
    report("connected", true)
end)

if not good then report("err", tostring(err)) end
report("done", true)
]==]

local dispatched, dispErr = pcall(run_on_actor, actor, srcA, id, marker, chan.Name)
check("run_on_actor dispatched", dispatched, dispErr)

if not dispatched then
    marker:Destroy()
    print(("\n===== SUMMARY =====\npassed = %d  failed = %d  skipped = %d"):format(pass, fail, skipped))
    return
end

local ran = waitFor(function() return marker:GetAttribute("done") end, 8)
check("actor chunk ran", ran == true, "no 'done' attribute within 8s")

if marker:GetAttribute("err") then
    bad("actor chunk raised", marker:GetAttribute("err"))
end

if ran then
    check("get_comm_channel exists in the actor VM", marker:GetAttribute("hasGetter") == true,
        marker:GetAttribute("hasGetter"))
    check("actor resolved the channel", marker:GetAttribute("gotChannel") == true,
        marker:GetAttribute("gotChannel"))
    check("actor sees it as an Instance", marker:GetAttribute("typeofChannel") == "Instance",
        marker:GetAttribute("typeofChannel"))
    check("actor sees ClassName BindableEvent", marker:GetAttribute("className") == "BindableEvent",
        marker:GetAttribute("className"))
    check("SAME underlying Instance (name tag matches)", marker:GetAttribute("nameMatches") == true,
        marker:GetAttribute("nameMatches"))
    check("actor connected a listener", marker:GetAttribute("connected") == true,
        marker:GetAttribute("connected"))
end

section("B: main VM :Fire -> actor VM listener")

if marker:GetAttribute("connected") ~= true then
    skip("main -> actor delivery", "actor never connected")
else
    chan:Fire(12345)
    local delivered = waitFor(function() return marker:GetAttribute("mainToActor") end, 5)
    check("actor listener received the main VM's Fire", delivered == 12345,
        delivered == nil and "nothing within 5s (actor isolation?)" or delivered)
end

section("C: actor VM :Fire -> main VM listener")

local id2, chan2 = create_comm_channel()
local mainGot = nil
local c2 = chan2.Event:Connect(function(v) mainGot = v end)

local srcC = [==[
local id2, marker = ...
local good, err = pcall(function()
    local chan2 = get_comm_channel(id2)
    if chan2 == nil then
        pcall(function() marker:SetAttribute("cGotChannel", false) end)
        return
    end
    pcall(function() marker:SetAttribute("cGotChannel", true) end)
    chan2:Fire("fromActor")
end)
if not good then pcall(function() marker:SetAttribute("cErr", tostring(err)) end) end
pcall(function() marker:SetAttribute("cDone", true) end)
]==]

local dispatched2, dispErr2 = pcall(run_on_actor, actor, srcC, id2, marker)
check("second dispatch ok", dispatched2, dispErr2)

if dispatched2 then
    local cDone = waitFor(function() return marker:GetAttribute("cDone") end, 8)
    check("actor fire-chunk ran", cDone == true, "no 'cDone' within 8s")
    if marker:GetAttribute("cErr") then
        bad("actor fire-chunk raised", marker:GetAttribute("cErr"))
    end
    check("actor resolved the second channel", marker:GetAttribute("cGotChannel") == true,
        marker:GetAttribute("cGotChannel"))

    local back = waitFor(function() return mainGot end, 5)
    check("main VM listener received the actor's Fire", back == "fromActor",
        back == nil and "nothing within 5s (actor isolation?)" or back)
end

c2:Disconnect()

section("D: isparallel in the actor")
if type(isparallel) == "function" then
    local srcD = [==[
    local marker = ...
    pcall(function() marker:SetAttribute("parallel", isparallel()) end)
    pcall(function() marker:SetAttribute("dDone", true) end)
    ]==]
    if pcall(run_on_actor, actor, srcD, marker) then
        waitFor(function() return marker:GetAttribute("dDone") end, 5)
        note("isparallel() inside the actor", marker:GetAttribute("parallel"))
    end
else
    skip("isparallel probe", "isparallel missing")
end

marker:Destroy()

section("SUMMARY")
print(("passed = %d  failed = %d  skipped = %d"):format(pass, fail, skipped))
if fail > 0 then
    print("\nIf A passed but B/C failed, the channel Instance crosses VMs fine but")
    print("Roblox is not dispatching BindableEvent connections across the Actor")
    print("boundary -- that is the isolation risk, and the fix is to keep a")
    print("cross-VM fan-out path for actor listeners.")
end
print("\ndone")
