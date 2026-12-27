local pass, fail = 0, 0
local function check(name, ok, detail)
    if ok then
        pass += 1
        print(("  [PASS] %s"):format(name))
    else
        fail += 1
        print(("  [FAIL] %s%s"):format(name, detail ~= nil and ("  -> " .. tostring(detail)) or ""))
    end
end

local function note(name, value)
    print(("  [NOTE] %s = %s"):format(name, tostring(value)))
end

local function settle()
    task.wait()
end

print("== api presence ==")
check("create_comm_channel is a function", type(create_comm_channel) == "function", type(create_comm_channel))
check("get_comm_channel is a function", type(get_comm_channel) == "function", type(get_comm_channel))
if type(create_comm_channel) ~= "function" or type(get_comm_channel) ~= "function" then
    print("\nmissing api, aborting")
    return
end

print("\n== create / get ==")
local id, chan = create_comm_channel()
check("create returns a numeric id", type(id) == "number", type(id) .. " " .. tostring(id))
check("create returns something", chan ~= nil, tostring(chan))

local again = get_comm_channel(id)
check("get returns the same object (identity)", again == chan, tostring(again) .. " vs " .. tostring(chan))

check("get(unknown id) is nil", get_comm_channel(id + 99999) == nil)
check("get(non-number) is nil", get_comm_channel("nope") == nil)
check("get(negative) is nil", get_comm_channel(-1) == nil)
check("get(unknown) does not raise", (pcall(get_comm_channel, 123456789)))

print("\n== it is a REAL BindableEvent ==")
check("typeof(channel) == 'Instance'", typeof(chan) == "Instance", typeof(chan))
check("ClassName == 'BindableEvent'", chan.ClassName == "BindableEvent", chan.ClassName)
check("channel:IsA('BindableEvent')", chan:IsA("BindableEvent") == true)
check("channel:IsA('Instance')", chan:IsA("Instance") == true)
check("typeof(channel.Event) == 'RBXScriptSignal'", typeof(chan.Event) == "RBXScriptSignal", typeof(chan.Event))
check(".Event is stable across accesses", chan.Event == chan.Event)
check("channel.Fire is callable", type(chan.Fire) == "function", type(chan.Fire))
check("invalid member raises (real Instance behaviour)", not (pcall(function() return chan.ThisKeyDoesNotExist end)))
note("channel.Parent", chan.Parent)
note("channel.Name", chan.Name)

print("\n== connect returns a real RBXScriptConnection ==")
local fn = function() end
local conn = chan.Event:Connect(fn)
check("Connect result is not the function passed in", conn ~= fn, tostring(conn))
check("Connect result is not a function at all", type(conn) ~= "function", type(conn))
check("typeof is RBXScriptConnection", typeof(conn) == "RBXScriptConnection", typeof(conn))
check("conn.Disconnect is callable", type(conn.Disconnect) == "function", type(conn.Disconnect))
check("conn.Connected is true", conn.Connected == true, tostring(conn.Connected))

print("\n== fire delivers args ==")
local got = nil
local c1 = chan.Event:Connect(function(...)
    got = { n = select("#", ...), ... }
end)
chan:Fire(7, "hello", true)
settle()
check("listener ran", got ~= nil)
check("arg count is 3", got and got.n == 3, got and got.n)
check("arg 1 == 7", got and got[1] == 7, got and got[1])
check("arg 2 == 'hello'", got and got[2] == "hello", got and got[2])
check("arg 3 == true", got and got[3] == true, got and got[3])

got = nil
chan:Fire()
settle()
check("fire with no args still runs listener", got ~= nil)
check("arg count is 0", got and got.n == 0, got and got.n)

print("\n== disconnect actually disconnects ==")
local hits = 0
local c2 = chan.Event:Connect(function() hits += 1 end)
chan:Fire()
settle()
local afterFirst = hits
c2:Disconnect()
check("Connected is false after Disconnect", c2.Connected == false, tostring(c2.Connected))
chan:Fire()
settle()
check("listener stopped firing", hits == afterFirst, ("%d -> %d"):format(afterFirst, hits))
check("double Disconnect does not raise", (pcall(function() c2:Disconnect() end)))

print("\n== once fires exactly once ==")
local onceHits = 0
local oc = chan.Event:Once(function() onceHits += 1 end)
check("Once returns a connection", typeof(oc) == "RBXScriptConnection", typeof(oc))
chan:Fire()
settle()
chan:Fire()
settle()
chan:Fire()
settle()
check("once listener ran exactly once", onceHits == 1, onceHits)
check("Connected is false after it fired", oc.Connected == false, tostring(oc.Connected))

print("\n== multiple listeners ==")
local a, b = 0, 0
local ca = chan.Event:Connect(function() a += 1 end)
local cb = chan.Event:Connect(function() b += 1 end)
chan:Fire()
settle()
check("both listeners ran", a == 1 and b == 1, ("a=%d b=%d"):format(a, b))
ca:Disconnect()
chan:Fire()
settle()
check("only the connected one ran", a == 1 and b == 2, ("a=%d b=%d"):format(a, b))
check("disconnected conn reports false", ca.Connected == false, tostring(ca.Connected))
check("live conn still reports true", cb.Connected == true, tostring(cb.Connected))
cb:Disconnect()

print("\n== channel isolation ==")
local id2, chan2 = create_comm_channel()
check("second channel has a different id", id2 ~= id, ("%s vs %s"):format(tostring(id2), tostring(id)))
check("second channel is a different Instance", chan2 ~= chan)
local crossHits = 0
local cc = chan2.Event:Connect(function() crossHits += 1 end)
chan:Fire()
settle()
check("firing channel 1 does not hit channel 2", crossHits == 0, crossHits)
chan2:Fire()
settle()
check("firing channel 2 hits its own listener", crossHits == 1, crossHits)
cc:Disconnect()

print("\n== wait ==")
local waitGot, waitDone = nil, false
task.spawn(function()
    local x, y = chan.Event:Wait()
    waitGot = { x, y }
    waitDone = true
end)
task.wait()
chan:Fire("w1", "w2")
local deadline = os.clock() + 2
while not waitDone and os.clock() < deadline do task.wait(0.05) end
check("Wait resumed", waitDone == true)
check("Wait returned arg 1", waitGot and waitGot[1] == "w1", waitGot and waitGot[1])
check("Wait returned arg 2", waitGot and waitGot[2] == "w2", waitGot and waitGot[2])

print("\n== lifetime ==")
local keptId = (create_comm_channel())
for _ = 1, 3 do
    local junk = {}
    for i = 1, 4000 do junk[i] = { i } end
    junk = nil
    task.wait()
end
local revived = get_comm_channel(keptId)
check("channel survives with no lua reference held", revived ~= nil, tostring(revived))
check("revived is a BindableEvent", revived ~= nil and revived.ClassName == "BindableEvent", revived and revived.ClassName)
check("revived is still usable", revived ~= nil and (pcall(function() revived:Fire() end)))
note("gcinfo KB", (pcall(gcinfo)) and gcinfo() or "<unavailable>")

print("\n== signal behaviour (informational) ==")
note("Workspace.SignalBehavior", (pcall(function() return workspace.SignalBehavior end)) and workspace.SignalBehavior or "<unreadable>")
print("  Deferred means :Fire handlers run at the next resumption point,")
print("  not synchronously -- this test calls task.wait() after every Fire")

c1:Disconnect()
conn:Disconnect()

print(("\n== %d passed, %d failed =="):format(pass, fail))
