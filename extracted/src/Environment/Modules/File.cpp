#include "File.hpp"
#include "Register.hpp"
#include "Scripting.hpp"

#include "../../Bridge/Bridge.hpp"
#include "../../core/Utils.hpp"

#include <Windows.h>

#include <algorithm>
#include <cctype>
#include <cstdint>
#include <filesystem>
#include <fstream>
#include <string>
#include <string_view>
#include <system_error>
#include <vector>

namespace vel::modules::file {

    namespace fs = std::filesystem;

    namespace {

        constexpr std::size_t kMaxReadBytes    = 128u * 1024u * 1024u;
        constexpr std::size_t kMaxAppendBytes  = 128u * 1024u * 1024u;

        const std::vector<std::string>& disallowedExtensions() {
            static const std::vector<std::string> kList = {
                ".exe", ".com", ".scr", ".pif", ".cpl", ".msc",
                ".bat", ".cmd", ".ps1", ".psd1",
                ".vbs", ".vbe", ".js",  ".jse",
                ".wsf", ".wsh", ".hta", ".scf", ".lnk",
                ".zip", ".rar", ".7z",  ".cab", ".iso", ".img",
                ".xml", ".msi", ".msp", ".reg", ".inf", ".url",
                ".csh", ".vb",  ".ws",  ".sh",  ".lib", ".pdf", ".wtv",
                ".dll", ".sys", ".drv", ".ocx",
            };
            return kList;
        }

        bool hasDisallowedExtension(std::string_view path) {
            std::string lower(path);
            std::transform(lower.begin(), lower.end(), lower.begin(),
                [](unsigned char c) { return static_cast<char>(std::tolower(c)); });
            for (const auto& ext : disallowedExtensions()) {
                if (lower.size() >= ext.size()
                    && lower.compare(lower.size() - ext.size(), ext.size(), ext) == 0)
                    return true;
            }
            return false;
        }

        bool attemptingToEscape(const fs::path& fullPath, const fs::path& workspaceRoot) {
            const auto normFull = fullPath.lexically_normal();
            const auto normRoot = workspaceRoot.lexically_normal();
            std::error_code ec;
            const auto rel = normFull.lexically_relative(normRoot);
            if (rel.empty()) return true;
            const std::string s = rel.generic_string();
            if (s == "..") return true;
            if (s.size() >= 3 && s.compare(0, 3, "../") == 0) return true;
            return false;
        }

        struct Resolved {
            fs::path full;
            fs::path workspace;
        };

        Resolved resolveWorkspacePath(lua_State* L, std::string_view userPath) {
            std::string ws = vel::bridge::workspaceFolder();
            if (ws.size() < 2) {
                luaL_error(L, "workspace folder not set");
            }

            fs::path workspace = fs::path(ws).lexically_normal();
            fs::path relative(userPath);
            fs::path full = (workspace / relative).lexically_normal();

            if (attemptingToEscape(full, workspace)) {
                luaL_error(L, "attempting to escape workspace directory");
            }
            return { std::move(full), std::move(workspace) };
        }

        constexpr const wchar_t kRegSubKey[]    = L"Software\\Roblox\\Ambient";
        constexpr const wchar_t kRegValueName[] = L"SessionCacheId";

        bool readRegistryString(const wchar_t* subKey, const wchar_t* name,
                                std::string& out) {
            HKEY hKey = nullptr;
            if (RegOpenKeyExW(HKEY_CURRENT_USER, subKey, 0, KEY_READ, &hKey)
                != ERROR_SUCCESS) return false;

            DWORD type = 0, sz = 0;
            LSTATUS s = RegQueryValueExW(hKey, name, nullptr, &type, nullptr, &sz);
            if (s != ERROR_SUCCESS || type != REG_SZ || sz == 0) {
                RegCloseKey(hKey);
                return false;
            }

            std::wstring wide(sz / sizeof(wchar_t), L'\0');
            s = RegQueryValueExW(hKey, name, nullptr, &type,
                reinterpret_cast<LPBYTE>(wide.data()), &sz);
            RegCloseKey(hKey);
            if (s != ERROR_SUCCESS) return false;

            while (!wide.empty() && wide.back() == L'\0') wide.pop_back();

            const int n = WideCharToMultiByte(CP_UTF8, 0,
                wide.data(), static_cast<int>(wide.size()),
                nullptr, 0, nullptr, nullptr);
            if (n <= 0) return false;

            out.assign(static_cast<std::size_t>(n), '\0');
            WideCharToMultiByte(CP_UTF8, 0,
                wide.data(), static_cast<int>(wide.size()),
                out.data(), n, nullptr, nullptr);
            return true;
        }

        bool writeRegistryString(const wchar_t* subKey, const wchar_t* name,
                                 const std::string& value) {
            HKEY hKey = nullptr;
            if (RegCreateKeyExW(HKEY_CURRENT_USER, subKey, 0, nullptr,
                REG_OPTION_NON_VOLATILE, KEY_WRITE, nullptr, &hKey, nullptr)
                != ERROR_SUCCESS) return false;

            const int n = MultiByteToWideChar(CP_UTF8, 0,
                value.data(), static_cast<int>(value.size()),
                nullptr, 0);
            if (n < 0) { RegCloseKey(hKey); return false; }

            std::wstring wide(static_cast<std::size_t>(n), L'\0');
            if (n > 0) {
                MultiByteToWideChar(CP_UTF8, 0,
                    value.data(), static_cast<int>(value.size()),
                    wide.data(), n);
            }

            const LSTATUS s = RegSetValueExW(hKey, name, 0, REG_SZ,
                reinterpret_cast<const BYTE*>(wide.data()),
                static_cast<DWORD>((wide.size() + 1) * sizeof(wchar_t)));
            RegCloseKey(hKey);
            return s == ERROR_SUCCESS;
        }

        bool isSafeFolderToken(std::string_view s) {
            if (s.empty() || s.size() > 64) return false;
            for (char c : s) {
                const bool ok = (c >= 'a' && c <= 'z')
                             || (c >= 'A' && c <= 'Z')
                             || (c >= '0' && c <= '9');
                if (!ok) return false;
            }
            return true;
        }

        std::string rotateCustomAssetFolder() {
            std::string prev;
            const bool hadPrev = readRegistryString(kRegSubKey, kRegValueName, prev);
            if (hadPrev && isSafeFolderToken(prev)) {
                std::error_code ec;
                const auto old = fs::current_path() / "ExtraContent" / prev;
                if (fs::is_directory(old, ec))
                    fs::remove_all(old, ec);
            }
            std::string fresh = vel::utils::randomString(32);
            writeRegistryString(kRegSubKey, kRegValueName, fresh);
            return fresh;
        }

        const std::string& customAssetFolder() {
            static const std::string kName = rotateCustomAssetFolder();
            return kName;
        }

    }

    int rbx_makefolder(lua_State* L) {
        std::size_t n = 0;
        const char* p = luaL_checklstring(L, 1, &n);
        auto [full, _] = resolveWorkspacePath(L, std::string_view(p, n));

        std::error_code ec;
        fs::create_directories(full, ec);
        if (ec) luaL_error(L, "failed to create directory");
        return 0;
    }

    int rbx_delfolder(lua_State* L) {
        std::size_t n = 0;
        const char* p = luaL_checklstring(L, 1, &n);
        auto [full, _] = resolveWorkspacePath(L, std::string_view(p, n));

        std::error_code ec;
        const auto removed = fs::remove_all(full, ec);
        if (ec || removed == 0) luaL_error(L, "folder does not exist");
        return 0;
    }

    int rbx_isfolder(lua_State* L) {
        lua_rawcheckstack(L, 1);
        std::size_t n = 0;
        const char* p = luaL_checklstring(L, 1, &n);
        auto [full, _] = resolveWorkspacePath(L, std::string_view(p, n));

        std::error_code ec;
        lua_pushboolean(L, fs::is_directory(full, ec));
        return 1;
    }

    int rbx_isfile(lua_State* L) {
        lua_rawcheckstack(L, 1);
        std::size_t n = 0;
        const char* p = luaL_checklstring(L, 1, &n);
        auto [full, _] = resolveWorkspacePath(L, std::string_view(p, n));

        std::error_code ec;
        lua_pushboolean(L, fs::is_regular_file(full, ec));
        return 1;
    }

    int rbx_listfiles(lua_State* L) {
        lua_rawcheckstack(L, 3);
        std::size_t n = 0;
        const char* p = luaL_checklstring(L, 1, &n);
        auto [full, workspace] = resolveWorkspacePath(L, std::string_view(p, n));

        std::error_code ec;
        if (!fs::is_directory(full, ec)) luaL_error(L, "folder does not exist");

        const std::string wsPrefix = workspace.generic_string();
        lua_createtable(L, 0, 0);

        int i = 1;
        for (const auto& entry : fs::directory_iterator(full, ec)) {
            if (ec) break;
            std::string full_s = entry.path().generic_string();
            std::string rel    = full_s;
            if (rel.size() > wsPrefix.size()
                && rel.compare(0, wsPrefix.size(), wsPrefix) == 0) {
                rel = rel.substr(wsPrefix.size());
                if (!rel.empty() && rel.front() == '/') rel.erase(0, 1);
            }
            lua_pushinteger(L, i++);
            lua_pushlstring(L, rel.data(), rel.size());
            lua_settable(L, -3);
        }
        return 1;
    }

    int rbx_readfile(lua_State* L) {
        lua_rawcheckstack(L, 1);
        std::size_t n = 0;
        const char* p = luaL_checklstring(L, 1, &n);
        auto [full, _] = resolveWorkspacePath(L, std::string_view(p, n));

        std::error_code ec;
        if (!fs::is_regular_file(full, ec)) luaL_error(L, "file does not exist");

        const auto sz = fs::file_size(full, ec);
        if (ec) luaL_error(L, "failed to stat file");
        if (sz > kMaxReadBytes) luaL_error(L, "file exceeds max size");

        std::string content(static_cast<std::size_t>(sz), '\0');
        {
            std::ifstream in(full, std::ios::binary);
            if (!in) luaL_error(L, "failed to open file");
            in.read(content.data(), static_cast<std::streamsize>(sz));
            content.resize(static_cast<std::size_t>(in.gcount()));
        }

        lua_pushlstring(L, content.data(), content.size());
        return 1;
    }

    int rbx_writefile(lua_State* L) {
        std::size_t upN = 0, ctN = 0;
        const char* up = luaL_checklstring(L, 1, &upN);
        const char* ct = luaL_checklstring(L, 2, &ctN);

        std::string userPath(up, upN);
        if (hasDisallowedExtension(userPath))
            luaL_error(L, "forbidden file extension");

        auto [full, _] = resolveWorkspacePath(L, userPath);

        std::error_code ec;
        if (auto parent = full.parent_path(); !parent.empty()) {
            fs::create_directories(parent, ec);
            if (ec) luaL_error(L, "failed to create directory");
        }

        bool ok = false;
        {
            std::ofstream out(full, std::ios::binary | std::ios::trunc);
            if (!out) luaL_error(L, "failed to open file for writing");
            out.write(ct, static_cast<std::streamsize>(ctN));
            ok = static_cast<bool>(out);
        }
        if (!ok) luaL_error(L, "failed to write file");
        return 0;
    }

    int rbx_appendfile(lua_State* L) {
        std::size_t upN = 0, ctN = 0;
        const char* up = luaL_checklstring(L, 1, &upN);
        const char* ct = luaL_checklstring(L, 2, &ctN);
        if (ctN > kMaxAppendBytes) luaL_error(L, "content exceeds max size");

        std::string userPath(up, upN);
        if (hasDisallowedExtension(userPath))
            luaL_error(L, "forbidden file extension");

        auto [full, _] = resolveWorkspacePath(L, userPath);

        bool ok = false;
        {
            std::ofstream out(full, std::ios::binary | std::ios::app);
            if (!out) luaL_error(L, "failed to open file for writing");
            out.write(ct, static_cast<std::streamsize>(ctN));
            ok = static_cast<bool>(out);
        }
        if (!ok) luaL_error(L, "failed to write file");
        return 0;
    }

    int rbx_delfile(lua_State* L) {
        std::size_t n = 0;
        const char* p = luaL_checklstring(L, 1, &n);
        auto [full, _] = resolveWorkspacePath(L, std::string_view(p, n));

        std::error_code ec;
        if (!fs::remove(full, ec) || ec) luaL_error(L, "file does not exist");
        return 0;
    }

    int rbx_getcustomasset(lua_State* L) {
        lua_rawcheckstack(L, 1);
        std::size_t n = 0;
        const char* p = luaL_checklstring(L, 1, &n);
        auto [full, _] = resolveWorkspacePath(L, std::string_view(p, n));

        std::error_code ec;
        if (!fs::is_regular_file(full, ec))
            luaL_error(L, "failed to find local asset");

        const std::string& folder = customAssetFolder();
        const fs::path assetsDir  = fs::current_path() / "ExtraContent" / folder;
        const fs::path assetsFile = assetsDir / full.filename();

        fs::create_directories(assetsDir, ec);
        if (ec) luaL_error(L, "failed to prepare asset directory");

        fs::copy_file(full, assetsFile,
            fs::copy_options::update_existing, ec);
        if (ec) luaL_error(L, "failed to copy asset");

        static constexpr char kScheme[] = { 'r','b','x','a','s','s','e','t', 0 };
        std::string url = std::string(kScheme) + "://"
                        + folder + "/" + assetsFile.filename().generic_string();
        lua_pushlstring(L, url.data(), url.size());
        return 1;
    }

    int rbx_loadfile(lua_State* L) {
        std::size_t n = 0;
        const char* p = luaL_checklstring(L, 1, &n);
        const std::string userPath(p, n);

        auto [full, _] = resolveWorkspacePath(L, userPath);

        std::error_code ec;
        if (!fs::is_regular_file(full, ec))
            luaL_error(L, "file does not exist");

        const auto sz = fs::file_size(full, ec);
        if (ec) luaL_error(L, "failed to stat file");
        if (sz > kMaxReadBytes) luaL_error(L, "file exceeds max size");

        std::string content(static_cast<std::size_t>(sz), '\0');
        {
            std::ifstream in(full, std::ios::binary);
            if (!in) luaL_error(L, "failed to open file");
            in.read(content.data(), static_cast<std::streamsize>(sz));
            content.resize(static_cast<std::size_t>(in.gcount()));
        }

        const std::string chunk = "@" + userPath;
        return vel::modules::scripting::loadStringOnto(
            L, content.data(), content.size(), chunk.c_str());
    }

    int rbx_setclipboard(lua_State* L) {
        std::size_t textLen = 0;
        const char* text = luaL_checklstring(L, 1, &textLen);

        const int wideLen = MultiByteToWideChar(CP_UTF8, 0, text,
            static_cast<int>(textLen), nullptr, 0);
        if (wideLen < 0) return 0;

        if (!OpenClipboard(nullptr)) return 0;

        if (!EmptyClipboard()) {
            CloseClipboard();
            return 0;
        }

        HGLOBAL hGlobal = GlobalAlloc(GMEM_MOVEABLE,
            static_cast<SIZE_T>(wideLen + 1) * sizeof(wchar_t));
        if (!hGlobal) { CloseClipboard(); return 0; }

        wchar_t* pData = static_cast<wchar_t*>(GlobalLock(hGlobal));
        if (!pData) { GlobalFree(hGlobal); CloseClipboard(); return 0; }

        if (wideLen > 0) {
            MultiByteToWideChar(CP_UTF8, 0, text,
                static_cast<int>(textLen), pData, wideLen);
        }
        pData[wideLen] = L'\0';
        GlobalUnlock(hGlobal);

        if (!SetClipboardData(CF_UNICODETEXT, hGlobal)) {
            GlobalFree(hGlobal);
            CloseClipboard();
            return 0;
        }

        CloseClipboard();
        return 0;
    }

    void initFilesystem() {
        (void)customAssetFolder();
    }

    int rbx_dofile(lua_State* L) {
        const int base = lua_gettop(L);

        rbx_loadfile(L);

        if (!lua_isfunction(L, base + 1)) {
            const char* err = lua_tostring(L, base + 2);
            luaL_error(L, "dofile: %s", err ? err : "could not load file");
        }

        lua_settop(L, base + 1);
        lua_call(L, 0, LUA_MULTRET);

        return lua_gettop(L) - base;
    }

    void registerFile(lua_State* L) {
        RegisterFunction(L, rbx_makefolder,     "makefolder");
        RegisterFunction(L, rbx_delfolder,      "delfolder");
        RegisterFunction(L, rbx_isfolder,       "isfolder");
        RegisterFunction(L, rbx_listfiles,      "listfiles");

        RegisterFunction(L, rbx_readfile,       "readfile");
        RegisterFunction(L, rbx_writefile,      "writefile");
        RegisterFunction(L, rbx_appendfile,     "appendfile");
        RegisterFunction(L, rbx_isfile,         "isfile");
        RegisterFunction(L, rbx_delfile,        "delfile");

        RegisterFunction(L, rbx_getcustomasset, "getcustomasset");

        RegisterFunction(L, rbx_loadfile,       "loadfile");
        RegisterFunction(L, rbx_dofile,         "dofile");

        RegisterFunction(L, rbx_setclipboard,   "setclipboard");
        RegisterFunction(L, rbx_setclipboard,   "setrbxclipboard");
        RegisterFunction(L, rbx_setclipboard,   "toclipboard");
    }

}
