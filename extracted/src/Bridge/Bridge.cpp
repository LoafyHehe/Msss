#include "Bridge.hpp"

#include "../core/Log.hpp"
#include "../Execution/Execution.hpp"

#include <Threading/pool.hpp>

#include <Windows.h>
#include <intrin.h>

#include <atomic>
#include <cstdint>
#include <cstring>
#include <mutex>
#include <string>
#include <string_view>
#include <vector>

extern threading::ThreadPool threadPool;

namespace vel::bridge {

    namespace {

        constexpr const char* kPipePrefix       = "\\\\.\\pipe\\uoQcySKXSUxxJNpVQyatpHQwYoGfhcbh_";
        constexpr DWORD       kMaxMessageBytes  = 8u * 1024u * 1024u;
        constexpr DWORD       kInitReadBuffer   = 64u * 1024u;
        constexpr DWORD       kOutBuffer        = 4096u;

        std::atomic<bool> g_running     { false };
        std::atomic<bool> g_workerLive  { false };
        HANDLE            g_pipe        = INVALID_HANDLE_VALUE;
        HANDLE            g_shutdownEv  = nullptr;

        std::mutex        g_workspaceMu;
        std::string       g_workspaceFolder;

        __forceinline DWORD ownProcessId() noexcept {
            return static_cast<DWORD>(__readgsqword(0x40));
        }

        std::string pipeName() {
            return std::string(kPipePrefix) + std::to_string(ownProcessId());
        }

        // ── base64 decode (RFC 4648, ignores whitespace, stops at '=') ────
        //
        // Match V2's wire format. The client base64-encodes payloads
        // before dropping them on the pipe; we decode here. No allocations
        // beyond the output string, no external dependency, no exceptions.

        int b64Index(unsigned char c) noexcept {
            if (c >= 'A' && c <= 'Z') return static_cast<int>(c - 'A');
            if (c >= 'a' && c <= 'z') return static_cast<int>(c - 'a' + 26);
            if (c >= '0' && c <= '9') return static_cast<int>(c - '0' + 52);
            if (c == '+') return 62;
            if (c == '/') return 63;
            return -1;
        }

        std::string base64Decode(std::string_view input) noexcept {
            std::string out;
            if (input.empty()) return out;
            out.reserve((input.size() * 3) / 4);

            int val = 0;
            int bits = -8;
            for (unsigned char c : input) {
                if (c == '=') break;
                if (c == '\r' || c == '\n' || c == ' ' || c == '\t') continue;
                const int d = b64Index(c);
                if (d < 0) { out.clear(); return out; }
                val = (val << 6) | d;
                bits += 6;
                if (bits >= 0) {
                    out.push_back(static_cast<char>((val >> bits) & 0xFF));
                    bits -= 8;
                }
            }
            return out;
        }

        void setWorkspaceFolder(std::string_view path) {
            std::lock_guard<std::mutex> lk(g_workspaceMu);
            g_workspaceFolder.assign(path);
            VEL_LOG("[bridge] workspace folder set: '%.*s'",
                static_cast<int>(path.size()), path.data());
        }

        bool hasWorkspaceFolder() {
            std::lock_guard<std::mutex> lk(g_workspaceMu);
            return g_workspaceFolder.size() >= 2;
        }

        // Message dispatch matches V2's ProcessMessageInternal:
        //   base64-decode, then:
        //     "setworkspacefolder: <x>" → setWorkspaceFolder(<x>), only if not
        //                                  already set. The sender (VelAPI.cs)
        //                                  puts a space after the colon.
        //     anything else             → execute as Luau (via the game-
        //                                  thread queue in execution.cpp)
        void processMessageInternal(std::string_view raw) noexcept {
            if (raw.empty()) return;

            const std::string decoded = base64Decode(raw);
            if (decoded.empty()) {
                VEL_LOG("[bridge] base64 decode failed or empty");
                return;
            }

            static constexpr std::string_view kSetWs = "setworkspacefolder:";
            if (decoded.size() > kSetWs.size()
                && std::string_view(decoded).compare(0, kSetWs.size(), kSetWs) == 0) {
                if (!hasWorkspaceFolder()) {
                    std::string_view path =
                        std::string_view(decoded).substr(kSetWs.size());
                    while (!path.empty() && path.front() == ' ') {
                        path.remove_prefix(1);
                    }
                    if (!path.empty()) setWorkspaceFolder(path);
                }
                return;
            }

            vel::execution::execute(decoded);
        }

        void processMessage(std::string_view raw) noexcept {
            __try { processMessageInternal(raw); }
            __except (EXCEPTION_EXECUTE_HANDLER) {
                VEL_LOG("[bridge] processMessage SEH-caught");
            }
        }

        // ── overlapped pipe helpers ──────────────────────────────────────

        bool waitForClient(HANDLE pipe, HANDLE cancel) {
            OVERLAPPED ov{};
            ov.hEvent = CreateEventW(nullptr, TRUE, FALSE, nullptr);
            if (!ov.hEvent) return false;

            const BOOL connected = ConnectNamedPipe(pipe, &ov);
            const DWORD err = GetLastError();

            if (connected || err == ERROR_PIPE_CONNECTED) {
                CloseHandle(ov.hEvent);
                return true;
            }
            if (err != ERROR_IO_PENDING) {
                CloseHandle(ov.hEvent);
                return false;
            }

            const HANDLE waits[2] = { ov.hEvent, cancel };
            const DWORD  which    = WaitForMultipleObjects(2, waits, FALSE, INFINITE);

            if (which != WAIT_OBJECT_0) {
                CancelIoEx(pipe, &ov);
                DWORD ignore = 0;
                GetOverlappedResult(pipe, &ov, &ignore, TRUE);
                CloseHandle(ov.hEvent);
                return false;
            }

            DWORD ignore = 0;
            const BOOL ok = GetOverlappedResult(pipe, &ov, &ignore, TRUE);
            CloseHandle(ov.hEvent);
            return ok || GetLastError() == ERROR_PIPE_CONNECTED;
        }

        bool readWithCancel(HANDLE pipe, HANDLE cancel,
                            void* buf, DWORD toRead, DWORD& outRead) {
            outRead = 0;
            OVERLAPPED ov{};
            ov.hEvent = CreateEventW(nullptr, TRUE, FALSE, nullptr);
            if (!ov.hEvent) return false;

            const BOOL ok = ReadFile(pipe, buf, toRead, nullptr, &ov);
            const DWORD err = GetLastError();

            if (!ok && err != ERROR_IO_PENDING) {
                CloseHandle(ov.hEvent);
                return false;
            }

            const HANDLE waits[2] = { ov.hEvent, cancel };
            const DWORD  which    = WaitForMultipleObjects(2, waits, FALSE, INFINITE);

            if (which != WAIT_OBJECT_0) {
                CancelIoEx(pipe, &ov);
                DWORD ignore = 0;
                GetOverlappedResult(pipe, &ov, &ignore, TRUE);
                CloseHandle(ov.hEvent);
                return false;
            }

            const BOOL got = GetOverlappedResult(pipe, &ov, &outRead, TRUE);
            CloseHandle(ov.hEvent);
            return got == TRUE;
        }

        void serveOnce(HANDLE pipe) {
            std::vector<char> buffer(kInitReadBuffer);
            DWORD totalRead = 0;

            for (;;) {
                if (totalRead >= buffer.size()) {
                    const std::size_t next = std::min<std::size_t>(
                        buffer.size() * 2, kMaxMessageBytes);
                    if (next <= buffer.size()) {
                        VEL_LOG("[bridge] message exceeded %u byte cap, truncating",
                            kMaxMessageBytes);
                        break;
                    }
                    buffer.resize(next);
                }

                DWORD chunk = 0;
                const bool ok = readWithCancel(pipe, g_shutdownEv,
                    buffer.data() + totalRead,
                    static_cast<DWORD>(buffer.size() - totalRead),
                    chunk);
                if (!ok || chunk == 0) break;
                totalRead += chunk;
            }

            if (totalRead == 0) return;

            processMessage(std::string_view(buffer.data(), totalRead));
        }

        void pipeLoop() {
            const std::string name = pipeName();

            while (g_running.load(std::memory_order_acquire)) {
                HANDLE pipe = CreateNamedPipeA(
                    name.c_str(),
                    PIPE_ACCESS_INBOUND | FILE_FLAG_OVERLAPPED,
                    PIPE_TYPE_BYTE | PIPE_READMODE_BYTE | PIPE_WAIT
                        | PIPE_REJECT_REMOTE_CLIENTS,
                    1,
                    kOutBuffer,
                    kInitReadBuffer,
                    0,
                    nullptr);

                if (pipe == INVALID_HANDLE_VALUE) {
                    VEL_LOG("[bridge] CreateNamedPipe failed err=%lu", GetLastError());
                    Sleep(1000);
                    continue;
                }

                g_pipe = pipe;

                if (!waitForClient(pipe, g_shutdownEv)) {
                    CloseHandle(pipe);
                    g_pipe = INVALID_HANDLE_VALUE;
                    if (!g_running.load(std::memory_order_acquire)) break;
                    continue;
                }

                serveOnce(pipe);

                DisconnectNamedPipe(pipe);
                CloseHandle(pipe);
                g_pipe = INVALID_HANDLE_VALUE;
            }

            g_workerLive.store(false, std::memory_order_release);
        }

    }

    bool start() {
        bool expected = false;
        if (!g_running.compare_exchange_strong(expected, true,
                std::memory_order_acq_rel)) {
            return true;
        }

        g_shutdownEv = CreateEventW(nullptr, TRUE, FALSE, nullptr);
        if (!g_shutdownEv) {
            g_running.store(false, std::memory_order_release);
            return false;
        }

        g_workerLive.store(true, std::memory_order_release);
        threadPool.post([] {
            __try { pipeLoop(); }
            __except (EXCEPTION_EXECUTE_HANDLER) {
                VEL_LOG("[bridge] pipeLoop SEH-caught");
                g_workerLive.store(false, std::memory_order_release);
            }
        });

        VEL_LOG("[bridge] listening  pipe=%s", pipeName().c_str());
        return true;
    }

    std::string workspaceFolder() {
        std::lock_guard<std::mutex> lk(g_workspaceMu);
        return g_workspaceFolder;
    }

    void stop() {
        if (!g_running.exchange(false, std::memory_order_acq_rel)) return;

        if (g_shutdownEv) SetEvent(g_shutdownEv);

        HANDLE pipe = g_pipe;
        if (pipe != INVALID_HANDLE_VALUE) {
            CancelIoEx(pipe, nullptr);
        }

        for (int i = 0; i < 100 && g_workerLive.load(std::memory_order_acquire); ++i) {
            Sleep(10);
        }

        if (g_shutdownEv) {
            CloseHandle(g_shutdownEv);
            g_shutdownEv = nullptr;
        }

        VEL_LOG("[bridge] stopped");
    }

}
