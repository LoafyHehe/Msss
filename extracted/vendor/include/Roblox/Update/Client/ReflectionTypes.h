#pragma once
#include <cstdint>

// RBX::Reflection::ReflectionType -- PropertyDescriptor -> Type(0x68) -> Tag(0x30).
//
// Extracted from RobloxStudio.app 2026 (mac x86_64) by walking all 731
// RBX::Reflection::Type::getSingleton<T>() instantiations and reading the
// ReflectionType immediate handed to Type::Type. Two ctor overloads exist:
//
//   Type(const char* name,                   ReflectionType, bool,bool,bool,bool)  // id in edx
//   Type(const char* name, const char* tag,  ReflectionType, bool,bool,bool,bool)  // id in ecx
//
// All 29 ids previously dumped at runtime against the live client agree with
// this table exactly, so the mac 2026 build and the Windows client share one
// numbering. Re-extract after a Roblox update -- ids shift when types are
// inserted (2023 -> 2026 moved everything above 30 by +1, then +2 past 55).
//
// Enum and RefType never appear in a getSingleton<T> instantiation: enums are
// built by EnumDesc<T>::singleton() and instance references by a non-template
// ctor. Their ids are fixed by position (the gaps at 33 and 51) and were both
// confirmed at runtime.

namespace vel::rbx::reflection {

    enum Type : uint32_t
    {
        Bool = 0x1,
        Int = 0x2,
        Int64 = 0x3,
        Float = 0x4,
        Double = 0x5,
        String = 0x6,
        Ray = 0xA,
        Vector2 = 0xB,
        Vector3 = 0xC,
        Vector2Int16 = 0xD,
        Vector3Int16 = 0xE,
        Rect2d = 0xF,
        CoordinateFrame = 0x10,
        Color3 = 0x11,
        Color3uint8 = 0x12,
        UDim = 0x13,
        UDim2 = 0x14,
        Faces = 0x15,
        Axes = 0x16,
        Region3 = 0x17,
        Region3Int16 = 0x18,
        PhysicalProperties = 0x1B,
        BrickColor = 0x1C,
        SystemAddress = 0x1D,
        BinaryString = 0x1E,
        Enum = 0x21,
        Tuple = 0x23,
        ValueArray = 0x24,
        ValueTable = 0x25,
        ValueMap = 0x26,
        ColorSequence = 0x2A,
        ColorSequenceKeypoint = 0x2B,
        NumberRange = 0x2C,
        NumberSequence = 0x2D,
        NumberSequenceKeypoint = 0x2E,
        ContentId = 0x31,
        PathWaypoint = 0x3B,
        SharedString = 0x3F,
        DateTime = 0x40,
        OptionalCoordinateFrame = 0x47,
        UniqueId = 0x49,
        Font = 0x4A,
        SecurityCapabilities = 0x52,
        Buffer = 0x56,
        ReplicationPV = 0x59,
        FacsReplicationData = 0x5A,
        ContentSecurityPolicy = 0x5C,
        NetAssetHandle = 0x5D,
        NetAssetRef = 0x5E,
        Instance = 0x5F
    };

}
