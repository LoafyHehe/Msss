#include "Crypt.hpp"
#include "Register.hpp"

#include "../../core/Utils.hpp"

#include "../../core/crypto/base64.h"
#include "../../core/crypto/md5.h"
#include "../../core/crypto/sha1.h"
#include "../../core/crypto/sha224.h"
#include "../../core/crypto/sha256.h"
#include "../../core/crypto/sha384.h"
#include "../../core/crypto/sha512.h"
#include "../../core/crypto/sha3_224.h"
#include "../../core/crypto/sha3_256.h"
#include "../../core/crypto/sha3_384.h"
#include "../../core/crypto/sha3_512.h"
#include "../../core/crypto/AES.h"

#include "../../Roblox/Luau/VM/include/lua.h"
#include "../../Roblox/Luau/VM/include/lualib.h"

#include <lz4/lz4.h>

#include <Windows.h>
#include <bcrypt.h>

#include <algorithm>
#include <cstddef>
#include <cstdint>
#include <map>
#include <stdexcept>
#include <string>
#include <utility>

#pragma comment(lib, "bcrypt.lib")

namespace vel::modules::crypt {

    namespace {

        constexpr std::size_t kMaxDecompressedBytes = 64ull * 1024 * 1024;

        enum CryptHashMode {
            H_SHA1, H_SHA224, H_SHA256, H_SHA384, H_SHA512,
            H_SHA3_224, H_SHA3_256, H_SHA3_384, H_SHA3_512,
            H_MD5
        };

        enum CryptMode {
            AES_CBC, AES_CFB, AES_CTR, AES_OFB, AES_GCM, AES_EAX,
            BF_CBC,  BF_CFB,  BF_OFB
        };

        const std::map<std::string, CryptHashMode>& hashLookup() {
            static const std::map<std::string, CryptHashMode> m = {
                { "sha1",     H_SHA1     },
                { "sha224",   H_SHA224   },
                { "sha256",   H_SHA256   },
                { "sha384",   H_SHA384   },
                { "sha512",   H_SHA512   },
                { "sha3-224", H_SHA3_224 },
                { "sha3-256", H_SHA3_256 },
                { "sha3-384", H_SHA3_384 },
                { "sha3-512", H_SHA3_512 },
                { "md5",      H_MD5      },
            };
            return m;
        }

        const std::map<std::string, CryptMode>& cipherLookup() {
            static const std::map<std::string, CryptMode> m = {
                { "cbc", AES_CBC },
                { "cfb", AES_CFB },
                { "ctr", AES_CTR },
                { "ofb", AES_OFB },
                { "gcm", AES_GCM },
                { "eax", AES_EAX },

                { "blowfish-cbc", BF_CBC }, { "bf-cbc", BF_CBC },
                { "blowfish-cfb", BF_CFB }, { "bf_cfb", BF_CFB },
                { "blowfish-ofb", BF_OFB }, { "bf_ofb", BF_OFB },
            };
            return m;
        }

        std::string lower(std::string s) {
            std::transform(s.begin(), s.end(), s.begin(),
                [](unsigned char c) { return static_cast<char>(std::tolower(c)); });
            return s;
        }

        std::string cryptographicRandomBytes(std::size_t n) {
            std::string out(n, '\0');
            if (n == 0) return out;

            if (::BCryptGenRandom(nullptr,
                                  reinterpret_cast<unsigned char*>(out.data()),
                                  static_cast<ULONG>(n),
                                  BCRYPT_USE_SYSTEM_PREFERRED_RNG) != 0) {
                return vel::utils::randomString(n);
            }
            return out;
        }

        std::string hexToBytes(const std::string& hex) {
            std::string out;
            out.reserve(hex.size() / 2);

            auto nibble = [](char c) -> int {
                if (c >= '0' && c <= '9') return c - '0';
                if (c >= 'a' && c <= 'f') return c - 'a' + 10;
                if (c >= 'A' && c <= 'F') return c - 'A' + 10;
                return 0;
            };

            for (std::size_t i = 0; i + 1 < hex.size(); i += 2)
                out.push_back(static_cast<char>((nibble(hex[i]) << 4) | nibble(hex[i + 1])));
            return out;
        }

        template <class HashFn>
        std::string hmacGeneric(const std::string& key, const std::string& message,
                                std::size_t blockSize, HashFn hashHex) {
            std::string k = key;
            if (k.size() > blockSize) k = hexToBytes(hashHex(k));
            if (k.size() < blockSize) k.resize(blockSize, '\0');

            std::string oKey(blockSize, '\0'), iKey(blockSize, '\0');
            for (std::size_t i = 0; i < blockSize; ++i) {
                oKey[i] = static_cast<char>(static_cast<unsigned char>(k[i]) ^ 0x5c);
                iKey[i] = static_cast<char>(static_cast<unsigned char>(k[i]) ^ 0x36);
            }

            std::string inner = hexToBytes(hashHex(iKey + message));
            return hexToBytes(hashHex(oKey + inner));
        }

    }

    int rbx_base64encode(lua_State* L) {
        lua_rawcheckstack(L, 1);
        luaL_checktype(L, 1, LUA_TSTRING);

        std::size_t stringSize = 0;
        const char* str = luaL_checklstring(L, 1, &stringSize);

        std::string encoded = base64::to_base64(std::string(str, stringSize));
        lua_pushlstring(L, encoded.data(), encoded.size());
        return 1;
    }

    int rbx_base64decode(lua_State* L) {
        lua_rawcheckstack(L, 1);
        luaL_checktype(L, 1, LUA_TSTRING);

        std::size_t stringSize = 0;
        const char* str = luaL_checklstring(L, 1, &stringSize);

        std::string decoded = base64::from_base64(std::string(str, stringSize));
        lua_pushlstring(L, decoded.data(), decoded.size());
        return 1;
    }

    int rbx_generatekey(lua_State* L) {
        lua_rawcheckstack(L, 1);

        std::string s = vel::utils::randomString(32);
        std::string encoded = base64::to_base64(s);
        lua_pushlstring(L, encoded.data(), encoded.size());
        return 1;
    }

    int rbx_generatebytes(lua_State* L) {
        lua_rawcheckstack(L, 1);
        luaL_checktype(L, 1, LUA_TNUMBER);

        std::size_t length = static_cast<std::size_t>(luaL_checkinteger(L, 1));

        std::string s = vel::utils::randomString(length);
        std::string encoded = base64::to_base64(s);
        lua_pushlstring(L, encoded.data(), encoded.size());
        return 1;
    }

    int rbx_random(lua_State* L) {
        lua_rawcheckstack(L, 1);
        luaL_checktype(L, 1, LUA_TNUMBER);

        int len = static_cast<int>(lua_tointeger(L, 1));
        if (len < 0)
            luaL_argerrorL(L, 1, "length must be non-negative");

        std::string bytes = cryptographicRandomBytes(static_cast<std::size_t>(len));
        lua_pushlstring(L, bytes.data(), bytes.size());
        return 1;
    }

    int rbx_hash(lua_State* L) {
        lua_rawcheckstack(L, 1);
        luaL_checktype(L, 1, LUA_TSTRING);

        std::string message = lua_tostring(L, 1);
        std::string hashAlg = luaL_optstring(L, 2, "");

        if (message.empty())
            luaL_argerrorL(L, 1, "String cannot be empty");
        if (hashAlg.empty())
            luaL_argerrorL(L, 2, "String cannot be empty");

        hashAlg = lower(hashAlg);

        const auto& map = hashLookup();
        auto it = map.find(hashAlg);
        if (it == map.end())
            luaL_argerrorL(L, 2, "Invalid algoritm");

        std::string hashed;
        switch (it->second) {
            case H_SHA1:     hashed = SHA1::hash(message); break;
            case H_SHA224:   hashed = SHA224::hash(message); break;
            case H_SHA256:   hashed = SHA256::hash(message); break;
            case H_SHA384:   hashed = sha384(message); break;
            case H_SHA512:   hashed = sha512(message); break;
            case H_SHA3_224: hashed = sha3_224::sha3_224_hash(message); break;
            case H_SHA3_256: hashed = sha3_256::sha3_256_hash(message); break;
            case H_SHA3_384: hashed = sha3_384::sha3_384_hash(message); break;
            case H_SHA3_512: hashed = sha3_512::sha3_512_hash(message); break;
            case H_MD5:      hashed = md5(message); break;
            default:         luaL_error(L, "Invalid algorithm");
        }

        lua_pushlstring(L, hashed.data(), hashed.size());
        return 1;
    }

    int rbx_hmac(lua_State* L) {
        lua_rawcheckstack(L, 1);
        luaL_checktype(L, 1, LUA_TSTRING);
        luaL_checktype(L, 2, LUA_TSTRING);
        luaL_checktype(L, 3, LUA_TSTRING);

        std::size_t keyLen = 0, msgLen = 0;
        const char* keyPtr = lua_tolstring(L, 1, &keyLen);
        const char* msgPtr = lua_tolstring(L, 2, &msgLen);

        std::string key(keyPtr, keyLen);
        std::string message(msgPtr, msgLen);

        std::string algo = lower(lua_tostring(L, 3));

        std::string mac;
        if (algo == "sha1") {
            mac = hmacGeneric(key, message, 64, [](const std::string& m) { return SHA1::hash(m); });
        } else if (algo == "sha224") {
            mac = hmacGeneric(key, message, 64, [](const std::string& m) { return SHA224::hash(m); });
        } else if (algo == "sha256") {
            mac = hmacGeneric(key, message, 64, [](const std::string& m) { return SHA256::hash(m); });
        } else if (algo == "sha384") {
            mac = hmacGeneric(key, message, 128, [](const std::string& m) { return sha384(m); });
        } else if (algo == "sha512") {
            mac = hmacGeneric(key, message, 128, [](const std::string& m) { return sha512(m); });
        } else if (algo == "md5") {
            mac = hmacGeneric(key, message, 64, [](const std::string& m) { return md5(m); });
        } else {
            luaL_argerrorL(L, 3, "Unsupported HMAC algorithm");
        }

        std::string encoded = base64::to_base64(mac);
        lua_pushlstring(L, encoded.data(), encoded.size());
        return 1;
    }

    int rbx_encrypt(lua_State* L) {
        lua_rawcheckstack(L, 4);

        std::string message = luaL_optstring(L, 1, "");
        std::string key     = luaL_optstring(L, 2, "");
        std::string iv      = luaL_optstring(L, 3, "");
        std::string alg     = luaL_optstring(L, 4, "");

        if (message.empty()) luaL_argerrorL(L, 1, "String cannot be empty");
        if (key.empty())     luaL_argerrorL(L, 2, "String cannot be empty");
        if (alg.empty())     luaL_argerrorL(L, 4, "String cannot be empty");

        alg = lower(alg);

        const auto& map = cipherLookup();
        auto it = map.find(alg);
        if (it == map.end())
            luaL_error(L, "Invalid algorithm");

        std::string decodedKey = base64::from_base64(key);
        if (decodedKey.size() != 32)
            luaL_argerrorL(L, 2, "Key must be 32 bytes after decoding");

        AES aes;
        std::pair<std::string, std::string> result;
        try {
            switch (it->second) {
                case AES_CBC: result = aes.encrypt(message, decodedKey, iv, "CBC"); break;
                case AES_CFB: result = aes.encrypt(message, decodedKey, iv, "CFB"); break;
                case AES_CTR: result = aes.encrypt(message, decodedKey, iv, "CTR"); break;
                case AES_OFB: result = aes.encrypt(message, decodedKey, iv, "OFB"); break;
                case AES_EAX: luaL_error(L, "EAX mode not supported");
                case BF_CBC:
                case BF_CFB:
                case BF_OFB:  luaL_error(L, "Blowfish modes not supported");
                default:      luaL_argerrorL(L, 4, "Invalid algorithm");
            }

            lua_pushstring(L, base64::to_base64(result.first).c_str());
            lua_pushstring(L, base64::to_base64(result.second).c_str());
            return 2;
        }
        catch (const std::exception& e) {
            luaL_error(L, "%s", e.what());
            return 0;
        }
    }

    int rbx_decrypt(lua_State* L) {
        lua_rawcheckstack(L, 4);
        luaL_checktype(L, 1, LUA_TSTRING);
        luaL_checktype(L, 2, LUA_TSTRING);
        luaL_checktype(L, 3, LUA_TSTRING);
        luaL_checktype(L, 4, LUA_TSTRING);

        std::string encrypted = luaL_optstring(L, 1, "");
        std::string key       = luaL_optstring(L, 2, "");
        std::string iv        = luaL_optstring(L, 3, "");
        std::string alg       = luaL_optstring(L, 4, "");

        if (encrypted.empty()) luaL_argerrorL(L, 1, "String cannot be empty");
        if (key.empty())       luaL_argerrorL(L, 2, "String cannot be empty");
        if (iv.empty())        luaL_argerrorL(L, 3, "String cannot be empty");
        if (alg.empty())       luaL_argerrorL(L, 4, "String cannot be empty");

        alg = lower(alg);

        const auto& map = cipherLookup();
        auto it = map.find(alg);
        if (it == map.end())
            luaL_error(L, "Invalid algorithm");

        std::string decodedKey = base64::from_base64(key);
        if (decodedKey.size() != 32)
            luaL_argerrorL(L, 2, "Key must be 32 bytes after decoding");

        AES aes;
        std::string plaintext;
        try {
            switch (it->second) {
                case AES_CBC: plaintext = aes.decrypt(encrypted, decodedKey, iv, "CBC"); break;
                case AES_CFB: plaintext = aes.decrypt(encrypted, decodedKey, iv, "CFB"); break;
                case AES_CTR: plaintext = aes.decrypt(encrypted, decodedKey, iv, "CTR"); break;
                case AES_OFB: plaintext = aes.decrypt(encrypted, decodedKey, iv, "OFB"); break;
                case AES_EAX: luaL_error(L, "EAX mode not supported");
                case BF_CBC:
                case BF_CFB:
                case BF_OFB:  luaL_error(L, "Blowfish modes not supported");
                default:      luaL_argerrorL(L, 4, "Invalid algorithm");
            }

            lua_pushlstring(L, plaintext.data(), plaintext.size());
            return 1;
        }
        catch (const std::exception& e) {
            luaL_error(L, "%s", e.what());
            return 0;
        }
    }

    int rbx_lz4compress(lua_State* L) {
        lua_rawcheckstack(L, 1);
        luaL_checktype(L, 1, LUA_TSTRING);

        std::size_t inputLen = 0;
        const char* inputPtr = luaL_checklstring(L, 1, &inputLen);

        std::string output;
        output.resize(LZ4_compressBound(static_cast<int>(inputLen)));

        int compressedSize = LZ4_compress_default(
            inputPtr, output.data(),
            static_cast<int>(inputLen),
            static_cast<int>(output.size()));

        if (compressedSize <= 0) {
            lua_pushnil(L);
            return 1;
        }

        output.resize(compressedSize);
        lua_pushlstring(L, output.data(), output.size());
        return 1;
    }

    int rbx_lz4decompress(lua_State* L) {
        lua_rawcheckstack(L, 1);
        luaL_checktype(L, 1, LUA_TSTRING);

        std::size_t inputLen = 0;
        const char* inputPtr = luaL_checklstring(L, 1, &inputLen);

        std::size_t outBound = static_cast<std::size_t>(inputLen) * 255;
        if (outBound > kMaxDecompressedBytes) outBound = kMaxDecompressedBytes;

        std::string output;
        output.resize(outBound);

        int decompressedSize = LZ4_decompress_safe(
            inputPtr, output.data(),
            static_cast<int>(inputLen),
            static_cast<int>(output.size()));

        if (decompressedSize <= 0) {
            lua_pushnil(L);
            return 1;
        }

        output.resize(decompressedSize);
        lua_pushlstring(L, output.data(), output.size());
        return 1;
    }

    namespace {

        void pushBase64Table(lua_State* L) {
            lua_newtable(L);
            RegisterFunctionInTable(L, rbx_base64encode, "encode");
            RegisterFunctionInTable(L, rbx_base64decode, "decode");
            RegisterFunctionInTable(L, rbx_base64encode, "base64_encode");
            RegisterFunctionInTable(L, rbx_base64decode, "base64_decode");
            RegisterFunctionInTable(L, rbx_base64encode, "base64encode");
            RegisterFunctionInTable(L, rbx_base64decode, "base64decode");
        }

    }

    void registerCrypt(lua_State* L) {
        lua_rawcheckstack(L, 4);

        RegisterFunction(L, rbx_base64encode, "base64_encode");
        RegisterFunction(L, rbx_base64decode, "base64_decode");
        RegisterFunction(L, rbx_base64encode, "base64encode");
        RegisterFunction(L, rbx_base64decode, "base64decode");

        RegisterFunction(L, rbx_lz4compress,   "lz4compress");
        RegisterFunction(L, rbx_lz4decompress, "lz4decompress");

        pushBase64Table(L);
        lua_setglobal(L, "base64");

        lua_newtable(L);

        RegisterFunctionInTable(L, rbx_base64encode,  "base64encode");
        RegisterFunctionInTable(L, rbx_base64decode,  "base64decode");
        RegisterFunctionInTable(L, rbx_base64encode,  "base64_encode");
        RegisterFunctionInTable(L, rbx_base64decode,  "base64_decode");

        RegisterFunctionInTable(L, rbx_generatekey,   "generatekey");
        RegisterFunctionInTable(L, rbx_generatebytes, "generatebytes");
        RegisterFunctionInTable(L, rbx_random,        "random");

        RegisterFunctionInTable(L, rbx_hash,          "hash");
        RegisterFunctionInTable(L, rbx_hmac,          "hmac");

        RegisterFunctionInTable(L, rbx_encrypt,       "encrypt");
        RegisterFunctionInTable(L, rbx_decrypt,       "decrypt");

        RegisterFunctionInTable(L, rbx_lz4compress,   "lz4compress");
        RegisterFunctionInTable(L, rbx_lz4decompress, "lz4decompress");

        pushBase64Table(L);
        lua_setfield(L, -2, "base64");

        lua_setglobal(L, "crypt");
    }

}
