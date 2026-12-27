#include "bytecode.h"

namespace luaudec {

Bytecode parseBytecode(const uint8_t* data, size_t size) {
    Reader r(data, size);
    Bytecode bc;

    bc.version = r.u8();
    if (bc.version == 0) throw std::runtime_error("bytecode blob is an error message, not a chunk");
    if (bc.version < 1 || bc.version > 13)
        throw std::runtime_error("unsupported bytecode version " + std::to_string(bc.version));

    if (bc.version >= 4) bc.typesVersion = r.u8();

    uint32_t stringCount = r.varint();
    bc.strings.reserve(stringCount);
    for (uint32_t i = 0; i < stringCount; ++i) {
        uint32_t len = r.varint();
        bc.strings.push_back(r.bytes(len));
    }

    // userdata type remapping table (types version 3+): a run of (u8 index,
    // varint nameref) pairs terminated by a zero index byte.
    if (bc.typesVersion >= 3) {
        uint8_t index = r.u8();
        while (index != 0) {
            r.varint();
            index = r.u8();
        }
    }

    uint32_t protoCount = r.varint();
    bc.protos.resize(protoCount);
    for (uint32_t i = 0; i < protoCount; ++i) {
        Proto& p = bc.protos[i];
        p.index = i;

        // Version 12 prepends every proto with its serialized size so newer
        // readers can skip trailing unknown fields. Capture the start offset
        // just past the size varint so we can advance past anything we don't
        // recognise at the end.
        uint32_t protoSize = 0;
        size_t protoStartOffset = 0;
        if (bc.version >= 12) {
            protoSize = r.varint();
            protoStartOffset = r.offset();
        }

        p.maxstacksize = r.u8();
        p.numparams = r.u8();
        p.nups = r.u8();
        p.isVararg = r.u8();

        if (bc.version >= 4) {
            p.flags = r.u8();
            uint32_t typesize = r.varint();
            if (typesize) {
                std::string t = r.bytes(typesize);
                p.typeinfo.assign(t.begin(), t.end());
            }
        }

        uint32_t sizecode = r.varint();
        p.code.resize(sizecode);
        for (uint32_t j = 0; j < sizecode; ++j) p.code[j] = r.u32();

        uint32_t sizek = r.varint();
        p.k.resize(sizek);
        for (uint32_t j = 0; j < sizek; ++j) {
            Constant& c = p.k[j];
            c.type = static_cast<KType>(r.u8());
            switch (c.type) {
                case KType::Nil:
                    break;
                case KType::Boolean:
                    c.boolean = r.u8() != 0;
                    break;
                case KType::Number:
                    c.number = r.f64();
                    break;
                case KType::String:
                    c.stringIndex = r.varint();
                    break;
                case KType::Import:
                    c.importId = r.u32();
                    break;
                case KType::Table: {
                    uint32_t keys = r.varint();
                    c.tableKeys.reserve(keys);
                    for (uint32_t x = 0; x < keys; ++x) c.tableKeys.push_back(r.varint());
                    break;
                }
                case KType::TableWithConstants: {
                    uint32_t keys = r.varint();
                    c.tableKeys.reserve(keys);
                    c.tableValues.reserve(keys);
                    for (uint32_t x = 0; x < keys; ++x) {
                        c.tableKeys.push_back(r.varint());
                        c.tableValues.push_back(r.i32());
                    }
                    break;
                }
                case KType::Closure:
                    c.closureProto = r.varint();
                    break;
                case KType::Vector:
                    for (int x = 0; x < 4; ++x) c.vec[x] = r.f32();
                    break;
                case KType::VectorD:
                    for (int x = 0; x < 4; ++x) c.vec[x] = r.f64();
                    break;
                case KType::Integer: {
                    bool negative = r.u8() != 0;
                    uint64_t magnitude = r.varint64();
                    c.integer = negative ? int64_t(~magnitude + 1) : int64_t(magnitude);
                    break;
                }
                case KType::ClassShape: {
                    c.classNameK = r.varint();
                    c.numProperties = r.varint();
                    c.numMethods = r.varint();
                    uint32_t total = c.numProperties + c.numMethods;
                    c.members.reserve(total);
                    for (uint32_t x = 0; x < total; ++x) c.members.push_back(r.varint());
                    break;
                }
                default:
                    throw std::runtime_error("unknown constant type " +
                                             std::to_string(int(c.type)) + " in proto " +
                                             std::to_string(i));
            }
        }

        uint32_t sizep = r.varint();
        p.protos.resize(sizep);
        for (uint32_t j = 0; j < sizep; ++j) p.protos[j] = r.varint();

        p.linedefined = r.varint();
        p.debugNameIndex = r.varint();

        p.hasLineInfo = r.u8() != 0;
        if (p.hasLineInfo) {
            uint8_t linegaplog2 = r.u8();
            int intervals = ((int(sizecode) - 1) >> linegaplog2) + 1;
            if (sizecode == 0) intervals = 0;

            std::vector<uint8_t> deltas(sizecode);
            uint8_t last = 0;
            for (uint32_t j = 0; j < sizecode; ++j) {
                last = uint8_t(last + r.u8());
                deltas[j] = last;
            }
            std::vector<int> abs(intervals);
            int lastline = 0;
            for (int j = 0; j < intervals; ++j) {
                lastline += r.i32();
                abs[j] = lastline;
            }
            p.lineInfo.resize(sizecode);
            for (uint32_t j = 0; j < sizecode; ++j)
                p.lineInfo[j] = abs.empty() ? int(deltas[j])
                                            : abs[j >> linegaplog2] + int(deltas[j]);
        }

        p.hasDebugInfo = r.u8() != 0;
        if (p.hasDebugInfo) {
            uint32_t sizelocvars = r.varint();
            p.locvars.resize(sizelocvars);
            for (uint32_t j = 0; j < sizelocvars; ++j) {
                LocalVar& lv = p.locvars[j];
                lv.nameIndex = r.varint();
                lv.startpc = r.varint();
                lv.endpc = r.varint();
                lv.reg = r.u8();
            }
            uint32_t sizeupvalues = r.varint();
            p.upvalueNames.resize(sizeupvalues);
            for (uint32_t j = 0; j < sizeupvalues; ++j) p.upvalueNames[j] = r.varint();
        }

        // Version 11: feedback vector for the inliner. Each slot is
        // (u8 kind, varint pc); the only shipped kind so far is LFT_CALLTARGET
        // (0). We don't use it during decompilation, just consume the bytes.
        if (bc.version >= 11) {
            uint32_t feedbackvecsize = r.varint();
            for (uint32_t j = 0; j < feedbackvecsize; ++j) {
                r.u8();       // slottype (== LFT_CALLTARGET on shipped v11+)
                r.varint();   // pc
            }
        }

        // Version 12: serialized cost for inlinable protos.
        if (bc.version >= 12) {
            constexpr uint8_t LPF_INLINABLE = 1 << 3;
            if (p.flags & LPF_INLINABLE) r.varint64();
        }

        // Version 12: skip any trailing unknown data using the proto-size
        // prefix. If we already consumed everything the reader knows about,
        // this is a no-op.
        if (bc.version >= 12) {
            const size_t protoEnd = protoStartOffset + protoSize;
            if (r.offset() > protoEnd)
                throw std::runtime_error("proto " + std::to_string(i) +
                                         " overran its serialized size prefix");
            if (r.offset() < protoEnd) r.skip(protoEnd - r.offset());
        }
    }

    bc.mainId = r.varint();
    if (bc.mainId >= bc.protos.size())
        throw std::runtime_error("main proto index out of range");
    return bc;
}

}  // namespace luaudec
