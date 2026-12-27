#pragma once
#include "sponge.h"
#include <cstdint>
#include <limits>

#include <string>
#include <vector>
#include <span>
#include <iomanip>
#include <sstream>

namespace sha3_384 {

    static constexpr size_t DIGEST_BIT_LEN = 384;

    static constexpr size_t DIGEST_LEN = DIGEST_BIT_LEN / 8;

    static constexpr size_t CAPACITY = 2 * DIGEST_BIT_LEN;

    static constexpr size_t RATE = 1600 - CAPACITY;

    static constexpr uint8_t DOM_SEP = 0b00000010;

    static constexpr size_t DOM_SEP_BW = 2;

    constexpr size_t sha3_384_DIGEST_LEN = sha3_384::DIGEST_LEN;

    struct sha3_384_t
    {
    private:
        uint64_t state[keccak::LANE_CNT]{};
        size_t offset = 0;
        alignas(4) bool finalized = false;
        alignas(4) bool squeezed = false;

    public:

        forceinline constexpr sha3_384_t() = default;

        forceinline constexpr void absorb(std::span<const uint8_t> msg)
        {
            if (!finalized) {
                sponge::absorb<RATE>(state, offset, msg);
            }
        }

        forceinline constexpr void finalize()
        {
            if (!finalized) {
                sponge::finalize<DOM_SEP, DOM_SEP_BW, RATE>(state, offset);
                finalized = true;
            }
        }

        forceinline constexpr void digest(std::span<uint8_t, DIGEST_LEN> md)
        {
            if (finalized && !squeezed) {
                size_t squeezable = RATE / std::numeric_limits<uint8_t>::digits;
                sponge::squeeze<RATE>(state, squeezable, md);

                squeezed = true;
            }
        }

        forceinline constexpr void reset()
        {
            std::fill(std::begin(state), std::end(state), 0);
            offset = 0;
            finalized = false;
            squeezed = false;
        }
    };

    std::string to_hex_from_bytes(std::span<const uint8_t> bytes)
    {
        std::stringstream ss;
        ss << std::hex;

        for (size_t i = 0; i < bytes.size(); i++) {
            ss << std::setw(2) << std::setfill('0') << static_cast<uint32_t>(bytes[i]);
        }

        return ss.str();
    }

    std::string sha3_384_hash(std::string Message) {
        size_t ilen = Message.length();

        std::vector<uint8_t> hased_msg_bytes(ilen, 0);

        for (size_t i = 0; i < ilen; i++) {
            hased_msg_bytes[i] = static_cast<uint8_t>(Message[i]);
        }

        std::vector<uint8_t> dig(sha3_384_DIGEST_LEN, 0);
        auto _dig = std::span<uint8_t, sha3_384_DIGEST_LEN>(dig);

        sha3_384::sha3_384_t hasher;
        hasher.absorb(hased_msg_bytes);
        hasher.finalize();
        hasher.digest(_dig);

        return to_hex_from_bytes(dig);
    }

}