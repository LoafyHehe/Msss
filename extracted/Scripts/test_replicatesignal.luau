print("cansignalreplicate:", type(cansignalreplicate))
print("replicatesignal:", type(replicatesignal))

local part = Instance.new("Part", workspace)
part.Anchored = true
part.Position = workspace.CurrentCamera.CFrame.Position + workspace.CurrentCamera.CFrame.LookVector * 8

local cd = Instance.new("ClickDetector", part)
local prompt = Instance.new("ProximityPrompt", part)

print("\n-- cansignalreplicate --")
for _, case in {
    { "ClickDetector.MouseClick", cd.MouseClick, true },
    { "ProximityPrompt.Triggered", prompt.Triggered, true },
    { "Instance.ChildAdded", part.ChildAdded, false },
    { "BindableEvent.Event", Instance.new("BindableEvent").Event, false },
} do
    local ok, res = pcall(cansignalreplicate, case[2])
    print(("%-28s -> %-6s expected %s"):format(case[1], tostring(ok and res), tostring(case[3])))
end

print("\n-- arity validation --")
local lp = game:GetService("Players").LocalPlayer

for _, case in {
    { "no args", function() replicatesignal(cd.MouseClick) end },
    { "too many", function() replicatesignal(cd.MouseClick, lp, 1, 2, 3) end },
    { "non-signal", function() replicatesignal(workspace) end },
    { "non-remote", function() replicatesignal(part.ChildAdded) end },
} do
    local ok, err = pcall(case[2])
    print(("%-12s rejected = %-5s  %s"):format(case[1], tostring(not ok), ok and "" or tostring(err)))
end

print("\n-- live replication --")
local clicked = false
cd.MouseClick:Connect(function()
    clicked = true
end)

local ok, err = pcall(function()
    replicatesignal(cd.MouseClick, lp)
end)
print("MouseClick replicate ok =", ok, err or "")
task.wait(0.2)
print("local handler ran =", clicked, "(false is fine — replicate goes to the server, not local)")

local triggered = false
prompt.Triggered:Connect(function()
    triggered = true
end)

local ok2, err2 = pcall(function()
    replicatesignal(prompt.Triggered, lp)
end)
print("Triggered replicate ok =", ok2, err2 or "")
task.wait(0.2)
print("prompt handler ran =", triggered)

part:Destroy()
print("\ndone")

print("\n===== fireclickdetector / fireproximityprompt =====")
local p2 = Instance.new("Part", workspace)
p2.Anchored = true
local cd2 = Instance.new("ClickDetector", p2)
local pp2 = Instance.new("ProximityPrompt", p2)

local hits = {}
cd2.MouseClick:Connect(function(plr) table.insert(hits, "MouseClick:" .. tostring(plr)) end)
cd2.RightMouseClick:Connect(function() table.insert(hits, "RightMouseClick") end)
cd2.MouseHoverEnter:Connect(function() table.insert(hits, "HoverEnter") end)
pp2.Triggered:Connect(function() table.insert(hits, "Triggered") end)
pp2.TriggerEnded:Connect(function() table.insert(hits, "TriggerEnded") end)

for _, case in {
    { "default", function() fireclickdetector(cd2) end },
    { "distance ignored", function() fireclickdetector(cd2, 32) end },
    { "rightmouseclick", function() fireclickdetector(cd2, 0, "rightmouseclick") end },
    { "mousehoverenter", function() fireclickdetector(cd2, 0, "mousehoverenter") end },
    { "MouseClick camel", function() fireclickdetector(cd2, 0, "MouseClick") end },
    { "MouseHoverEnter camel", function() fireclickdetector(cd2, 0, "MouseHoverEnter") end },
    { "RightMouseClick camel", function() fireclickdetector(cd2, 0, "RightMouseClick") end },
    { "MOUSECLICK upper", function() fireclickdetector(cd2, 0, "MOUSECLICK") end },
    { "bad option", function() fireclickdetector(cd2, 0, "nonsense") end },
    { "not a ClickDetector", function() fireclickdetector(p2) end },
    { "proximityprompt", function() fireproximityprompt(pp2) end },
    { "not a prompt", function() fireproximityprompt(p2) end },
} do
    local ok, err = pcall(case[2])
    print(("%-20s ok=%-5s %s"):format(case[1], tostring(ok), ok and "" or tostring(err)))
    task.wait(0.1)
end

print("local handlers fired:", table.concat(hits, ", "))
p2:Destroy()
print("\nall done")
