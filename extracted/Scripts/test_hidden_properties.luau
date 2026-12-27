--!nocheck
--!nolint

-- Round-trips hidden properties through sethiddenproperty -> gethiddenproperty.
--
-- The SharedString section is the point of this script: writes now go through the
-- client's flyweight intern (create -> setter -> release). A refcount mistake there
-- does NOT show up as a wrong value -- it shows up as a crash or as corruption a
-- few hundred writes later, which is what the stress loop is for.
--
-- The large-string case exercises the over-aligned allocation path (cap+1 >= 0x1000),
-- where the client reads the real base pointer from data-8. Anything shorter never
-- touches that branch, so it has to be tested explicitly.

local CollectionService = game:GetService("CollectionService")

local pass, fail = 0, 0
local lines = {}

local function log(s)
    table.insert(lines, s)
    print(s)
end

local function check(name, ok, detail)
    if ok then
        pass += 1
        log(("  [ok]   %s"):format(name))
    else
        fail += 1
        log(("  [FAIL] %s -- %s"):format(name, tostring(detail)))
    end
end

local function short(v)
    if type(v) ~= "string" then return tostring(v) end
    if #v > 48 then return ("<%d bytes> %q..."):format(#v, v:sub(1, 24)) end
    return ("%q"):format(v)
end

assert(gethiddenproperty, "gethiddenproperty missing")
assert(sethiddenproperty, "sethiddenproperty missing")

--------------------------------------------------------------- SharedString

log("=== SharedString (Tags) -- the new intern write path ===")

do
    local p = Instance.new("Part")

    -- basic round trip
    local okSet, setErr = pcall(sethiddenproperty, p, "Tags", "hello")
    if not okSet then
        check("set Tags = 'hello'", false, setErr)
    else
        local okGet, value = pcall(gethiddenproperty, p, "Tags")
        check("round trip 'hello'", okGet and value == "hello",
            okGet and short(value) or value)
    end

    -- empty string: must not be confused with "read failed"
    pcall(sethiddenproperty, p, "Tags", "")
    local okEmpty, emptyVal = pcall(gethiddenproperty, p, "Tags")
    check("round trip empty string", okEmpty and emptyVal == "", short(emptyVal))

    -- embedded NULs -- the property is a byte blob, not a C string
    local withNul = "a\0b\0c"
    pcall(sethiddenproperty, p, "Tags", withNul)
    local okNul, nulVal = pcall(gethiddenproperty, p, "Tags")
    check("round trip embedded NUL (len 5)", okNul and nulVal == withNul,
        okNul and ("len=" .. #tostring(nulVal)) or nulVal)

    -- SSO boundary: MSVC std::string switches to heap at 16 bytes
    for _, n in ipairs({ 15, 16, 17 }) do
        local s = string.rep("x", n)
        pcall(sethiddenproperty, p, "Tags", s)
        local okN, vN = pcall(gethiddenproperty, p, "Tags")
        check(("round trip len=%d (SSO boundary)"):format(n), okN and vN == s,
            okN and ("len=" .. #tostring(vN)) or vN)
    end

    -- over-aligned allocation path: cap+1 >= 0x1000
    for _, n in ipairs({ 4094, 4095, 4096, 8192 }) do
        local s = string.rep("A", n)
        local okBig = pcall(sethiddenproperty, p, "Tags", s)
        local okBigGet, bigVal = pcall(gethiddenproperty, p, "Tags")
        check(("round trip len=%d (large alloc)"):format(n),
            okBig and okBigGet and bigVal == s,
            okBigGet and ("got len=" .. #tostring(bigVal)) or "set/get errored")
    end
end

-- a real tag blob, produced by the engine, written onto a second instance
do
    local a = Instance.new("Part")
    CollectionService:AddTag(a, "alpha")
    CollectionService:AddTag(a, "beta")

    local okA, blob = pcall(gethiddenproperty, a, "Tags")
    if okA and type(blob) == "string" and #blob > 0 then
        local b = Instance.new("Part")
        pcall(sethiddenproperty, b, "Tags", blob)
        local okB, copied = pcall(gethiddenproperty, b, "Tags")
        check("copy engine tag blob between instances", okB and copied == blob,
            okB and short(copied) or copied)
    else
        check("read engine tag blob", false, "blob empty or unreadable: " .. short(blob))
    end
end

-- stress: this is what catches a wrong refcount. A double-release frees a live
-- interned entry, so the failure is a crash or garbage, not a mismatch.
do
    log("")
    log("=== SharedString stress (refcount) ===")

    local p = Instance.new("Part")
    local bad = 0

    for i = 1, 500 do
        local want = "tag_" .. i
        pcall(sethiddenproperty, p, "Tags", want)
        local ok, got = pcall(gethiddenproperty, p, "Tags")
        if not ok or got ~= want then
            bad += 1
            if bad <= 3 then
                log(("    iteration %d: wanted %q got %s"):format(i, want, short(got)))
            end
        end
    end
    check("500 set/get cycles", bad == 0, bad .. " mismatched")

    -- repeatedly interning the SAME value hits the existing-entry branch,
    -- which frees the incoming buffer immediately instead of storing it
    local same = string.rep("z", 64)
    local bad2 = 0
    for _ = 1, 500 do
        pcall(sethiddenproperty, p, "Tags", same)
        local ok, got = pcall(gethiddenproperty, p, "Tags")
        if not ok or got ~= same then bad2 += 1 end
    end
    check("500 cycles of an identical value (dedup branch)", bad2 == 0, bad2 .. " mismatched")
end

------------------------------------------------------------------ other types

log("")
log("=== other hidden property types ===")

local cases = {
    { class = "Part",   prop = "AttributesSerialize", write = nil },
    { class = "Part",   prop = "Color3uint8",         write = Color3.fromRGB(10, 20, 30) },
    { class = "Part",   prop = "size_xml",            write = Vector3.new(3, 4, 5) },
    { class = "Folder", prop = "UniqueId",            write = nil },
    { class = "Folder", prop = "HistoryId",           write = nil },
    { class = "Model",  prop = "WorldPivotData",      write = nil },
    { class = "Part",   prop = "BrickColor",          write = nil },
    { class = "Part",   prop = "Transparency",        write = 0.25 },
    { class = "Part",   prop = "Anchored",            write = true },
}

for _, c in ipairs(cases) do
    local okNew, inst = pcall(Instance.new, c.class)
    if not okNew then
        log(("  [skip] %s.%s -- cannot construct %s"):format(c.class, c.prop, c.class))
        continue
    end

    local okId, typeId, typeName = pcall(getpropertytypeid, inst, c.prop)
    if not okId or type(typeId) ~= "number" then
        log(("  [skip] %s.%s -- no descriptor"):format(c.class, c.prop))
        continue
    end

    local okGet, value, hidden = pcall(gethiddenproperty, inst, c.prop)
    log(("  %s.%s  type=%d(%s) hidden=%s value=%s")
        :format(c.class, c.prop, typeId, tostring(typeName), tostring(hidden), short(value)))

    if not okGet then
        check(("read %s.%s"):format(c.class, c.prop), false, value)
    elseif c.write ~= nil then
        local okW, wErr = pcall(sethiddenproperty, inst, c.prop, c.write)
        if not okW then
            check(("write %s.%s"):format(c.class, c.prop), false, wErr)
        else
            local okR, readBack = pcall(gethiddenproperty, inst, c.prop)
            check(("round trip %s.%s"):format(c.class, c.prop),
                okR and readBack == c.write,
                okR and short(readBack) or readBack)
        end
    end
end

--------------------------------------------------------------------- summary

log("")
log(("=== %d passed, %d failed ==="):format(pass, fail))

if writefile then
    writefile("test_hidden_properties.txt", table.concat(lines, "\n"))
    print("written -> test_hidden_properties.txt")
end
