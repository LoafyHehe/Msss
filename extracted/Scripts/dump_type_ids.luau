--!nocheck
--!nolint

-- Verifies the ReflectionType table extracted from RobloxStudio.app 2026 against
-- the live client, and reports anything the table gets wrong.
--
-- The ids are no longer discovered here -- they came out of IDA by reading the
-- ReflectionType immediate passed to Type::Type in all 731
-- Type::getSingleton<T>() instantiations. This script only confirms them.
--
-- Two passes:
--   1. targeted -- the rare types, probed on the exact class that owns the
--      PropDescriptor<Class, T> instantiation found in the mac build.
--   2. sweep    -- every property of every reachable class, to catch any id
--      whose name disagrees with the table.

local HttpService = game:GetService("HttpService")

local OUT_FILE = "dump_type_ids.txt"

assert(getpropertytypeid, "getpropertytypeid missing (rebuild required)")

--------------------------------------------------------------- expected table

local EXPECTED = {
    [0] = "null", "bool", "int", "int64", "float", "double", "string",
    "ProtectedString", "Instance", "Instances", "Ray", "Vector2", "Vector3",
    "Vector2int16", "Vector3int16", "Rect2D", "CoordinateFrame", "Color3",
    "Color3uint8", "UDim", "UDim2", "Faces", "Axes", "Region3", "Region3int16",
    "CellId", "GuidData", "PhysicalProperties", "BrickColor", "SystemAddress",
    "BinaryString", "Surface", "CollectionHandle", "Enum", "Property", "Tuple",
    "Array", "Dictionary", "Map", "Variant", "GenericFunction", "Function",
    "ColorSequence", "ColorSequenceKeypoint", "NumberRange", "NumberSequence",
    "NumberSequenceKeypoint", "InputObject", "Connection", "ContentId",
    "DescribedBase", "RefType", "QFont", "QDir", "EventInstance", "TweenInfo",
    "DockWidgetPluginGuiInfo", "PluginDrag", "Random", "PathWaypoint",
    "FloatCurveKey", "RotationCurveKey", "ValueCurveKey", "SharedString",
    "DateTime", "RaycastParams", "RaycastResult", "OverlapParams", "LazyTable",
    "DebugTable", "CatalogSearchParams", "OptionalCoordinateFrame",
    "CSGPropertyData", "UniqueId", "Font", "SharedTable", "SharedTableIterator",
    "AnimationMask", "AnimationPose", "ClipEvaluator", "OpenCloudModel",
    "InstanceRef", "SecurityCapabilities", "ArticulatedJoint",
    "AnimationContext", "Secret", "buffer", "integer", "Path2DControlPoint",
    "ReplicationPV", "FacsReplicationData", "AnimationMaskModifier", "Content",
    "NetAssetHandle", "NetAssetRef", "Object", "AdReward", "AssetContentMap",
    "SlimReplicationData", "User", "WebViewParams", "AnimTrackPlayState",
    "AnimTrackMetadata", "AnimTrackWeight", "ScopedInstanceIdentity",
}

-- Enum and RefType are positional -- no getSingleton<T> instantiation exists for
-- them, so the client is the only place their ids can be confirmed.
local POSITIONAL = { [33] = true, [51] = true }

-- class -> properties, from the PropDescriptor<Class, T> owners in the mac build.
local TARGETED = {
    { "Part",             { "Color3uint8", "size_xml", "NetworkOwnerV3", "NetworkOwner",
                            "TopSurfaceInput", "BottomSurfaceInput" } },
    { "Model",            { "WorldPivotData", "ModelMeshCFrame", "ModelMeshData",
                            "ModelMeshSize", "NeedsPivotMigration", "ScaleFactor" } },
    { "Folder",           { "UniqueId", "HistoryId", "Capabilities",
                            "SandboxedCapabilities", "DefinesCapabilities",
                            "AttributesSerialize", "Tags" } },
    { "Terrain",          { "SmoothGrid", "ClusterGridV3", "MaterialColors",
                            "AcquisitionMethod", "Decoration" } },
    { "Animation",        { "AnimationId", "AnimationContent" } },
    { "ImageButton",      { "Image", "ImageContent", "HoverImageContent",
                            "PressedImageContent", "LocalizedImageContent" } },
    { "StyleRule",        { "PropertiesSerialize", "PropertyTransitionsSerialize",
                            "Selector", "Priority" } },
    { "KeyframeSequence", { "Guid", "GuidBinaryString" } },
    { "LocalScript",      { "Source", "ScriptGuid" } },
    { "Players",          { "LocalPlayer" } },
    { "Sound",            { "SoundId", "SoundContent" } },
}

--------------------------------------------------------------- instance supply

local liveExact, liveAll = {}, {}

local function harvest(list)
    for _, inst in ipairs(list) do
        local okCls, cls = pcall(function() return inst.ClassName end)
        if okCls and cls and not liveExact[cls] then
            liveExact[cls] = inst
            table.insert(liveAll, inst)
        end
    end
end

harvest(getinstances())
pcall(function() harvest(game:GetDescendants()) end)

local instanceCache = {}

local function instanceOf(className)
    local hit = instanceCache[className]
    if hit ~= nil then return hit or nil end

    local found = liveExact[className]

    if not found then
        local okNew, created = pcall(Instance.new, className)
        if okNew and typeof(created) == "Instance" then found = created end
    end

    if not found then
        for _, inst in ipairs(liveAll) do
            local okIsA, isA = pcall(function() return inst:IsA(className) end)
            if okIsA and isA then found = inst break end
        end
    end

    instanceCache[className] = found or false
    return found
end

--------------------------------------------------------------------- reporting

local lines = {}
local function emit(s)
    table.insert(lines, s)
    print(s)
end

local seen      = {}   -- id -> name reported by the client
local mismatch  = {}
local unlisted  = {}

local function note(id, name)
    if name == nil then return end
    seen[id] = seen[id] or name

    local want = EXPECTED[id]
    if want == nil then
        if not unlisted[id] then unlisted[id] = name end
    elseif want ~= name and not POSITIONAL[id] then
        local key = id .. "|" .. name
        mismatch[key] = ("id %d: table says %s, client says %s"):format(id, want, name)
    end
end

local function probe(className, propName)
    local inst = instanceOf(className)
    if not inst then return nil end

    local ok, id, typeName = pcall(getpropertytypeid, inst, propName)
    if not ok or type(id) ~= "number" then return nil end

    note(id, typeName)
    return id, typeName
end

------------------------------------------------------------- pass 1: targeted

emit("=== targeted (rare types, on their owning class) ===")

for _, entry in ipairs(TARGETED) do
    local className, props = entry[1], entry[2]
    if not instanceOf(className) then
        emit(("  %-16s <no instance>"):format(className))
    else
        for _, propName in ipairs(props) do
            local id, typeName = probe(className, propName)
            if id then
                local want = EXPECTED[id]
                local flag = (want == nil and "  NEW")
                    or (want ~= typeName and not POSITIONAL[id] and "  MISMATCH")
                    or ""
                emit(("  %-16s %-26s -> %-4d %s%s")
                    :format(className, propName, id, tostring(typeName), flag))
            else
                emit(("  %-16s %-26s -> <no descriptor>"):format(className, propName))
            end
        end
    end
end
emit("")

---------------------------------------------------------------- pass 2: sweep

local okDump, dump, version = pcall(function()
    local v = game:HttpGet("https://setup.rbxcdn.com/versionQTStudio"):gsub("%s+", "")
    return HttpService:JSONDecode(
        game:HttpGet("https://setup.rbxcdn.com/" .. v .. "-API-Dump.json")), v
end)

local probed, unreached = 0, 0

if not okDump then
    emit("sweep skipped -- API dump fetch failed: " .. tostring(dump))
else
    for _, class in ipairs(dump.Classes) do
        local inst = instanceOf(class.Name)
        if not inst then
            unreached += 1
        else
            for _, m in ipairs(class.Members or {}) do
                if m.MemberType == "Property" then
                    probed += 1
                    probe(class.Name, m.Name)
                end
            end
        end
    end
end

------------------------------------------------------------------------ result

local ids = {}
for id in pairs(seen) do table.insert(ids, id) end
table.sort(ids)

emit(("=== coverage (dump %s) ==="):format(tostring(version)))
emit(("swept %d properties, %d classes unreachable, %d distinct ids observed")
    :format(probed, unreached, #ids))
emit("")

for _, id in ipairs(ids) do
    local want = EXPECTED[id]
    emit(("  %-4d %-26s %s"):format(id, seen[id],
        want == nil and "<< not in table"
            or (want ~= seen[id] and not POSITIONAL[id]) and ("<< table says " .. want)
            or (POSITIONAL[id] and "(positional)" or "ok")))
end
emit("")

local problems = {}
for _, v in pairs(mismatch) do table.insert(problems, v) end
for id, name in pairs(unlisted) do
    table.insert(problems, ("id %d (%s) is not in the table"):format(id, name))
end
table.sort(problems)

emit("=== problems ===")
emit(#problems > 0 and table.concat(problems, "\n") or "(none -- table agrees with the client)")
emit("")

local missing = {}
for id = 0, #EXPECTED do
    if EXPECTED[id] and not seen[id] then
        table.insert(missing, ("%d=%s"):format(id, EXPECTED[id]))
    end
end
emit(("=== in the table but never observed (%d) ==="):format(#missing))
emit(table.concat(missing, ", "))

if writefile then
    writefile(OUT_FILE, table.concat(lines, "\n"))
    print("written -> " .. OUT_FILE)
end
