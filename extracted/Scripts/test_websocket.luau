print("WebSocket:", type(WebSocket), "websocket:", type(websocket))
print("WebSocket.connect:", type(WebSocket and WebSocket.connect))
print("alias same table:", WebSocket == websocket)

local ok, socket = pcall(WebSocket.connect, "wss://echo.websocket.org/")
print("\nconnect ok =", ok, ok and type(socket) or socket)
if not ok then return end

for _, name in { "OnClose", "OnMessage", "Send", "Close" } do
    local got = socket[name]
    print(("%-10s %s"):format(name, typeof(got)))
    if name == "OnClose" or name == "OnMessage" then
        for _, m in { "Connect", "Once", "Wait" } do
            print(("   .%-8s %s"):format(m, type(got[m])))
        end
    end
end

local gotText, gotBinary, closed = false, false, false

socket.OnMessage:Connect(function(msg)
    print("   <- " .. #msg .. " bytes")
    if msg == "myriad_text_test" then gotText = true
    elseif msg == "\xFF\xFF" then gotBinary = true end
end)

socket.OnClose:Connect(function()
    closed = true
end)

print("\nsending text...")
print("  ok =", pcall(function() socket:Send("myriad_text_test") end))

print("sending binary...")
print("  ok =", pcall(function() socket:Send("\xFF\xFF", true) end))

local deadline = os.clock() + 5
while (not gotText or not gotBinary) and os.clock() < deadline do
    task.wait(0.1)
end

print("\ntext echo   =", gotText)
print("binary echo =", gotBinary, "(false here means it went out as a text frame)")

pcall(function() socket:Close() end)

deadline = os.clock() + 3
while not closed and os.clock() < deadline do
    task.wait(0.1)
end
print("OnClose fired =", closed)

print("\n-- ws:// (plain) --")
local ok2, s2 = pcall(WebSocket.connect, "ws://echo.websocket.org/")
print("ws:// connect ok =", ok2, ok2 and type(s2) or s2)
if ok2 then pcall(function() s2:Close() end) end

print("\n-- bad url --")
print("no scheme:", pcall(WebSocket.connect, "echo.websocket.org"))
print("garbage:  ", pcall(WebSocket.connect, "wss://this.host.does.not.exist.invalid/"))

print("\ndone")
