#include "WebSocketClient.hpp"
#include "Log.hpp"

#include <algorithm>
#include <cctype>
#include <cstdint>
#include <string>
#include <vector>

#include <Windows.h>
#include <winhttp.h>

#pragma comment(lib, "winhttp.lib")

namespace vel::ws {

    namespace {

        constexpr std::size_t kChunk = 8192;

        std::wstring widen(const std::string& s) {
            if (s.empty()) return {};
            const int n = MultiByteToWideChar(CP_UTF8, 0, s.data(),
                                              static_cast<int>(s.size()), nullptr, 0);
            std::wstring out(static_cast<std::size_t>(n), L'\0');
            MultiByteToWideChar(CP_UTF8, 0, s.data(), static_cast<int>(s.size()),
                                out.data(), n);
            return out;
        }

        std::string lower(std::string s) {
            std::transform(s.begin(), s.end(), s.begin(),
                [](unsigned char c) { return static_cast<char>(std::tolower(c)); });
            return s;
        }

        bool rewriteScheme(const std::string& url, std::string& out, bool& secure) {
            const std::string low = lower(url);

            if (low.rfind("wss://", 0) == 0) {
                secure = true;
                out = "https://" + url.substr(6);
                return true;
            }
            if (low.rfind("ws://", 0) == 0) {
                secure = false;
                out = "http://" + url.substr(5);
                return true;
            }
            if (low.rfind("https://", 0) == 0) { secure = true;  out = url; return true; }
            if (low.rfind("http://", 0) == 0)  { secure = false; out = url; return true; }

            return false;
        }

    }

    Client::~Client() {
        close();
        if (worker_.joinable()) {
            if (worker_.get_id() == std::this_thread::get_id()) worker_.detach();
            else                                               worker_.join();
        }

        if (socket_)  WinHttpCloseHandle(socket_);
        if (request_) WinHttpCloseHandle(request_);
        if (connect_) WinHttpCloseHandle(connect_);
        if (session_) WinHttpCloseHandle(session_);
    }

    std::shared_ptr<Client> Client::connect(const std::string& url, std::string& error) {
        std::string http;
        bool secure = false;
        if (!rewriteScheme(url, http, secure)) {
            error = "url must begin with ws:// or wss://";
            return nullptr;
        }

        const std::wstring wurl = widen(http);

        URL_COMPONENTS uc{};
        uc.dwStructSize = sizeof(uc);
        uc.dwSchemeLength = uc.dwHostNameLength =
            uc.dwUrlPathLength = uc.dwExtraInfoLength = ~0u;

        if (!WinHttpCrackUrl(wurl.c_str(), static_cast<DWORD>(wurl.size()), 0, &uc)) {
            error = "malformed url";
            return nullptr;
        }

        const std::wstring host(uc.lpszHostName, uc.dwHostNameLength);
        std::wstring path(uc.lpszUrlPath, uc.dwUrlPathLength);
        if (uc.dwExtraInfoLength) path.append(uc.lpszExtraInfo, uc.dwExtraInfoLength);
        if (path.empty()) path = L"/";

        std::string hostUtf8(host.begin(), host.end());

        const DWORD accessTypes[] = {
            WINHTTP_ACCESS_TYPE_AUTOMATIC_PROXY,
            WINHTTP_ACCESS_TYPE_DEFAULT_PROXY,
            WINHTTP_ACCESS_TYPE_NO_PROXY,
        };

        std::string attempts;

        for (const DWORD access : accessTypes) {
            auto c = std::shared_ptr<Client>(new Client());

            c->session_ = WinHttpOpen(L"Roblox/WinInet", access,
                                      WINHTTP_NO_PROXY_NAME, WINHTTP_NO_PROXY_BYPASS, 0);
            if (!c->session_) {
                attempts += " open=" + std::to_string(GetLastError());
                continue;
            }

            WinHttpSetTimeouts(c->session_, 10000, 10000, 20000, 20000);

            c->connect_ = WinHttpConnect(c->session_, host.c_str(), uc.nPort, 0);
            if (!c->connect_) {
                attempts += " connect=" + std::to_string(GetLastError());
                continue;
            }

            const DWORD flags = secure ? WINHTTP_FLAG_SECURE : 0u;

            c->request_ = WinHttpOpenRequest(c->connect_, L"GET", path.c_str(), nullptr,
                                             WINHTTP_NO_REFERER,
                                             WINHTTP_DEFAULT_ACCEPT_TYPES, flags);
            if (!c->request_) {
                attempts += " open_request=" + std::to_string(GetLastError());
                continue;
            }

            if (!WinHttpSetOption(c->request_, WINHTTP_OPTION_UPGRADE_TO_WEB_SOCKET,
                                  nullptr, 0)) {
                error = "this build of Windows has no WebSocket support";
                return nullptr;
            }

            if (!WinHttpSendRequest(c->request_, WINHTTP_NO_ADDITIONAL_HEADERS, 0,
                                    WINHTTP_NO_REQUEST_DATA, 0, 0, 0)) {
                attempts += " send=" + std::to_string(GetLastError());
                continue;
            }

            if (!WinHttpReceiveResponse(c->request_, nullptr)) {
                attempts += " recv=" + std::to_string(GetLastError());
                continue;
            }

            DWORD status = 0, statusLen = sizeof(status);
            WinHttpQueryHeaders(c->request_,
                                WINHTTP_QUERY_STATUS_CODE | WINHTTP_QUERY_FLAG_NUMBER,
                                WINHTTP_HEADER_NAME_BY_INDEX, &status, &statusLen,
                                WINHTTP_NO_HEADER_INDEX);

            c->socket_ = reinterpret_cast<void*>(
                WinHttpWebSocketCompleteUpgrade(c->request_, 0));
            if (!c->socket_) {
                attempts += " upgrade=" + std::to_string(GetLastError())
                          + "/http" + std::to_string(status);
                continue;
            }

            WinHttpCloseHandle(c->request_);
            c->request_ = nullptr;

            c->open_.store(true, std::memory_order_release);
            return c;
        }

        error = "could not reach " + hostUtf8 + ":" + std::to_string(uc.nPort)
              + " [" + attempts + " ]";
        return nullptr;
    }

    bool Client::send(const std::string& payload, bool binary) {
        if (!open_.load(std::memory_order_acquire) || !socket_) return false;

        const auto type = binary ? WINHTTP_WEB_SOCKET_BINARY_MESSAGE_BUFFER_TYPE
                                 : WINHTTP_WEB_SOCKET_UTF8_MESSAGE_BUFFER_TYPE;

        const DWORD rc = WinHttpWebSocketSend(
            socket_, type,
            payload.empty() ? nullptr : const_cast<char*>(payload.data()),
            static_cast<DWORD>(payload.size()));

        return rc == NO_ERROR;
    }

    void Client::close() {
        if (!open_.exchange(false, std::memory_order_acq_rel)) return;
        if (socket_)
            WinHttpWebSocketClose(socket_, WINHTTP_WEB_SOCKET_SUCCESS_CLOSE_STATUS,
                                  nullptr, 0);
    }

    void Client::fireClosedOnce() {
        if (closeFired_.exchange(true, std::memory_order_acq_rel)) return;
        if (onClose_) onClose_();
    }

    void Client::startReceiving(std::shared_ptr<Client> self) {
        worker_ = std::thread([this, self]() mutable { receiveLoop(std::move(self)); });
    }

    void Client::receiveLoop(std::shared_ptr<Client> self) {
        std::vector<char> chunk(kChunk);
        std::string message;
        bool binary = false;


        for (;;) {
            if (!socket_) break;

            DWORD read = 0;
            WINHTTP_WEB_SOCKET_BUFFER_TYPE type{};

            const DWORD rc = WinHttpWebSocketReceive(
                socket_, chunk.data(), static_cast<DWORD>(chunk.size()), &read, &type);

            if (rc != NO_ERROR) break;

            if (type == WINHTTP_WEB_SOCKET_CLOSE_BUFFER_TYPE) break;

            const bool fragment =
                type == WINHTTP_WEB_SOCKET_UTF8_FRAGMENT_BUFFER_TYPE ||
                type == WINHTTP_WEB_SOCKET_BINARY_FRAGMENT_BUFFER_TYPE;

            if (type == WINHTTP_WEB_SOCKET_BINARY_MESSAGE_BUFFER_TYPE ||
                type == WINHTTP_WEB_SOCKET_BINARY_FRAGMENT_BUFFER_TYPE)
                binary = true;

            message.append(chunk.data(), read);

            if (!fragment) {
                if (onMessage_) onMessage_(message, binary);
                message.clear();
                binary = false;
            }
        }

        open_.store(false, std::memory_order_release);
        fireClosedOnce();
    }

}
