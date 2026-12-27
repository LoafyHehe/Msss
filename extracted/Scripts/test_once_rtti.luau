local function tag(s)
    print(("\n===== %s ====="):format(s))
end

local function count(sig)
    return #getconnections(sig)
end

tag("A: one Connect slot")
local be = Instance.new("BindableEvent")
local c1 = be.Event:Connect(function() end)
print("count =", count(be.Event))

tag("B: Connect + Once (compare the two node lines above/below)")
local c2 = be.Event:Once(function() end)
print("count =", count(be.Event))

tag("C: after a REAL be:Fire()")
be:Fire()
task.wait()
print("count =", count(be.Event), "expected 1 (once should be gone)")

tag("D: our conn:Fire() on a lone Once slot")
local be2 = Instance.new("BindableEvent")
local ran = false
be2.Event:Once(function()
    ran = true
    print("   once handler ran")
end)

local conns = getconnections(be2.Event)
print("before =", #conns)

local ok, err = pcall(function()
    conns[1]:Fire()
end)
print("Fire ok =", ok, "err =", err)

task.wait()
print("handler ran =", ran)
print("after =", count(be2.Event), "expected 0 if Fire honours once")

tag("E: our conn:Fire() on a lone Connect slot")
local be3 = Instance.new("BindableEvent")
local hits = 0
be3.Event:Connect(function()
    hits += 1
end)

local conns3 = getconnections(be3.Event)
conns3[1]:Fire()
task.wait()
print("hits =", hits, "count =", count(be3.Event), "expected hits=1 count=1")

tag("F: array order — is [1] the newest or the oldest connection?")
local be4 = Instance.new("BindableEvent")
local function first() end
local function second() end
be4.Event:Connect(first)
be4.Event:Connect(second)
local ordered = getconnections(be4.Event)
print("count =", #ordered)
print("[1].Function == first  ->", ordered[1].Function == first, "(oldest-first)")
print("[1].Function == second ->", ordered[1].Function == second, "(newest-first / LIFO)")

tag("G: ForeignState / LuaConnection on a native C connection")
local idled = getconnections(game:GetService("Players").LocalPlayer.Idled)
print("count =", #idled)
if idled[1] then
    print("LuaConnection =", idled[1].LuaConnection, "expected false")
    print("ForeignState  =", idled[1].ForeignState, "expected true")
    print("Function      =", idled[1].Function, "expected nil")
    print("Thread        =", idled[1].Thread, "expected nil")
end

tag("H: Disable/Enable across a fresh getconnections array")
local be5 = Instance.new("BindableEvent")
local fired = 0
be5.Event:Connect(function()
    fired += 1
end)

getconnections(be5.Event)[1]:Disable()
be5:Fire()
task.wait()
print("after disable, fired =", fired, "expected 0")

getconnections(be5.Event)[1]:Enable()
be5:Fire()
task.wait()
print("after enable,  fired =", fired, "expected 1")

tag("I: firesignal fires every connection with args")
local be6 = Instance.new("BindableEvent")
local got = {}
be6.Event:Connect(function(a, b)
    table.insert(got, ("h1(%s,%s)"):format(tostring(a), tostring(b)))
end)
be6.Event:Connect(function(a, b)
    table.insert(got, ("h2(%s,%s)"):format(tostring(a), tostring(b)))
end)

firesignal(be6.Event, "x", 42)
task.wait()
print("handlers run =", #got, "expected 2")
print("payload =", table.concat(got, " "))

tag("J: firesignal honours :Once")
local be7 = Instance.new("BindableEvent")
local n = 0
be7.Event:Once(function()
    n += 1
end)
firesignal(be7.Event)
task.wait()
print("after 1st =", n, "conns =", #getconnections(be7.Event), "expected 1 and 0")
firesignal(be7.Event)
task.wait()
print("after 2nd =", n, "expected still 1")

tag("K: defersignal does not run inline")
local be8 = Instance.new("BindableEvent")
local ran = false
be8.Event:Connect(function()
    ran = true
end)
defersignal(be8.Event)
print("immediately after defersignal, ran =", ran, "expected false")
task.wait()
print("after a wait, ran =", ran, "expected true")

tag("L: firesignal on a signal with only native connections is a no-op")
local ok2, err2 = pcall(function()
    firesignal(game:GetService("Players").LocalPlayer.Idled)
end)
print("ok =", ok2, "err =", err2, "expected ok=true (natives skipped, no error)")

tag("M: firesignal rejects a non-signal")
local ok3, err3 = pcall(function()
    firesignal(workspace)
end)
print("ok =", ok3, "err =", err3, "expected ok=false")

tag("N: firesignal resumes :Wait and preserves a trailing nil (Myriad shape)")
local be9 = Instance.new("BindableEvent")
local token = "tok_" .. tostring(math.random(1, 1e6))
local obj = Instance.new("TrussPart")

local waitArgs, onceArgs
local deepStack = false

task.spawn(function()
    waitArgs = table.pack(be9.Event:Wait())
end)

be9.Event:Once(function(...)
    for level = 2, 20 do
        if debug.info(level, "f") then
            deepStack = true
        end
    end
    onceArgs = table.pack(...)
end)

task.wait(0.1)
firesignal(be9.Event, token, obj, nil)
task.wait()

print("once ran =", onceArgs ~= nil, "wait ran =", waitArgs ~= nil, "expected both true")
if onceArgs then
    print("once args ok =",
        onceArgs[1] == token and onceArgs[2] == obj and onceArgs[3] == nil and onceArgs.n == 3,
        "n =", onceArgs.n, "expected 3")
end
if waitArgs then
    print("wait args ok =",
        waitArgs[1] == token and waitArgs[2] == obj and waitArgs[3] == nil and waitArgs.n == 3,
        "n =", waitArgs.n, "expected 3")
end
print("fresh thread =", not deepStack, "expected true")
print("conns after =", #getconnections(be9.Event), "expected 0")

c1:Disconnect()
if c2.Connected then c2:Disconnect() end
print("\ndone")
