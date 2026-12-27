#ifndef AES_MBED_H
#define AES_MBED_H

#include <string>
#include <utility>
#include <cstddef>
#include <cstdint>

class AES {
public:
    AES();
    ~AES();

    std::pair<std::string, std::string> encrypt(const std::string& data,
        const std::string& key,
        const std::string& iv = "",
        const std::string& mode = "CBC");

    std::string decrypt(const std::string& data,
        const std::string& key,
        const std::string& iv,
        const std::string& mode = "CBC");

private:

    static const size_t KEY_SIZE   = 32;
    static const size_t BLOCK_SIZE = 16;
    static const size_t AES_BLOCK  = 16;
    static const int    NR         = 14;
    static const size_t RK_BYTES   = 16 * (NR + 1);

    std::uint8_t rk_[RK_BYTES];
};

#endif
