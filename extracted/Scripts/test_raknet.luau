--!nocheck
--!nolint

if type(raknet) ~= "table" then
    warn("[raknet] global missing")
    return
end

print("[raknet] hooked:", raknet.hooked())

local s = raknet.stats()
print(string.format("[raknet] ready=%s send_hooks=%d captured=%d off_thread=%d",
    tostring(s.ready), s.send_callback_count, s.captured, s.skipped_off_thread))

local seen = 0

raknet.add_send_hook(function(packet)
    seen += 1
    if seen <= 5 then
        print(string.format("[raknet] out id=%d size=%d captured=%d dir=%s",
            packet.PacketId, packet.Size, packet.CapturedSize, packet.Direction))
    end
end)

task.wait(3)

local after = raknet.stats()
print(string.format("[raknet] callbacks=%d dispatched=%d off_thread=%d",
    seen, after.dispatched, after.skipped_off_thread))

if after.skipped_off_thread > 0 then
    print("[raknet] NOTE: sends are happening off the game thread; those are forwarded")
    print("[raknet]       without invoking Lua callbacks, by design.")
end

raknet.clear()
print("[raknet] done")
