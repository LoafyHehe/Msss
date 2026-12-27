#include "AES.h"
#include "base64.h"

#include <windows.h>
#include <bcrypt.h>
#pragma comment(lib, "bcrypt.lib")

#include <algorithm>
#include <cctype>
#include <cstring>
#include <vector>

namespace {

static const std::uint8_t SBOX[256] = {
    0x63,0x7c,0x77,0x7b,0xf2,0x6b,0x6f,0xc5,0x30,0x01,0x67,0x2b,0xfe,0xd7,0xab,0x76,
    0xca,0x82,0xc9,0x7d,0xfa,0x59,0x47,0xf0,0xad,0xd4,0xa2,0xaf,0x9c,0xa4,0x72,0xc0,
    0xb7,0xfd,0x93,0x26,0x36,0x3f,0xf7,0xcc,0x34,0xa5,0xe5,0xf1,0x71,0xd8,0x31,0x15,
    0x04,0xc7,0x23,0xc3,0x18,0x96,0x05,0x9a,0x07,0x12,0x80,0xe2,0xeb,0x27,0xb2,0x75,
    0x09,0x83,0x2c,0x1a,0x1b,0x6e,0x5a,0xa0,0x52,0x3b,0xd6,0xb3,0x29,0xe3,0x2f,0x84,
    0x53,0xd1,0x00,0xed,0x20,0xfc,0xb1,0x5b,0x6a,0xcb,0xbe,0x39,0x4a,0x4c,0x58,0xcf,
    0xd0,0xef,0xaa,0xfb,0x43,0x4d,0x33,0x85,0x45,0xf9,0x02,0x7f,0x50,0x3c,0x9f,0xa8,
    0x51,0xa3,0x40,0x8f,0x92,0x9d,0x38,0xf5,0xbc,0xb6,0xda,0x21,0x10,0xff,0xf3,0xd2,
    0xcd,0x0c,0x13,0xec,0x5f,0x97,0x44,0x17,0xc4,0xa7,0x7e,0x3d,0x64,0x5d,0x19,0x73,
    0x60,0x81,0x4f,0xdc,0x22,0x2a,0x90,0x88,0x46,0xee,0xb8,0x14,0xde,0x5e,0x0b,0xdb,
    0xe0,0x32,0x3a,0x0a,0x49,0x06,0x24,0x5c,0xc2,0xd3,0xac,0x62,0x91,0x95,0xe4,0x79,
    0xe7,0xc8,0x37,0x6d,0x8d,0xd5,0x4e,0xa9,0x6c,0x56,0xf4,0xea,0x65,0x7a,0xae,0x08,
    0xba,0x78,0x25,0x2e,0x1c,0xa6,0xb4,0xc6,0xe8,0xdd,0x74,0x1f,0x4b,0xbd,0x8b,0x8a,
    0x70,0x3e,0xb5,0x66,0x48,0x03,0xf6,0x0e,0x61,0x35,0x57,0xb9,0x86,0xc1,0x1d,0x9e,
    0xe1,0xf8,0x98,0x11,0x69,0xd9,0x8e,0x94,0x9b,0x1e,0x87,0xe9,0xce,0x55,0x28,0xdf,
    0x8c,0xa1,0x89,0x0d,0xbf,0xe6,0x42,0x68,0x41,0x99,0x2d,0x0f,0xb0,0x54,0xbb,0x16
};

static const std::uint8_t INV_SBOX[256] = {
    0x52,0x09,0x6a,0xd5,0x30,0x36,0xa5,0x38,0xbf,0x40,0xa3,0x9e,0x81,0xf3,0xd7,0xfb,
    0x7c,0xe3,0x39,0x82,0x9b,0x2f,0xff,0x87,0x34,0x8e,0x43,0x44,0xc4,0xde,0xe9,0xcb,
    0x54,0x7b,0x94,0x32,0xa6,0xc2,0x23,0x3d,0xee,0x4c,0x95,0x0b,0x42,0xfa,0xc3,0x4e,
    0x08,0x2e,0xa1,0x66,0x28,0xd9,0x24,0xb2,0x76,0x5b,0xa2,0x49,0x6d,0x8b,0xd1,0x25,
    0x72,0xf8,0xf6,0x64,0x86,0x68,0x98,0x16,0xd4,0xa4,0x5c,0xcc,0x5d,0x65,0xb6,0x92,
    0x6c,0x70,0x48,0x50,0xfd,0xed,0xb9,0xda,0x5e,0x15,0x46,0x57,0xa7,0x8d,0x9d,0x84,
    0x90,0xd8,0xab,0x00,0x8c,0xbc,0xd3,0x0a,0xf7,0xe4,0x58,0x05,0xb8,0xb3,0x45,0x06,
    0xd0,0x2c,0x1e,0x8f,0xca,0x3f,0x0f,0x02,0xc1,0xaf,0xbd,0x03,0x01,0x13,0x8a,0x6b,
    0x3a,0x91,0x11,0x41,0x4f,0x67,0xdc,0xea,0x97,0xf2,0xcf,0xce,0xf0,0xb4,0xe6,0x73,
    0x96,0xac,0x74,0x22,0xe7,0xad,0x35,0x85,0xe2,0xf9,0x37,0xe8,0x1c,0x75,0xdf,0x6e,
    0x47,0xf1,0x1a,0x71,0x1d,0x29,0xc5,0x89,0x6f,0xb7,0x62,0x0e,0xaa,0x18,0xbe,0x1b,
    0xfc,0x56,0x3e,0x4b,0xc6,0xd2,0x79,0x20,0x9a,0xdb,0xc0,0xfe,0x78,0xcd,0x5a,0xf4,
    0x1f,0xdd,0xa8,0x33,0x88,0x07,0xc7,0x31,0xb1,0x12,0x10,0x59,0x27,0x80,0xec,0x5f,
    0x60,0x51,0x7f,0xa9,0x19,0xb5,0x4a,0x0d,0x2d,0xe5,0x7a,0x9f,0x93,0xc9,0x9c,0xef,
    0xa0,0xe0,0x3b,0x4d,0xae,0x2a,0xf5,0xb0,0xc8,0xeb,0xbb,0x3c,0x83,0x53,0x99,0x61,
    0x17,0x2b,0x04,0x7e,0xba,0x77,0xd6,0x26,0xe1,0x69,0x14,0x63,0x55,0x21,0x0c,0x7d
};

static const std::uint8_t RCON[8] = { 0x00, 0x01, 0x02, 0x04, 0x08, 0x10, 0x20, 0x40 };

static inline std::uint8_t xtime(std::uint8_t a) {
    return static_cast<std::uint8_t>((a << 1) ^ ((a >> 7) * 0x1b));
}

static void key_expansion(const std::uint8_t* key, std::uint8_t* rk) {
    const int Nk = 8;
    const int words = 4 * (14 + 1);

    std::memcpy(rk, key, Nk * 4);

    std::uint8_t t[4];
    for (int i = Nk; i < words; ++i) {
        t[0] = rk[(i - 1) * 4 + 0];
        t[1] = rk[(i - 1) * 4 + 1];
        t[2] = rk[(i - 1) * 4 + 2];
        t[3] = rk[(i - 1) * 4 + 3];

        if (i % Nk == 0) {

            std::uint8_t r = t[0];
            t[0] = t[1]; t[1] = t[2]; t[2] = t[3]; t[3] = r;

            t[0] = SBOX[t[0]]; t[1] = SBOX[t[1]]; t[2] = SBOX[t[2]]; t[3] = SBOX[t[3]];

            t[0] ^= RCON[i / Nk];
        } else if (i % Nk == 4) {

            t[0] = SBOX[t[0]]; t[1] = SBOX[t[1]]; t[2] = SBOX[t[2]]; t[3] = SBOX[t[3]];
        }

        rk[i * 4 + 0] = rk[(i - Nk) * 4 + 0] ^ t[0];
        rk[i * 4 + 1] = rk[(i - Nk) * 4 + 1] ^ t[1];
        rk[i * 4 + 2] = rk[(i - Nk) * 4 + 2] ^ t[2];
        rk[i * 4 + 3] = rk[(i - Nk) * 4 + 3] ^ t[3];
    }
}

static inline void add_round_key(std::uint8_t* s, const std::uint8_t* k) {
    for (int i = 0; i < 16; ++i) s[i] ^= k[i];
}

static inline void sub_bytes(std::uint8_t* s) {
    for (int i = 0; i < 16; ++i) s[i] = SBOX[s[i]];
}

static inline void inv_sub_bytes(std::uint8_t* s) {
    for (int i = 0; i < 16; ++i) s[i] = INV_SBOX[s[i]];
}

static inline void shift_rows(std::uint8_t* s) {
    std::uint8_t t;
    t = s[1];  s[1]  = s[5];  s[5]  = s[9];  s[9]  = s[13]; s[13] = t;
    t = s[2];  s[2]  = s[10]; s[10] = t;
    t = s[6];  s[6]  = s[14]; s[14] = t;
    t = s[3];  s[3]  = s[15]; s[15] = s[11]; s[11] = s[7];  s[7]  = t;
}

static inline void inv_shift_rows(std::uint8_t* s) {
    std::uint8_t t;
    t = s[13]; s[13] = s[9];  s[9]  = s[5];  s[5]  = s[1]; s[1] = t;
    t = s[2];  s[2]  = s[10]; s[10] = t;
    t = s[6];  s[6]  = s[14]; s[14] = t;
    t = s[3];  s[3]  = s[7];  s[7]  = s[11]; s[11] = s[15]; s[15] = t;
}

static inline void mix_columns(std::uint8_t* s) {
    for (int c = 0; c < 16; c += 4) {
        std::uint8_t s0 = s[c], s1 = s[c+1], s2 = s[c+2], s3 = s[c+3];
        std::uint8_t t  = s0 ^ s1 ^ s2 ^ s3;
        s[c]   = s0 ^ t ^ xtime(static_cast<std::uint8_t>(s0 ^ s1));
        s[c+1] = s1 ^ t ^ xtime(static_cast<std::uint8_t>(s1 ^ s2));
        s[c+2] = s2 ^ t ^ xtime(static_cast<std::uint8_t>(s2 ^ s3));
        s[c+3] = s3 ^ t ^ xtime(static_cast<std::uint8_t>(s3 ^ s0));
    }
}

static inline void inv_mix_columns(std::uint8_t* s) {
    for (int c = 0; c < 16; c += 4) {
        std::uint8_t s0 = s[c], s1 = s[c+1], s2 = s[c+2], s3 = s[c+3];
        std::uint8_t u = xtime(xtime(static_cast<std::uint8_t>(s0 ^ s2)));
        std::uint8_t v = xtime(xtime(static_cast<std::uint8_t>(s1 ^ s3)));
        s0 ^= u; s1 ^= v; s2 ^= u; s3 ^= v;
        std::uint8_t t = s0 ^ s1 ^ s2 ^ s3;
        s[c]   = s0 ^ t ^ xtime(static_cast<std::uint8_t>(s0 ^ s1));
        s[c+1] = s1 ^ t ^ xtime(static_cast<std::uint8_t>(s1 ^ s2));
        s[c+2] = s2 ^ t ^ xtime(static_cast<std::uint8_t>(s2 ^ s3));
        s[c+3] = s3 ^ t ^ xtime(static_cast<std::uint8_t>(s3 ^ s0));
    }
}

static void enc_block(std::uint8_t* b, const std::uint8_t* rk) {
    add_round_key(b, rk);
    for (int r = 1; r < 14; ++r) {
        sub_bytes(b);
        shift_rows(b);
        mix_columns(b);
        add_round_key(b, rk + r * 16);
    }
    sub_bytes(b);
    shift_rows(b);
    add_round_key(b, rk + 14 * 16);
}

static void dec_block(std::uint8_t* b, const std::uint8_t* rk) {
    add_round_key(b, rk + 14 * 16);
    for (int r = 13; r >= 1; --r) {
        inv_shift_rows(b);
        inv_sub_bytes(b);
        add_round_key(b, rk + r * 16);
        inv_mix_columns(b);
    }
    inv_shift_rows(b);
    inv_sub_bytes(b);
    add_round_key(b, rk);
}

static inline void ctr_inc(std::uint8_t* c) {
    for (int i = 15; i >= 0; --i) {
        if (++c[i] != 0) break;
    }
}

static void ecb_enc(std::uint8_t* out, const std::uint8_t* in, size_t len,
                    const std::uint8_t* rk) {
    for (size_t i = 0; i < len; i += 16) {
        std::memcpy(out + i, in + i, 16);
        enc_block(out + i, rk);
    }
}

static void ecb_dec(std::uint8_t* out, const std::uint8_t* in, size_t len,
                    const std::uint8_t* rk) {
    for (size_t i = 0; i < len; i += 16) {
        std::memcpy(out + i, in + i, 16);
        dec_block(out + i, rk);
    }
}

static void cbc_enc(std::uint8_t* out, const std::uint8_t* in, size_t len,
                    const std::uint8_t* iv, const std::uint8_t* rk) {
    std::uint8_t prev[16];
    std::memcpy(prev, iv, 16);
    for (size_t i = 0; i < len; i += 16) {
        std::uint8_t blk[16];
        for (int j = 0; j < 16; ++j) blk[j] = in[i + j] ^ prev[j];
        enc_block(blk, rk);
        std::memcpy(out + i, blk, 16);
        std::memcpy(prev, blk, 16);
    }
}

static void cbc_dec(std::uint8_t* out, const std::uint8_t* in, size_t len,
                    const std::uint8_t* iv, const std::uint8_t* rk) {
    std::uint8_t prev[16];
    std::memcpy(prev, iv, 16);
    for (size_t i = 0; i < len; i += 16) {
        std::uint8_t dec[16];
        std::memcpy(dec, in + i, 16);
        dec_block(dec, rk);
        for (int j = 0; j < 16; ++j) out[i + j] = dec[j] ^ prev[j];
        std::memcpy(prev, in + i, 16);
    }
}

static void ctr_crypt(std::uint8_t* out, const std::uint8_t* in, size_t len,
                      std::uint8_t* nonce, const std::uint8_t* rk) {
    std::uint8_t ks[16];
    for (size_t i = 0; i < len; i += 16) {
        std::memcpy(ks, nonce, 16);
        enc_block(ks, rk);
        for (int j = 0; j < 16; ++j) out[i + j] = in[i + j] ^ ks[j];
        ctr_inc(nonce);
    }
}

static void cfb_enc(std::uint8_t* out, const std::uint8_t* in, size_t len,
                    std::uint8_t* iv, const std::uint8_t* rk) {
    for (size_t i = 0; i < len; i += 16) {
        enc_block(iv, rk);
        for (int j = 0; j < 16; ++j) {
            iv[j] ^= in[i + j];
            out[i + j] = iv[j];
        }
    }
}

static void cfb_dec(std::uint8_t* out, const std::uint8_t* in, size_t len,
                    std::uint8_t* iv, const std::uint8_t* rk) {
    for (size_t i = 0; i < len; i += 16) {
        enc_block(iv, rk);
        for (int j = 0; j < 16; ++j) {
            out[i + j] = in[i + j] ^ iv[j];
            iv[j] = in[i + j];
        }
    }
}

static void ofb_crypt(std::uint8_t* out, const std::uint8_t* in, size_t len,
                      std::uint8_t* iv, const std::uint8_t* rk) {
    for (size_t i = 0; i < len; i += 16) {
        enc_block(iv, rk);
        for (int j = 0; j < 16; ++j) out[i + j] = in[i + j] ^ iv[j];
    }
}

static std::string upper(std::string s) {
    std::transform(s.begin(), s.end(), s.begin(),
        [](unsigned char c) { return static_cast<char>(std::toupper(c)); });
    return s;
}

}

AES::AES() {
    std::memset(rk_, 0, sizeof(rk_));
}

AES::~AES() {
    ::SecureZeroMemory(rk_, sizeof(rk_));
}

std::pair<std::string, std::string> AES::encrypt(const std::string& data,
    const std::string& key,
    const std::string& iv,
    const std::string& mode) {

    if (key.size() != KEY_SIZE) return {};

    std::vector<std::uint8_t> ivBytes(BLOCK_SIZE, 0);
    if (iv.empty()) {
        if (::BCryptGenRandom(nullptr, ivBytes.data(),
                              static_cast<ULONG>(BLOCK_SIZE),
                              BCRYPT_USE_SYSTEM_PREFERRED_RNG) != 0) {
            return {};
        }
    } else {
        std::string decodedIv = base64::from_base64(iv);
        if (decodedIv.size() < BLOCK_SIZE) return {};
        std::memcpy(ivBytes.data(), decodedIv.data(), BLOCK_SIZE);
    }

    std::vector<std::uint8_t> padded(data.begin(), data.end());
    size_t pad = BLOCK_SIZE - (data.size() % BLOCK_SIZE);
    padded.insert(padded.end(), pad, static_cast<std::uint8_t>(pad));

    std::vector<std::uint8_t> out(padded.size());

    key_expansion(reinterpret_cast<const std::uint8_t*>(key.data()), rk_);

    std::uint8_t iv16[16];
    std::memcpy(iv16, ivBytes.data(), 16);

    std::string m = upper(mode);
    if (m == "ECB") {
        ecb_enc(out.data(), padded.data(), padded.size(), rk_);
    } else if (m == "CBC") {
        cbc_enc(out.data(), padded.data(), padded.size(), iv16, rk_);
    } else if (m == "CTR") {
        ctr_crypt(out.data(), padded.data(), padded.size(), iv16, rk_);
    } else if (m == "CFB") {
        cfb_enc(out.data(), padded.data(), padded.size(), iv16, rk_);
    } else if (m == "OFB") {
        ofb_crypt(out.data(), padded.data(), padded.size(), iv16, rk_);
    } else {
        return {};
    }

    std::string cipher(out.begin(), out.end());
    std::string ivOut(ivBytes.begin(), ivBytes.end());
    return { cipher, ivOut };
}

std::string AES::decrypt(const std::string& data,
    const std::string& key,
    const std::string& iv,
    const std::string& mode) {

    if (key.size() != KEY_SIZE) return "";

    std::string decodedData = base64::from_base64(data);
    std::string decodedIv   = base64::from_base64(iv);
    if (decodedIv.size() < BLOCK_SIZE) return "";
    if (decodedData.empty() || (decodedData.size() % AES_BLOCK) != 0) return "";

    std::vector<std::uint8_t> in(decodedData.begin(), decodedData.end());
    std::vector<std::uint8_t> out(in.size());

    key_expansion(reinterpret_cast<const std::uint8_t*>(key.data()), rk_);

    std::uint8_t iv16[16];
    std::memcpy(iv16, decodedIv.data(), 16);

    std::string m = upper(mode);
    if (m == "ECB") {
        ecb_dec(out.data(), in.data(), in.size(), rk_);
    } else if (m == "CBC") {
        cbc_dec(out.data(), in.data(), in.size(), iv16, rk_);
    } else if (m == "CTR") {
        ctr_crypt(out.data(), in.data(), in.size(), iv16, rk_);
    } else if (m == "CFB") {
        cfb_dec(out.data(), in.data(), in.size(), iv16, rk_);
    } else if (m == "OFB") {
        ofb_crypt(out.data(), in.data(), in.size(), iv16, rk_);
    } else {
        return "";
    }

    if (!out.empty()) {
        std::uint8_t p = out.back();
        if (p > 0 && p <= BLOCK_SIZE && static_cast<size_t>(p) <= out.size()) {
            out.resize(out.size() - p);
        }
    }

    return std::string(out.begin(), out.end());
}
