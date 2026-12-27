local pass, fail = 0, 0
local function check(label, ok, detail)
    if ok then pass += 1; print(("  [PASS] %s%s"):format(label, detail and " -> "..tostring(detail) or ""))
    else fail += 1; warn(("  [FAIL] %s%s"):format(label, detail and " -> "..tostring(detail) or "")) end
end

check("Signal global is a table", type(Signal) == "table", type(Signal))
check("signal alias is a table", type(signal) == "table", type(signal))
check("Signal.new is a function", type(Signal.new) == "function", type(Signal.new))

local sig = Signal.new()
check("Signal.new() returns a userdata", type(sig) == "userdata", type(sig))
check("getmetatable protected", getmetatable(sig) == "Signal", tostring(getmetatable(sig)))
check("has Connect/Once/Wait/Fire",
    type(sig.Connect) == "function" and type(sig.Once) == "function"
    and type(sig.Wait) == "function" and type(sig.Fire) == "function")

print("\n== Connect + Fire ==")
do
    local got = {}
    local conn = sig:Connect(function(a, b) got = { a, b } end)
    check("Connect returns userdata", type(conn) == "userdata", type(conn))
    check("Connection has Disconnect", type(conn.Disconnect) == "function")

    sig:Fire("hello", 42)
    task.wait()
    check("callback ran with args", got[1] == "hello" and got[2] == 42, ("%s,%s"):format(tostring(got[1]), tostring(got[2])))

    conn:Disconnect()
    got = {}
    sig:Fire("again", 1)
    task.wait()
    check("no callback after Disconnect", got[1] == nil, tostring(got[1]))
end

print("\n== Once ==")
do
    local count = 0
    sig:Once(function() count += 1 end)
    sig:Fire()
    sig:Fire()
    task.wait()
    check("Once fired exactly once", count == 1, count)
end

print("\n== multiple connections ==")
do
    local s2 = Signal.new()
    local hits = 0
    local c1 = s2:Connect(function() hits += 1 end)
    local c2 = s2:Connect(function() hits += 1 end)
    s2:Fire()
    task.wait()
    check("both callbacks ran", hits == 2, hits)

    c1:Disconnect()
    hits = 0
    s2:Fire()
    task.wait()
    check("one remains after disconnecting the other", hits == 1, hits)
    c2:Disconnect()
end

print("\n== Wait ==")
do
    local s3 = Signal.new()
    local result
    task.spawn(function()
        result = { s3:Wait() }
    end)
    task.wait()
    s3:Fire("waited", 7)
    task.wait()
    check("Wait resumed with fired args", result and result[1] == "waited" and result[2] == 7,
        result and ("%s,%s"):format(tostring(result[1]), tostring(result[2])) or "nil")
end

print("\n== type guard ==")
do
    local ok = pcall(function() return sig.Fire({}) end)
    check("Fire on non-Signal errors", not ok)
end

print(("\n%d passed, %d failed"):format(pass, fail))
