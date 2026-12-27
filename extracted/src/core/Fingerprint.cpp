#include "Fingerprint.hpp"

#include <Windows.h>
#include <winioctl.h>
#include <intrin.h>

#include <cstring>
#include <vector>

#pragma comment(lib, "advapi32.lib")

namespace vel::utils {

    namespace {

        struct Fingerprint {
            union {
                unsigned char bytes[16];
                unsigned long words[4];
            };

            void seed() {
                std::memset(bytes, 0, sizeof(bytes));
                for (int i = 0; i < 15; ++i)
                    bytes[i] = static_cast<unsigned char>(~i & 255);
            }

            void interleave(unsigned long data) {
                words[0] ^= data + 0x2EF35C3D;
                words[1] ^= data + 0x6E50D365;
                words[2] ^= data + 0x73B3E4F9;
                words[3] ^= data + 0x1A044581;

                const unsigned long original = words[0];
                words[0] ^= words[3];
                words[3] ^= original * 0x3D05F7D1 + words[0];

                bytes[0]  = static_cast<unsigned char>(bytes[15] + bytes[14]);
                bytes[14] = static_cast<unsigned char>(bytes[0] + bytes[15]);
            }

            void interleaveBlocks(const char* data, std::size_t size) {
                for (std::size_t i = 0; i < size; i += sizeof(unsigned long)) {
                    unsigned long block = 0;
                    std::memcpy(&block, data + i, sizeof(block));
                    interleave(block);
                }
            }

            std::string toString() const {
                static const char digits[] = "0123456789ABCDEF";

                std::string out;
                out.reserve(30);
                for (int i = 0; i < 15; ++i) {
                    out += digits[(bytes[i] >> 4) & 0x0F];
                    out += digits[bytes[i] & 0x0F];
                }
                return out;
            }
        };

        std::string pad4(std::string s) {
            const std::size_t want = s.size() + (4 - s.size() % 4) % 4;
            if (s.size() < want)
                s.append(want - s.size(), ' ');
            return s;
        }

        bool regString(const char* subKey, const char* value, std::string& out) {
            DWORD size = 0;
            if (::RegGetValueA(HKEY_LOCAL_MACHINE, subKey, value,
                RRF_RT_REG_SZ, nullptr, nullptr, &size) != ERROR_SUCCESS)
                return false;

            std::string buffer(size, '\0');
            if (::RegGetValueA(HKEY_LOCAL_MACHINE, subKey, value,
                RRF_RT_REG_SZ, nullptr, buffer.data(), &size) != ERROR_SUCCESS)
                return false;

            buffer.resize(size ? size - 1 : 0);
            out = std::move(buffer);
            return true;
        }

        std::string physicalDriveId(DWORD id) {
            const std::string path = "\\\\.\\PhysicalDrive" + std::to_string(id);

            const HANDLE device = ::CreateFileA(path.c_str(), 0,
                FILE_SHARE_READ | FILE_SHARE_WRITE, nullptr, OPEN_EXISTING, 0, nullptr);
            if (device == INVALID_HANDLE_VALUE)
                return "Unknown";

            STORAGE_PROPERTY_QUERY query{};
            query.PropertyId = StorageDeviceProperty;
            query.QueryType  = PropertyStandardQuery;

            STORAGE_DESCRIPTOR_HEADER header{};
            DWORD returned = 0;
            std::string out = "Unknown";

            if (::DeviceIoControl(device, IOCTL_STORAGE_QUERY_PROPERTY,
                    &query, sizeof(query), &header, sizeof(header), &returned, nullptr)
                && header.Size >= sizeof(STORAGE_DEVICE_DESCRIPTOR)) {

                std::vector<BYTE> buffer(header.Size, 0);
                if (::DeviceIoControl(device, IOCTL_STORAGE_QUERY_PROPERTY,
                    &query, sizeof(query), buffer.data(), header.Size, &returned, nullptr)) {

                    const auto* descriptor =
                        reinterpret_cast<const STORAGE_DEVICE_DESCRIPTOR*>(buffer.data());

                    const DWORD serialOffset = descriptor->SerialNumberOffset;
                    if (serialOffset != 0 && serialOffset < header.Size) {
                        const char* serial = reinterpret_cast<const char*>(buffer.data() + serialOffset);
                        const std::size_t maxLen = header.Size - serialOffset;
                        out.assign(serial, ::strnlen(serial, maxLen));
                    }
                }
            }

            ::CloseHandle(device);
            return out;
        }

        std::string build() {
            Fingerprint fingerprint;
            fingerprint.seed();

            int cpuid[4] = { 0, 0, 0, 0 };
            __cpuid(cpuid, static_cast<int>(0x80000001));
            fingerprint.interleave(static_cast<unsigned long>(
                cpuid[0] + cpuid[1] + (cpuid[2] | 0x8000) + cpuid[3]));

            DWORD volumeSerial = 0;
            ::GetVolumeInformationA("C://", nullptr, 0, &volumeSerial, nullptr, nullptr, nullptr, 0);
            fingerprint.interleave(volumeSerial);

            char computerName[MAX_COMPUTERNAME_LENGTH + 1];
            DWORD computerNameLength = sizeof(computerName);
            ::SecureZeroMemory(computerName, sizeof(computerName));
            ::GetComputerNameA(computerName, &computerNameLength);
            if (computerNameLength > sizeof(computerName))
                computerNameLength = sizeof(computerName);
            fingerprint.interleaveBlocks(computerName, computerNameLength);

            std::string value;

            if (regString("SYSTEM\\CurrentControlSet\\Control\\SystemInformation",
                "ComputerHardwareId", value)) {
                const std::string padded = pad4(value);
                fingerprint.interleaveBlocks(padded.data(), padded.size());
            }

            static const char* const kBios = "HARDWARE\\DESCRIPTION\\System\\BIOS";
            for (const char* name : { "BIOSVendor", "BIOSReleaseDate", "SystemManufacturer", "SystemProductName" }) {
                if (regString(kBios, name, value)) {
                    const std::string padded = pad4(value);
                    fingerprint.interleaveBlocks(padded.data(), padded.size());
                }
            }

            if (regString("HARDWARE\\DESCRIPTION\\System\\CentralProcessor\\0",
                "ProcessorNameString", value)) {
                const std::string padded = pad4(value);
                fingerprint.interleaveBlocks(padded.data(), padded.size());
            }

            const std::string driveId = pad4(physicalDriveId(0));
            fingerprint.interleaveBlocks(driveId.data(), driveId.size());

            return fingerprint.toString();
        }

    }

    const std::string& hwid() {
        static const std::string cached = build();
        return cached;
    }

}
