#include "HttpClient.hpp"

#include <Windows.h>
#include <winhttp.h>

#include <memory>
#include <string>

#pragma comment(lib, "winhttp.lib")

namespace vel::http {

    namespace {

        struct HandleDeleter {
            void operator()(void* h) const noexcept {
                if (h) WinHttpCloseHandle(h);
            }
        };

        using Handle = std::unique_ptr<void, HandleDeleter>;

        std::wstring widen(const std::string& s) {
            if (s.empty()) return {};
            const int n = MultiByteToWideChar(CP_UTF8, 0, s.data(),
                static_cast<int>(s.size()), nullptr, 0);
            if (n <= 0) return {};

            std::wstring out(static_cast<std::size_t>(n), L'\0');
            MultiByteToWideChar(CP_UTF8, 0, s.data(),
                static_cast<int>(s.size()), out.data(), n);
            return out;
        }

        std::string narrow(const wchar_t* s, std::size_t len) {
            if (!s || !len) return {};
            const int n = WideCharToMultiByte(CP_UTF8, 0, s,
                static_cast<int>(len), nullptr, 0, nullptr, nullptr);
            if (n <= 0) return {};

            std::string out(static_cast<std::size_t>(n), '\0');
            WideCharToMultiByte(CP_UTF8, 0, s, static_cast<int>(len),
                out.data(), n, nullptr, nullptr);
            return out;
        }

        std::string lastErrorText() {
            return "winhttp error " + std::to_string(GetLastError());
        }

        void parseRawHeaders(const std::wstring& raw, HeaderList& out) {
            std::size_t start = 0;

            while (start < raw.size()) {
                std::size_t end = raw.find(L"\r\n", start);
                if (end == std::wstring::npos) end = raw.size();

                if (end > start) {
                    const std::wstring line = raw.substr(start, end - start);
                    const std::size_t colon = line.find(L':');

                    if (colon != std::wstring::npos) {
                        std::size_t vs = colon + 1;
                        while (vs < line.size() && (line[vs] == L' ' || line[vs] == L'\t')) ++vs;

                        out.emplace_back(
                            narrow(line.data(), colon),
                            narrow(line.data() + vs, line.size() - vs));
                    }
                }
                start = end + 2;
            }
        }

    }

    Response perform(const Request& req) {
        Response res;

        if (req.url.rfind("http://", 0) != 0 && req.url.rfind("https://", 0) != 0) {
            res.error = "invalid protocol (expected http:// or https://)";
            return res;
        }

        Handle session(WinHttpOpen(L"Roblox/WinInet",
            WINHTTP_ACCESS_TYPE_AUTOMATIC_PROXY,
            WINHTTP_NO_PROXY_NAME, WINHTTP_NO_PROXY_BYPASS, 0));

        if (!session) { res.error = lastErrorText(); return res; }

        const std::wstring wurl = widen(req.url);

        URL_COMPONENTS uc{};
        uc.dwStructSize = sizeof(uc);
        uc.dwSchemeLength = uc.dwHostNameLength = uc.dwUrlPathLength = uc.dwExtraInfoLength = ~0u;

        if (!WinHttpCrackUrl(wurl.c_str(), static_cast<DWORD>(wurl.size()), 0, &uc)) {
            res.error = "malformed url";
            return res;
        }

        const std::wstring host(uc.lpszHostName, uc.dwHostNameLength);
        std::wstring path(uc.lpszUrlPath, uc.dwUrlPathLength);
        if (uc.dwExtraInfoLength) path.append(uc.lpszExtraInfo, uc.dwExtraInfoLength);
        if (path.empty()) path = L"/";

        Handle connect(WinHttpConnect(session.get(), host.c_str(), uc.nPort, 0));
        if (!connect) { res.error = lastErrorText(); return res; }

        const DWORD flags = (uc.nScheme == INTERNET_SCHEME_HTTPS) ? WINHTTP_FLAG_SECURE : 0;

        Handle request(WinHttpOpenRequest(connect.get(),
            widen(req.method).c_str(), path.c_str(),
            nullptr, WINHTTP_NO_REFERER, WINHTTP_DEFAULT_ACCEPT_TYPES, flags));

        if (!request) { res.error = lastErrorText(); return res; }

        std::wstring headerBlob;
        for (const auto& h : req.headers) {
            headerBlob += widen(h.first);
            headerBlob += L": ";
            headerBlob += widen(h.second);
            headerBlob += L"\r\n";
        }

        LPCWSTR   headerPtr = WINHTTP_NO_ADDITIONAL_HEADERS;
        DWORD     headerLen = 0;
        if (!headerBlob.empty()) {
            headerPtr = headerBlob.c_str();
            headerLen = static_cast<DWORD>(headerBlob.size());
        }

        const BOOL sent = WinHttpSendRequest(request.get(),
            headerPtr, headerLen,
            req.body.empty() ? WINHTTP_NO_REQUEST_DATA : const_cast<char*>(req.body.data()),
            static_cast<DWORD>(req.body.size()),
            static_cast<DWORD>(req.body.size()), 0);

        if (!sent) { res.error = lastErrorText(); return res; }

        if (!WinHttpReceiveResponse(request.get(), nullptr)) {
            res.error = lastErrorText();
            return res;
        }

        DWORD status = 0;
        DWORD size = sizeof(status);
        WinHttpQueryHeaders(request.get(),
            WINHTTP_QUERY_STATUS_CODE | WINHTTP_QUERY_FLAG_NUMBER,
            WINHTTP_HEADER_NAME_BY_INDEX, &status, &size, WINHTTP_NO_HEADER_INDEX);
        res.statusCode = static_cast<int>(status);

        size = 0;
        WinHttpQueryHeaders(request.get(), WINHTTP_QUERY_STATUS_TEXT,
            WINHTTP_HEADER_NAME_BY_INDEX, nullptr, &size, WINHTTP_NO_HEADER_INDEX);
        if (size) {
            std::wstring text(size / sizeof(wchar_t), L'\0');
            if (WinHttpQueryHeaders(request.get(), WINHTTP_QUERY_STATUS_TEXT,
                WINHTTP_HEADER_NAME_BY_INDEX, text.data(), &size, WINHTTP_NO_HEADER_INDEX)) {
                while (!text.empty() && text.back() == L'\0') text.pop_back();
                res.statusMessage = narrow(text.data(), text.size());
            }
        }

        size = 0;
        WinHttpQueryHeaders(request.get(), WINHTTP_QUERY_RAW_HEADERS_CRLF,
            WINHTTP_HEADER_NAME_BY_INDEX, nullptr, &size, WINHTTP_NO_HEADER_INDEX);
        if (size) {
            std::wstring raw(size / sizeof(wchar_t), L'\0');
            if (WinHttpQueryHeaders(request.get(), WINHTTP_QUERY_RAW_HEADERS_CRLF,
                WINHTTP_HEADER_NAME_BY_INDEX, raw.data(), &size, WINHTTP_NO_HEADER_INDEX))
                parseRawHeaders(raw, res.headers);
        }

        for (;;) {
            DWORD avail = 0;
            if (!WinHttpQueryDataAvailable(request.get(), &avail)) {
                res.error = lastErrorText();
                return res;
            }
            if (!avail) break;

            const std::size_t at = res.body.size();
            res.body.resize(at + avail);

            DWORD read = 0;
            if (!WinHttpReadData(request.get(), res.body.data() + at, avail, &read)) {
                res.error = lastErrorText();
                return res;
            }

            res.body.resize(at + read);
            if (!read) break;
        }

        res.ok = true;
        return res;
    }

}
