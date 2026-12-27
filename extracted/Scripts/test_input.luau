local names = {
    "isrbxactive", "isgameactive", "iswindowactive",
    "mouse1click", "mouse1press", "mouse1release",
    "mouse2click", "mouse2press", "mouse2release",
    "mousemoveabs", "mousemoverel", "mousescroll",
    "keypress", "keyrelease", "keyclick", "keytap",
}

local missing = {}
for _, n in names do
    if type(getfenv()[n]) ~= "function" then
        table.insert(missing, n)
    end
end

print("globals missing:", #missing == 0 and "none" or table.concat(missing, ", "))

print("input table:", type(input))
if type(input) == "table" then
    local tmissing = {}
    for _, n in names do
        if type(input[n]) ~= "function" then
            table.insert(tmissing, n)
        end
    end
    print("input.* missing:", #tmissing == 0 and "none" or table.concat(tmissing, ", "))
end

print("isrbxactive =", isrbxactive(), "(true if Roblox has focus right now)")
print("iswindowactive =", iswindowactive(), "(must match the line above)")

local ok, err = pcall(function()
    mousemoverel(0, 0)
    mousescroll(0)
end)
print("no-op move/scroll ok =", ok, err or "")

print("\n-- argument validation --")
for _, case in {
    { "keypress(0)", function() keypress(0) end },
    { "keypress(255)", function() keypress(255) end },
    { "keypress('a')", function() keypress("a") end },
    { "mousemoveabs()", function() mousemoveabs() end },
} do
    local pass, e = pcall(case[2])
    print(("%-18s rejected = %s  %s"):format(case[1], tostring(not pass), pass and "" or tostring(e)))
end

print("\n-- live checks (only meaningful with Roblox focused) --")
if isrbxactive() then
    local cam = workspace.CurrentCamera
    local vp = cam and cam.ViewportSize
    if vp then
        print("viewport =", vp)
        print("moving to viewport centre in 2s, watch the cursor")
        task.wait(2)
        mousemoveabs(vp.X / 2, vp.Y / 2)
        task.wait(0.2)
        print("mouse.X/Y now =", game:GetService("Players").LocalPlayer:GetMouse().X,
            game:GetService("Players").LocalPlayer:GetMouse().Y)
        print("expected roughly", math.floor(vp.X / 2), math.floor(vp.Y / 2))
    end
else
    print("skipped — Roblox is not focused")
end

print("\ndone")
