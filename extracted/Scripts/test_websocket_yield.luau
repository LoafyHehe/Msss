local RunService = game:GetService("RunService")

local pass, fail = 0, 0

local function check(label, ok, detail)
    if ok then
        pass += 1
        print(("  [PASS] %s%s"):format(label, detail and (" -> " .. detail) or ""))
    else
        fail += 1
        warn(("  [FAIL] %s%s"):format(label, detail and (" -> " .. detail) or ""))
    end
end

local function timeConnect(url)
    local frames = 0
    local conn = RunService.Heartbeat:Connect(function() frames += 1 end)

    local started = os.clock()
    local ok, result = pcall(WebSocket.connect, url)
    local elapsed = os.clock() - started

    conn:Disconnect()
    return ok, result, elapsed, frames
end

print("== scheme validation (must reject before yielding) ==")
for _, bad in { "http://example.com", "example.com", "ws://", "wss://", "" } do
    local ok, err = pcall(WebSocket.connect, bad)
    check(("rejects %q"):format(bad), not ok, tostring(err))
end

print("\n== a dead host must not freeze the game thread ==")
do
    local ok, result, elapsed, frames = timeConnect("wss://10.255.255.1:9/")

    print(("  elapsed=%.2fs frames=%d"):format(elapsed, frames))

    check("connect failed as expected", not ok, tostring(result))
    check("Heartbeat kept running during connect", frames > 0,
        ("%d frames in %.2fs"):format(frames, elapsed))
    check("failure surfaced as an error, not a silent nil", not ok and result ~= nil,
        tostring(result))
end

print("\n== a real connect still works and still yields ==")
do
    local ok, socket, elapsed, frames = timeConnect("wss://echo.websocket.org/")

    print(("  elapsed=%.2fs frames=%d"):format(elapsed, frames))

    check("connected", ok and type(socket) == "table", ok and type(socket) or tostring(socket))

    if ok and type(socket) == "table" then
        check("Heartbeat kept running during connect", frames > 0,
            ("%d frames in %.2fs"):format(frames, elapsed))

        for _, name in { "OnMessage", "OnClose", "Send", "Close" } do
            check(("handle has %s"):format(name), socket[name] ~= nil, typeof(socket[name]))
        end

        local echoed = false
        socket.OnMessage:Connect(function(msg)
            if msg == "yield_probe" then echoed = true end
        end)

        pcall(function() socket:Send("yield_probe") end)

        local deadline = os.clock() + 5
        while not echoed and os.clock() < deadline do
            task.wait(0.1)
        end

        check("round-tripped a message after the yield", echoed)
        pcall(function() socket:Close() end)
    end
end

print("\n== connect from inside a coroutine ==")
do
    local done, ok, err = false, nil, nil

    task.spawn(function()
        ok, err = pcall(WebSocket.connect, "wss://10.255.255.1:9/")
        done = true
    end)

    local deadline = os.clock() + 20
    while not done and os.clock() < deadline do
        task.wait(0.1)
    end

    check("resumed the coroutine", done)
    check("delivered the error into the coroutine", done and not ok, tostring(err))
end

print(("\n%d passed, %d failed"):format(pass, fail))
