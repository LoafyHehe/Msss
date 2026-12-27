--!nocheck
--!nolint

-- Tests the signal library (getconnections + the connection object).
--
-- What this is actually checking, beyond "does it return a table":
--
--  * The walk reads the connection list DIRECTLY off the signal's slots_holder
--    (holder+0x08). It never does V2's Connect-a-dummy-then-read-next trick, so
--    getconnections must not perturb the signal -- connection COUNT and the
--    real RBXScriptConnection.Connected must be untouched by observing.
--
--  * Disable swaps the node's call thunk (slot+0x08) to the client's own ret-0
--    stub. It must stop the handler firing WITHOUT disconnecting -- the real
--    connection's .Connected has to stay true. V2 zeroed `owner` (slot+0x20)
--    instead, which is an irreversible leaky disconnect whose Enable is a
--    use-after-free, so the Connected-stays-true assert below is the single
--    most important line in this file.
--
--  * Descriptor -> signal resolution has 9 shapes. The interesting one is
--    "C-direct" (56 vtables) covering Humanoid, Tool, Workspace, Camera, Seat
--    and friends, which needs an MSVC RTTI pdisp lookup per class. Those are
--    exercised in the family-coverage section; a wrong pdisp there is a
--    call-through-junk crash, not a wrong answer, so reaching the end of that
--    section at all is meaningful.

local passes, fails, skipped = 0, 0, 0
local lines = {}

local function log(s)
	table.insert(lines, s)
	print(s)
end

local function check(name, ok, detail)
	if ok then
		passes += 1
		log(("  [ok]   %s"):format(name))
	else
		fails += 1
		log(("  [FAIL] %s -- %s"):format(name, tostring(detail)))
	end
end

local function skip(name, why)
	skipped += 1
	log(("  [skip] %s -- %s"):format(name, why))
end

local function try(name, fn)
	local ok, err = pcall(fn)
	if not ok then
		fails += 1
		log(("  [FAIL] %s -- errored: %s"):format(name, tostring(err)))
	end
end

log("\nSignal library test\n")

assert(getconnections, "getconnections is missing")

--------------------------------------------------------------------- basics

log("=== basics ===")

try("empty signal", function()
	local b = Instance.new("BindableEvent")
	local c = getconnections(b.Event)
	check("empty signal -> table", type(c) == "table", type(c))
	check("empty signal -> 0 entries", #c == 0, #c)
end)

try("single connection", function()
	local b = Instance.new("BindableEvent")
	b.Event:Connect(function() end)
	local c = getconnections(b.Event)
	check("one connection found", #c == 1, #c)
end)

try("counts match", function()
	local b = Instance.new("BindableEvent")
	for _ = 1, 5 do b.Event:Connect(function() end) end
	check("five connections found", #getconnections(b.Event) == 5, #getconnections(b.Event))
end)

try("observing does not perturb", function()
	local b = Instance.new("BindableEvent")
	local real = b.Event:Connect(function() end)
	local before = #getconnections(b.Event)
	for _ = 1, 10 do getconnections(b.Event) end
	local after = #getconnections(b.Event)
	check("count stable across repeated reads", before == after, before .. " -> " .. after)
	check("real connection still Connected", real.Connected == true, "Connected went false")
end)

------------------------------------------------------------- field surface

log("")
log("=== field surface ===")

try("field types", function()
	local types = {
		Enabled = "boolean",
		ForeignState = "boolean",
		LuaConnection = "boolean",
		Function = "function",
		Thread = "thread",
		Fire = "function",
		Defer = "function",
		Disconnect = "function",
		Disable = "function",
		Enable = "function",
	}
	local b = Instance.new("BindableEvent")
	b.Event:Connect(function() end)
	local c = getconnections(b.Event)[1]
	check("connection object returned", c ~= nil, "nil")
	if not c then return end
	for k, want in pairs(types) do
		local got = type(c[k])
		check(("field %s is %s"):format(k, want), got == want, "got " .. got)
	end
end)

try("Function identity", function()
	local b = Instance.new("BindableEvent")
	local marker = function() return "marker" end
	b.Event:Connect(marker)
	local c = getconnections(b.Event)[1]
	check("Function is the exact closure", c.Function == marker, "returned a different function")
end)

try("LuaConnection / ForeignState", function()
	local b = Instance.new("BindableEvent")
	b.Event:Connect(function() end)
	local c = getconnections(b.Event)[1]
	check("LuaConnection true for a Lua handler", c.LuaConnection == true, tostring(c.LuaConnection))
	check("ForeignState false in our own VM", c.ForeignState == false, tostring(c.ForeignState))
end)

try("Enabled starts true", function()
	local b = Instance.new("BindableEvent")
	b.Event:Connect(function() end)
	check("Enabled == true", getconnections(b.Event)[1].Enabled == true, "not enabled")
end)

----------------------------------------------------------- disable / enable

log("")
log("=== disable / enable (the call-swap) ===")

try("disable stops firing but keeps Connected", function()
	local b = Instance.new("BindableEvent")
	local fired = 0
	local real = b.Event:Connect(function() fired += 1 end)
	local c = getconnections(b.Event)[1]

	b:Fire(); task.wait()
	local base = fired
	check("handler fires while enabled", base > 0, "never fired")

	c:Disable()
	check("Enabled reads false after Disable", c.Enabled == false, tostring(c.Enabled))
	check("real connection STILL Connected after Disable",
		real.Connected == true, "Disable disconnected it -- this is the V2 bug")

	b:Fire(); task.wait()
	check("handler suppressed while disabled", fired == base, ("%d -> %d"):format(base, fired))

	c:Enable()
	check("Enabled reads true after Enable", c.Enabled == true, tostring(c.Enabled))

	b:Fire(); task.wait()
	check("handler fires again after Enable", fired > base, "did not resume")
end)

try("disable survives a re-read", function()
	local b = Instance.new("BindableEvent")
	b.Event:Connect(function() end)
	getconnections(b.Event)[1]:Disable()
	-- a fresh wrapper over the same node must observe the disabled thunk
	check("fresh wrapper sees Enabled == false",
		getconnections(b.Event)[1].Enabled == false, "state not visible to a new wrapper")
end)

------------------------------------------------------------------ disconnect

log("")
log("=== disconnect ===")

try("disconnect", function()
	local b = Instance.new("BindableEvent")
	local fired = 0
	local real = b.Event:Connect(function() fired += 1 end)
	local c = getconnections(b.Event)[1]

	c:Disconnect()
	check("real connection reports Connected == false", real.Connected == false, "still connected")

	local before = fired
	b:Fire(); task.wait()
	check("handler no longer fires", fired == before, "still firing")
	check("signal now reports no connections", #getconnections(b.Event) == 0, #getconnections(b.Event))
end)

------------------------------------------------------------------ fire/defer

log("")
log("=== fire / defer ===")

try("Fire invokes the handler", function()
	local b = Instance.new("BindableEvent")
	local got
	b.Event:Connect(function(v) got = v end)
	getconnections(b.Event)[1]:Fire("hello")
	task.wait()
	check("Fire delivered the argument", got == "hello", tostring(got))
end)

try("Defer invokes the handler", function()
	local b = Instance.new("BindableEvent")
	local got
	b.Event:Connect(function(v) got = v end)
	getconnections(b.Event)[1]:Defer("deferred")
	task.wait()
	check("Defer delivered the argument", got == "deferred", tostring(got))
end)

try("Fire passes multiple args", function()
	local b = Instance.new("BindableEvent")
	local a, bb, cc
	b.Event:Connect(function(x, y, z) a, bb, cc = x, y, z end)
	getconnections(b.Event)[1]:Fire(1, "two", true)
	task.wait()
	check("Fire forwarded 3 args", a == 1 and bb == "two" and cc == true,
		("%s %s %s"):format(tostring(a), tostring(bb), tostring(cc)))
end)

try("Fire on a disconnected connection is safe", function()
	local b = Instance.new("BindableEvent")
	b.Event:Connect(function() end)
	local c = getconnections(b.Event)[1]
	c:Disconnect()
	local ok = pcall(function() c:Fire() end)
	check("Fire after Disconnect did not crash", true, "")
	log("    (Fire after Disconnect " .. (ok and "returned" or "errored") .. ", either is acceptable)")
end)

--------------------------------------------------------- family coverage

log("")
log("=== descriptor family coverage ===")
log("  each of these resolves the signal through a different code path;")
log("  the Humanoid/Tool/Workspace/Camera ones need the RTTI pdisp lookup")

local function familyCase(label, getSignal)
	local ok, sig = pcall(getSignal)
	if not ok or typeof(sig) ~= "RBXScriptSignal" then
		skip(label, "signal unavailable")
		return
	end
	local ok2, res = pcall(getconnections, sig)
	if not ok2 then
		fails += 1
		log(("  [FAIL] %s -- getconnections errored: %s"):format(label, tostring(res)))
		return
	end
	check(("%s -> table (%d)"):format(label, #res), type(res) == "table", type(res))
end

familyCase("A-plain   Instance.ChildAdded", function()
	return Instance.new("Folder").ChildAdded
end)

familyCase("A-plain   Part.Changed", function()
	return Instance.new("Part").Changed
end)

familyCase("B-getter8 RemoteEvent.OnClientEvent", function()
	return Instance.new("RemoteEvent").OnClientEvent
end)

familyCase("C-getter  BasePart.Touched", function()
	return Instance.new("Part").Touched
end)

familyCase("C-getter  BasePart.TouchEnded", function()
	return Instance.new("Part").TouchEnded
end)

familyCase("C-direct  Tool.Equipped", function()
	return Instance.new("Tool").Equipped
end)

familyCase("C-direct  Tool.Activated", function()
	return Instance.new("Tool").Activated
end)

familyCase("C-direct  Workspace.PersistentLoaded", function()
	return workspace.PersistentLoaded
end)

familyCase("C-direct  Camera.Changed", function()
	return workspace.CurrentCamera.Changed
end)

familyCase("C-direct  Seat.Changed", function()
	return Instance.new("Seat").Changed
end)

do
	local hum = nil
	local ok = pcall(function()
		hum = game:GetService("Players").LocalPlayer.Character:FindFirstChildOfClass("Humanoid")
	end)
	if ok and hum then
		familyCase("C-direct  Humanoid.Died",         function() return hum.Died end)
		familyCase("C-direct  Humanoid.Running",      function() return hum.Running end)
		familyCase("C-direct  Humanoid.StateChanged", function() return hum.StateChanged end)
		familyCase("C-direct  Humanoid.Seated",       function() return hum.Seated end)

		try("Humanoid.Died round trip", function()
			local f = function() end
			local conn = hum.Died:Connect(f)
			local found = getconnections(hum.Died)
			local hit = false
			for _, c in ipairs(found) do
				if c.Function == f then hit = true break end
			end
			check("our Humanoid.Died handler is found", hit,
				("walked %d connections, no match"):format(#found))
			conn:Disconnect()
		end)
	else
		skip("Humanoid family cases", "no Humanoid on the local character")
	end
end

------------------------------------------------------------------ rejection

log("")
log("=== rejection ===")

try("bad arguments", function()
	check("nil rejected",     not pcall(getconnections), "should error")
	check("number rejected",  not pcall(getconnections, 5), "should error")
	check("string rejected",  not pcall(getconnections, "x"), "should error")
	check("table rejected",   not pcall(getconnections, {}), "should error")

	local ok, res = pcall(getconnections, Instance.new("Part"))
	check("non-signal instance is rejected or empty",
		(not ok) or (type(res) == "table" and #res == 0),
		"returned something unexpected")
end)

--------------------------------------------------------------------- stress

log("")
log("=== stress ===")

try("many connections", function()
	local b = Instance.new("BindableEvent")
	for _ = 1, 200 do b.Event:Connect(function() end) end
	local c = getconnections(b.Event)
	check("200 connections walked", #c == 200, #c)
end)

try("repeated walks do not leak or crash", function()
	local b = Instance.new("BindableEvent")
	for _ = 1, 20 do b.Event:Connect(function() end) end
	for _ = 1, 300 do
		local c = getconnections(b.Event)
		if #c ~= 20 then
			check("stable count across 300 walks", false, #c)
			return
		end
	end
	check("stable count across 300 walks", true, "")
end)

try("wrappers survive collection", function()
	local b = Instance.new("BindableEvent")
	b.Event:Connect(function() end)
	for _ = 1, 50 do getconnections(b.Event) end
	task.wait()
	task.wait()
	check("signal still walkable after repeated walks + yields",
		#getconnections(b.Event) == 1, "count changed")
end)

--------------------------------------------------------------------- summary

log("")
log(("=== %d passed, %d failed, %d skipped ==="):format(passes, fails, skipped))

if writefile then
	writefile("test_signal.txt", table.concat(lines, "\n"))
	print("written -> test_signal.txt")
end
