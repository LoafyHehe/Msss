--!nocheck
--!nolint

-- Myriad asserts gethiddenproperty(part, "siz") == part.Size.
-- This works out WHY ours disagrees, without needing a rebuild:
--   * stale value      -> the getter is a stub / not wired to the live field
--   * default value    -> same, but coincidentally right on a fresh Part
--   * tracks Size      -> the getter is fine and the bug is elsewhere
--   * errors / nil     -> descriptor or GetSet resolution is wrong

local function show(v)
    if typeof(v) == "Vector3" then
        return ("Vector3(%.3f, %.3f, %.3f)"):format(v.X, v.Y, v.Z)
    end
    return ("%s(%s)"):format(typeof(v), tostring(v))
end

local function probe(inst, name)
    local ok, value, hidden = pcall(gethiddenproperty, inst, name)
    if not ok then
        return ("  %-24s ERROR: %s"):format(name, tostring(value))
    end
    return ("  %-24s hidden=%-5s value=%s"):format(name, tostring(hidden), show(value))
end

local p = Instance.new("Part")

print("=== fresh Part ===")
print(("  %-24s %s"):format("part.Size (real)", show(p.Size)))
print(probe(p, "Size"))
print(probe(p, "siz"))
print(probe(p, "size"))

-- The decisive step: change the real Size and see whether the hidden read follows.
-- A fresh Part is 4,1,2 — a stub getter returning the default would match by luck.
p.Size = Vector3.new(7, 8, 9)

print("")
print("=== after part.Size = (7, 8, 9) ===")
print(("  %-24s %s"):format("part.Size (real)", show(p.Size)))
print(probe(p, "Size"))
print(probe(p, "siz"))
print(probe(p, "size"))

local ok, v = pcall(gethiddenproperty, p, "siz")
print("")
if not ok then
    print("VERDICT: gethiddenproperty errored on 'siz' — descriptor/GetSet resolution")
elseif typeof(v) ~= "Vector3" then
    print("VERDICT: wrong TYPE back (" .. typeof(v) .. ") — type tag or getter ABI is wrong")
elseif v == p.Size then
    print("VERDICT: 'siz' tracks Size correctly — the Myriad failure is elsewhere")
elseif v == Vector3.new(4, 1, 2) then
    print("VERDICT: 'siz' returns the DEFAULT Part size — getter is a stub, not reading the live field")
elseif v == Vector3.zero then
    print("VERDICT: 'siz' returns zero — getter is a stub or the sret buffer is untouched")
else
    print("VERDICT: 'siz' returns an unrelated value " .. show(v) .. " — likely a wrong GetSet/vft")
end

-- Same question for the other properties the Myriad check exercises, so we know
-- whether this is specific to write-only or broader.
print("")
print("=== the rest of the Myriad gethiddenproperty check ===")
print(probe(p, "Name"))
print(probe(p, "PropertyStatusStudio"))
print(probe(workspace, "DataModelPlaceVersion"))
print(("  %-24s %s"):format("game.PlaceVersion", tostring(game.PlaceVersion)))

p:Destroy()
print("\ndone")
