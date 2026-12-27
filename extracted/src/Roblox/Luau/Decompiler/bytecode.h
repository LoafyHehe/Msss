// Luau bytecode container: structures + reader.
//
// Format follows luau-lang/luau VM/src/lvmload.cpp (luau_load).  Versions 1..12
// and type-info versions 0..3 are accepted:
//   v10 adds LBC_CONSTANT_CLASS_SHAPE (already in KType).
//   v11 adds a per-proto feedback vector (consumed, not used).
//   v12 prepends each proto with its serialized size and appends an optional
//       inliner cost; the size prefix lets us skip any trailing unknown data
//       instead of failing on future format extensions.
#pragma once

#include <cstdint>
#include <cstring>
#include <stdexcept>
#include <string>
#include <vector>

namespace luaudec {

// Matches LuauBytecodeConstants in Common/include/Luau/Bytecode.h.
enum class KType : uint8_t {
    Nil = 0,
    Boolean = 1,
    Number = 2,
    String = 3,
    Import = 4,
    Table = 5,
    Closure = 6,
    Vector = 7,
    TableWithConstants = 8,  // bytecode version 7+
    Integer = 9,             // bytecode version 8+
    ClassShape = 10,         // bytecode version 10+
    VectorD = 11,
};

struct Constant {
    KType type = KType::Nil;
    bool boolean = false;
    double number = 0.0;
    int64_t integer = 0;
    double vec[4] = {0, 0, 0, 0};
    uint32_t stringIndex = 0;   // 1-based into the string table, 0 == none
    uint32_t importId = 0;      // packed import path
    uint32_t closureProto = 0;
    std::vector<uint32_t> tableKeys;      // constant indices used as keys
    std::vector<int32_t> tableValues;     // parallel to tableKeys for TableWithConstants
    // ClassShape
    uint32_t classNameK = 0;
    uint32_t numProperties = 0;
    uint32_t numMethods = 0;
    std::vector<uint32_t> members;
};

struct LocalVar {
    uint32_t nameIndex = 0;
    uint32_t startpc = 0;
    uint32_t endpc = 0;
    uint8_t reg = 0;
};

struct Proto {
    uint8_t maxstacksize = 0;
    uint8_t numparams = 0;
    uint8_t nups = 0;
    uint8_t isVararg = 0;
    uint8_t flags = 0;

    std::vector<uint8_t> typeinfo;
    std::vector<uint32_t> code;
    std::vector<Constant> k;
    std::vector<uint32_t> protos;  // indices into Bytecode::protos

    uint32_t linedefined = 0;
    uint32_t debugNameIndex = 0;

    bool hasLineInfo = false;
    std::vector<int> lineInfo;  // absolute line per instruction word

    bool hasDebugInfo = false;
    std::vector<LocalVar> locvars;
    std::vector<uint32_t> upvalueNames;

    uint32_t index = 0;  // own index, for cross references
};

struct Bytecode {
    uint8_t version = 0;
    uint8_t typesVersion = 0;
    std::vector<std::string> strings;
    std::vector<Proto> protos;
    uint32_t mainId = 0;

    const std::string& str(uint32_t oneBased) const {
        static const std::string empty;
        if (oneBased == 0 || oneBased > strings.size()) return empty;
        return strings[oneBased - 1];
    }
};

class Reader {
public:
    Reader(const uint8_t* data, size_t size) : data_(data), size_(size) {}

    uint8_t u8() {
        need(1);
        return data_[off_++];
    }
    uint32_t u32() {
        need(4);
        uint32_t v;
        std::memcpy(&v, data_ + off_, 4);
        off_ += 4;
        return v;
    }
    int32_t i32() { return static_cast<int32_t>(u32()); }
    float f32() {
        need(4);
        float v;
        std::memcpy(&v, data_ + off_, 4);
        off_ += 4;
        return v;
    }
    double f64() {
        need(8);
        double v;
        std::memcpy(&v, data_ + off_, 8);
        off_ += 8;
        return v;
    }
    uint32_t varint() {
        uint32_t result = 0, shift = 0;
        uint8_t b;
        do {
            b = u8();
            result |= uint32_t(b & 127) << shift;
            shift += 7;
            if (shift > 35) throw std::runtime_error("varint too long");
        } while (b & 128);
        return result;
    }
    uint64_t varint64() {
        uint64_t result = 0;
        uint32_t shift = 0;
        uint8_t b;
        do {
            b = u8();
            result |= uint64_t(b & 127) << shift;
            shift += 7;
            if (shift > 70) throw std::runtime_error("varint64 too long");
        } while (b & 128);
        return result;
    }
    std::string bytes(size_t n) {
        need(n);
        std::string s(reinterpret_cast<const char*>(data_ + off_), n);
        off_ += n;
        return s;
    }
    void skip(size_t n) {
        need(n);
        off_ += n;
    }

    size_t offset() const { return off_; }
    size_t remaining() const { return size_ - off_; }
    bool eof() const { return off_ >= size_; }

private:
    void need(size_t n) const {
        if (off_ + n > size_) throw std::runtime_error("unexpected end of bytecode");
    }
    const uint8_t* data_;
    size_t size_;
    size_t off_ = 0;
};

// Parses a whole bytecode blob.  Throws std::runtime_error on malformed input.
Bytecode parseBytecode(const uint8_t* data, size_t size);

}  // namespace luaudec
