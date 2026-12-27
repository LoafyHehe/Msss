--!nocheck
--!nolint

local RunService = game:GetService("RunService")

local pass, fail, skip = 0, 0, 0
local notes = {}

local function ok(label)
    pass += 1
    print(("  [PASS] %s"):format(label))
end

local function bad(label, detail)
    fail += 1
    local line = ("  [FAIL] %s%s"):format(label, detail and (" — " .. tostring(detail)) or "")
    print(line)
    table.insert(notes, line)
end

local function skipped(label, why)
    skip += 1
    print(("  [SKIP] %s — %s"):format(label, why))
end

local function check(label, cond, detail)
    if cond then ok(label) else bad(label, detail) end
end

local function section(name)
    print(("\n===== %s ====="):format(name))
end

local function ask(msg)
    print("\n>>> " .. msg)
end

-- Runs fn while counting Heartbeat frames, so we can tell whether a modal
-- dialog blocked the game thread or yielded properly.
local function callWatchingFrames(fn, ...)
    local frames = 0
    local conn = RunService.Heartbeat:Connect(function() frames += 1 end)
    local results = table.pack(pcall(fn, ...))
    conn:Disconnect()
    return frames, results
end

local function hasMethods(v, names)
    for _, n in ipairs(names) do
        if type(v[n]) ~= "function" then return false, n end
    end
    return true
end

-- 0 ------------------------------------------------------------------
section("0: globals")

local globals = { "openfiledialog", "openfilesdialog", "savefiledialog", "openfolderdialog" }
local missing = {}

for _, g in ipairs(globals) do
    if type(getgenv()[g] or _G[g]) == "function" then
        ok(g .. " is a function")
    else
        bad(g .. " missing")
        table.insert(missing, g)
    end
end

if #missing > 0 then
    print("\nAborting — missing globals: " .. table.concat(missing, ", "))
    return
end

-- 1 ------------------------------------------------------------------
section("1: savefiledialog(content, options) -> file?")

local MAGIC = "{ velocity = true, n = " .. tostring(os.time()) .. " }"

ask("SAVE dialog will open. Save as 'veltest.json' anywhere (Desktop is fine). Do NOT cancel.")

local frames, r = callWatchingFrames(savefiledialog, MAGIC, {
    title = "Velocity — save veltest.json",
    extensionFilter = { "json" },
    suggestedName = "veltest.json",
    defaultExtension = "json",
})

check("game kept rendering during the dialog (yield works)", frames > 0,
    ("only %d Heartbeat frames — dialog blocked the game thread"):format(frames))

local savedFile
if not r[1] then
    bad("savefiledialog errored", r[2])
elseif r[2] == nil then
    skipped("savefiledialog returned a file", "user cancelled")
    savedFile = nil
else
    savedFile = r[2]
    ok("savefiledialog returned a value")

    check("return is userdata", type(savedFile) == "userdata", type(savedFile))

    local allThere, firstMissing = hasMethods(savedFile,
        { "GetName", "IsFile", "IsFolder", "Delete", "Read", "Write", "Append" })
    check("file has the full item+file method set", allThere,
        "missing " .. tostring(firstMissing))

    check("IsFile() is true", savedFile:IsFile() == true)
    check("IsFolder() is false", savedFile:IsFolder() == false)
    check("GetName() returns a string", type(savedFile:GetName()) == "string",
        type(savedFile:GetName()))
    print("      GetName() = " .. tostring(savedFile:GetName()))
    print("      tostring() = " .. tostring(savedFile))

    local rok, contents = pcall(function() return savedFile:Read() end)
    if not rok then
        bad("Read() on the saved file", contents)
    else
        check("Read() returns exactly the content we passed in", contents == MAGIC,
            ("got %d bytes, expected %d"):format(#tostring(contents), #MAGIC))
    end

    -- Write then Append, verifying each through Read.
    local wok, werr = pcall(function() savedFile:Write("AAA") end)
    if not wok then
        bad("Write()", werr)
    else
        check("Write() replaced the contents", savedFile:Read() == "AAA", savedFile:Read())
    end

    local aok, aerr = pcall(function() savedFile:Append("BBB") end)
    if not aok then
        bad("Append()", aerr)
    else
        check("Append() appended", savedFile:Read() == "AAABBB", savedFile:Read())
    end

    pcall(function() savedFile:Write(MAGIC) end)

    -- Cross-type guard: folder methods must reject a file.
    local lok = pcall(function() return savedFile:List() end)
    check("List() on a file is rejected", not lok)
end

-- 2 ------------------------------------------------------------------
section("2: openfiledialog(options) -> file?")

ask("OPEN dialog will open. Pick the veltest.json you just saved. Do NOT cancel.")

local ok2, picked = pcall(openfiledialog, {
    title = "Velocity — pick veltest.json",
    extensionFilter = { "json" },
})

if not ok2 then
    bad("openfiledialog errored", picked)
elseif picked == nil then
    skipped("openfiledialog returned a file", "user cancelled")
else
    ok("openfiledialog returned a value")
    check("IsFile() is true", picked:IsFile() == true)

    local rok, contents = pcall(function() return picked:Read() end)
    if not rok then
        bad("Read() on the picked file", contents)
    else
        check("Read() round-tripped the saved content", contents == MAGIC,
            ("got %q"):format(tostring(contents):sub(1, 60)))
    end

    if savedFile then
        check("picked name matches the saved name",
            picked:GetName() == savedFile:GetName(),
            ("%s vs %s"):format(tostring(picked:GetName()), tostring(savedFile:GetName())))
    end
end

-- 3 ------------------------------------------------------------------
section("3: openfilesdialog(options) -> {file}?")

ask("MULTI-SELECT dialog will open. Ctrl+click TWO OR MORE files (any type). Do NOT cancel.")

local ok3, many = pcall(openfilesdialog, {
    title = "Velocity — select two or more files",
})

if not ok3 then
    bad("openfilesdialog errored", many)
elseif many == nil then
    skipped("openfilesdialog returned files", "user cancelled")
else
    check("returns a table", type(many) == "table", type(many))

    if type(many) == "table" then
        print(("      selected %d item(s)"):format(#many))
        check("array is populated", #many > 0)

        if #many < 2 then
            skipped("multi-select returned 2+ entries", "user picked only one file")
        else
            ok("multi-select returned 2+ entries")
        end

        local allFiles, allNamed = true, true
        for _, f in ipairs(many) do
            if type(f) ~= "userdata" or f:IsFile() ~= true then allFiles = false end
            if type(f:GetName()) ~= "string" then allNamed = false end
        end
        check("every entry is a file object", allFiles)
        check("every entry has a string GetName()", allNamed)

        for i, f in ipairs(many) do
            if i > 4 then break end
            print(("      [%d] %s"):format(i, tostring(f:GetName())))
        end
    end
end

-- 4 ------------------------------------------------------------------
section("4: openfolderdialog(options) -> folder?")

ask("FOLDER dialog will open. Pick any folder you can write to. Do NOT cancel.")

local ok4, folder = pcall(openfolderdialog, {
    title = "Velocity — pick a writable folder",
})

if not ok4 then
    bad("openfolderdialog errored", folder)
elseif folder == nil then
    skipped("openfolderdialog returned a folder", "user cancelled")
else
    ok("openfolderdialog returned a value")

    local allThere, firstMissing = hasMethods(folder,
        { "GetName", "IsFile", "IsFolder", "Delete", "List", "MakeFolder" })
    check("folder has the full item+folder method set", allThere,
        "missing " .. tostring(firstMissing))

    check("IsFolder() is true", folder:IsFolder() == true)
    check("IsFile() is false", folder:IsFile() == false)
    print("      GetName() = " .. tostring(folder:GetName()))

    -- Cross-type guard: file methods must reject a folder.
    local rok = pcall(function() return folder:Read() end)
    check("Read() on a folder is rejected", not rok)

    local lok, listed = pcall(function() return folder:List() end)
    if not lok then
        bad("List()", listed)
    else
        check("List() returns a table", type(listed) == "table", type(listed))
        print(("      List() -> %d entr(ies)"):format(#listed))

        local shapeOk = true
        for _, e in ipairs(listed) do
            if type(e) ~= "userdata" then
                shapeOk = false
                break
            end
            local a, b = e:IsFile(), e:IsFolder()
            if type(a) ~= "boolean" or type(b) ~= "boolean" or a == b then
                shapeOk = false
                break
            end
        end
        check("every List() entry is an item with exclusive IsFile/IsFolder", shapeOk)

        local rok2, deep = pcall(function() return folder:List(true) end)
        if rok2 and type(deep) == "table" then
            check("List(true) recurses (>= non-recursive count)", #deep >= #listed,
                ("recursive=%d shallow=%d"):format(#deep, #listed))
        else
            bad("List(true)", deep)
        end
    end

    -- MakeFolder + Delete, only ever on something this test created.
    local subName = "velocity_dialog_test_" .. tostring(math.random(100000, 999999))
    local mok, sub = pcall(function() return folder:MakeFolder(subName) end)

    if not mok then
        bad("MakeFolder()", sub)
    else
        ok("MakeFolder() returned a value")
        check("MakeFolder() result IsFolder()", sub:IsFolder() == true)
        check("MakeFolder() result is named as requested", sub:GetName() == subName,
            ("%s vs %s"):format(tostring(sub:GetName()), subName))

        local after = folder:List()
        local seen = false
        for _, e in ipairs(after) do
            if e:GetName() == subName then
                seen = true
                break
            end
        end
        check("new folder shows up in List()", seen)

        local dok, derr = pcall(function() sub:Delete() end)
        if not dok then
            bad("Delete() on the folder we created", derr)
        else
            ok("Delete() succeeded")
            local after2 = folder:List()
            local still = false
            for _, e in ipairs(after2) do
                if e:GetName() == subName then
                    still = true
                    break
                end
            end
            check("deleted folder is gone from List()", not still)
        end
    end

    -- Path traversal must not be reachable through MakeFolder.
    for _, evil in ipairs({ "..", "../escape", "..\\escape", "a/b", "a\\b", "" }) do
        local eok = pcall(function() return folder:MakeFolder(evil) end)
        check(("MakeFolder(%q) rejected"):format(evil), not eok)
    end
end

-- 5 ------------------------------------------------------------------
section("5: cancel returns nil")

ask("A dialog will open. CANCEL it this time (Esc or the Cancel button).")

local ok5, cancelled = pcall(openfiledialog, { title = "Velocity — press CANCEL" })

if not ok5 then
    bad("cancelling raised instead of returning nil", cancelled)
else
    check("cancel returns nil", cancelled == nil, tostring(cancelled))
end

-- 6 ------------------------------------------------------------------
section("6: argument handling")

check("savefiledialog with no content errors", not pcall(savefiledialog))
check("openfiledialog with no options is allowed to be called",
    type(openfiledialog) == "function")

-- summary ------------------------------------------------------------
section("SUMMARY")
print(("passed  = %d"):format(pass))
print(("failed  = %d"):format(fail))
print(("skipped = %d"):format(skip))

if #notes > 0 then
    print("\nfailures:")
    for _, n in ipairs(notes) do print("  " .. n) end
end

if savedFile then
    print("\nNote: veltest.json was left on disk where you saved it — delete it yourself.")
end

print("\ndone")
