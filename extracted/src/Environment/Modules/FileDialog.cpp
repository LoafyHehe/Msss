#include "FileDialog.hpp"
#include "Register.hpp"

#include "../../Execution/Yielder.hpp"

#include "../../Roblox/Luau/VM/include/lua.h"
#include "../../Roblox/Luau/VM/include/lualib.h"

#include <algorithm>
#include <cstring>
#include <filesystem>
#include <fstream>
#include <iterator>
#include <memory>
#include <new>
#include <string>
#include <system_error>
#include <utility>
#include <vector>

#include <Windows.h>
#include <commdlg.h>
#include <objbase.h>
#include <shlobj.h>

#pragma comment(lib, "comdlg32.lib")
#pragma comment(lib, "shell32.lib")
#pragma comment(lib, "ole32.lib")

namespace vel::modules::filedialog {

    namespace {

        namespace fs = std::filesystem;

        constexpr const char* kItemMeta = "vel.dialogitem";

        struct DialogItem {
            std::string path;
            bool        isFolder;
        };

        struct Options {
            std::string title;
            std::string defaultPath;
            std::string suggestedName;
            std::string defaultExtension;
            std::vector<std::string> extensions;
        };

        struct StaScope {
            HRESULT hr;
            StaScope()
                : hr(::CoInitializeEx(nullptr,
                    COINIT_APARTMENTTHREADED | COINIT_DISABLE_OLE1DDE)) {}
            ~StaScope() { if (SUCCEEDED(hr)) ::CoUninitialize(); }
            StaScope(const StaScope&) = delete;
            StaScope& operator=(const StaScope&) = delete;
        };

        std::string optField(lua_State* L, int idx, const char* key) {
            if (lua_type(L, idx) != LUA_TTABLE) return {};

            lua_getfield(L, idx, key);
            std::string out;
            if (lua_type(L, -1) == LUA_TSTRING) {
                std::size_t n = 0;
                const char* s = lua_tolstring(L, -1, &n);
                if (s) out.assign(s, n);
            }
            lua_pop(L, 1);
            return out;
        }

        Options readOptions(lua_State* L, int idx) {
            Options o;
            if (lua_type(L, idx) != LUA_TTABLE) return o;

            o.title            = optField(L, idx, "title");
            o.defaultPath      = optField(L, idx, "defaultPath");
            o.suggestedName    = optField(L, idx, "suggestedName");
            o.defaultExtension = optField(L, idx, "defaultExtension");

            lua_getfield(L, idx, "extensionFilter");
            if (lua_type(L, -1) == LUA_TTABLE) {
                const int n = static_cast<int>(lua_objlen(L, -1));
                for (int i = 1; i <= n; ++i) {
                    lua_rawgeti(L, -1, i);
                    if (lua_type(L, -1) == LUA_TSTRING) {
                        std::string ext = lua_tostring(L, -1);
                        while (!ext.empty() && (ext.front() == '.' || ext.front() == '*'))
                            ext.erase(ext.begin());
                        if (!ext.empty()) o.extensions.push_back(std::move(ext));
                    }
                    lua_pop(L, 1);
                }
            }
            lua_pop(L, 1);

            return o;
        }

        std::string buildFilter(const std::vector<std::string>& exts) {
            std::string out;

            if (!exts.empty()) {
                std::string patterns;
                for (std::size_t i = 0; i < exts.size(); ++i) {
                    if (i) patterns += ';';
                    patterns += "*.";
                    patterns += exts[i];
                }
                out += "Supported Files (" + patterns + ")";
                out.push_back('\0');
                out += patterns;
                out.push_back('\0');
            }

            out += "All Files (*.*)";
            out.push_back('\0');
            out += "*.*";
            out.push_back('\0');
            out.push_back('\0');
            return out;
        }

        void pushItem(lua_State* L, std::string path, bool isFolder) {
            void* ud = lua_newuserdatadtor(L, sizeof(DialogItem), [](lua_State* L, void* p) {
                static_cast<DialogItem*>(p)->~DialogItem();
            });
            new (ud) DialogItem{ std::move(path), isFolder };

            luaL_getmetatable(L, kItemMeta);
            lua_setmetatable(L, -2);
        }

        DialogItem* itemAt(lua_State* L, int idx) {
            return static_cast<DialogItem*>(luaL_checkudata(L, idx, kItemMeta));
        }

        DialogItem* fileAt(lua_State* L, int idx) {
            auto* it = itemAt(L, idx);
            if (it->isFolder) luaL_error(L, "expected a file, got a folder");
            return it;
        }

        DialogItem* folderAt(lua_State* L, int idx) {
            auto* it = itemAt(L, idx);
            if (!it->isFolder) luaL_error(L, "expected a folder, got a file");
            return it;
        }

        int item_getname(lua_State* L) {
            auto* it = itemAt(L, 1);
            const auto name = fs::path(it->path).filename().string();
            lua_pushlstring(L, name.data(), name.size());
            return 1;
        }

        int item_isfile(lua_State* L) {
            lua_pushboolean(L, !itemAt(L, 1)->isFolder);
            return 1;
        }

        int item_isfolder(lua_State* L) {
            lua_pushboolean(L, itemAt(L, 1)->isFolder);
            return 1;
        }

        int item_delete(lua_State* L) {
            auto* it = itemAt(L, 1);

            std::error_code ec;
            if (it->isFolder) fs::remove_all(it->path, ec);
            else              fs::remove(it->path, ec);

            if (ec) luaL_error(L, "delete failed: %s", ec.message().c_str());
            return 0;
        }

        int file_read(lua_State* L) {
            auto* it = fileAt(L, 1);

            std::ifstream in(it->path, std::ios::binary);
            if (!in) luaL_error(L, "could not open file for reading");

            std::string data((std::istreambuf_iterator<char>(in)),
                              std::istreambuf_iterator<char>());

            lua_pushlstring(L, data.data(), data.size());
            return 1;
        }

        int file_write(lua_State* L) {
            auto* it = fileAt(L, 1);

            std::size_t n = 0;
            const char* s = luaL_checklstring(L, 2, &n);

            std::ofstream out(it->path, std::ios::binary | std::ios::trunc);
            if (!out) luaL_error(L, "could not open file for writing");
            if (n) out.write(s, static_cast<std::streamsize>(n));
            return 0;
        }

        int file_append(lua_State* L) {
            auto* it = fileAt(L, 1);

            std::size_t n = 0;
            const char* s = luaL_checklstring(L, 2, &n);

            std::ofstream out(it->path, std::ios::binary | std::ios::app);
            if (!out) luaL_error(L, "could not open file for appending");
            if (n) out.write(s, static_cast<std::streamsize>(n));
            return 0;
        }

        int folder_list(lua_State* L) {
            auto* it = folderAt(L, 1);
            const bool recursive = luaL_optboolean(L, 2, false);

            std::vector<std::pair<std::string, bool>> found;
            std::error_code ec;

            if (recursive) {
                for (auto e = fs::recursive_directory_iterator(it->path, ec);
                     e != fs::recursive_directory_iterator(); e.increment(ec)) {
                    if (ec) break;
                    found.emplace_back(e->path().string(), e->is_directory(ec));
                }
            }
            else {
                for (auto e = fs::directory_iterator(it->path, ec);
                     e != fs::directory_iterator(); e.increment(ec)) {
                    if (ec) break;
                    found.emplace_back(e->path().string(), e->is_directory(ec));
                }
            }

            lua_createtable(L, static_cast<int>(found.size()), 0);
            for (std::size_t i = 0; i < found.size(); ++i) {
                pushItem(L, found[i].first, found[i].second);
                lua_rawseti(L, -2, static_cast<int>(i) + 1);
            }
            return 1;
        }

        int folder_makefolder(lua_State* L) {
            auto* it = folderAt(L, 1);

            std::size_t n = 0;
            const char* raw = luaL_checklstring(L, 2, &n);
            const std::string name(raw, n);

            if (name.empty() || name.find("..") != std::string::npos ||
                name.find('/') != std::string::npos ||
                name.find('\\') != std::string::npos)
                luaL_argerror(L, 2, "invalid folder name");

            const auto target = (fs::path(it->path) / name).lexically_normal();

            std::error_code ec;
            fs::create_directories(target, ec);
            if (ec) luaL_error(L, "could not create folder: %s", ec.message().c_str());

            pushItem(L, target.string(), true);
            return 1;
        }

        int item_index(lua_State* L) {
            auto* it = itemAt(L, 1);
            const char* key = luaL_checkstring(L, 2);

            if (std::strcmp(key, "GetName")  == 0) { lua_pushcclosure(L, item_getname,  nullptr, 0); return 1; }
            if (std::strcmp(key, "IsFile")   == 0) { lua_pushcclosure(L, item_isfile,   nullptr, 0); return 1; }
            if (std::strcmp(key, "IsFolder") == 0) { lua_pushcclosure(L, item_isfolder, nullptr, 0); return 1; }
            if (std::strcmp(key, "Delete")   == 0) { lua_pushcclosure(L, item_delete,   nullptr, 0); return 1; }

            if (it->isFolder) {
                if (std::strcmp(key, "List")       == 0) { lua_pushcclosure(L, folder_list,       nullptr, 0); return 1; }
                if (std::strcmp(key, "MakeFolder") == 0) { lua_pushcclosure(L, folder_makefolder, nullptr, 0); return 1; }
            }
            else {
                if (std::strcmp(key, "Read")   == 0) { lua_pushcclosure(L, file_read,   nullptr, 0); return 1; }
                if (std::strcmp(key, "Write")  == 0) { lua_pushcclosure(L, file_write,  nullptr, 0); return 1; }
                if (std::strcmp(key, "Append") == 0) { lua_pushcclosure(L, file_append, nullptr, 0); return 1; }
            }

            lua_pushnil(L);
            return 1;
        }

        int item_tostring(lua_State* L) {
            auto* it = itemAt(L, 1);
            lua_pushlstring(L, it->path.data(), it->path.size());
            return 1;
        }

        void ensureMeta(lua_State* L) {
            if (luaL_newmetatable(L, kItemMeta)) {
                RegisterFunctionInTable(L, item_index, "__index");
                RegisterFunctionInTable(L, item_tostring, "__tostring");
                lua_pushstring(L, "DialogItem");
                lua_setfield(L, -2, "__type");
                lua_pushboolean(L, 0);
                lua_setfield(L, -2, "__metatable");
            }
            lua_pop(L, 1);
        }

        std::string runOpenDialog(const Options& o, bool multi,
                                  std::vector<std::string>* many) {
            StaScope sta;

            const auto filter = buildFilter(o.extensions);
            const std::string title = o.title.empty() ? "Open" : o.title;

            std::vector<char> buffer(multi ? 0x8000 : MAX_PATH, '\0');

            OPENFILENAMEA ofn{};
            ofn.lStructSize     = sizeof(ofn);
            ofn.hwndOwner       = nullptr;
            ofn.lpstrFilter     = filter.data();
            ofn.lpstrFile       = buffer.data();
            ofn.nMaxFile        = static_cast<DWORD>(buffer.size());
            ofn.lpstrTitle      = title.c_str();
            ofn.lpstrInitialDir = o.defaultPath.empty() ? nullptr : o.defaultPath.c_str();
            ofn.Flags           = OFN_PATHMUSTEXIST | OFN_FILEMUSTEXIST |
                                  OFN_NOCHANGEDIR | OFN_EXPLORER;
            if (multi) ofn.Flags |= OFN_ALLOWMULTISELECT;

            if (!::GetOpenFileNameA(&ofn)) return {};

            if (!multi) return std::string(buffer.data());

            const char* p = buffer.data();
            const std::string first(p);
            p += first.size() + 1;

            if (!*p) {
                if (many) many->push_back(first);
                return first;
            }

            for (; *p; p += std::strlen(p) + 1) {
                const auto full = (fs::path(first) / p).lexically_normal();
                if (many) many->push_back(full.string());
            }
            return many && !many->empty() ? many->front() : std::string();
        }

        std::string runSaveDialog(const Options& o) {
            StaScope sta;

            const auto filter = buildFilter(o.extensions);
            const std::string title = o.title.empty() ? "Save" : o.title;

            std::vector<char> buffer(MAX_PATH, '\0');
            if (!o.suggestedName.empty()) {
                const auto n = std::min<size_t>(o.suggestedName.size(), buffer.size() - 1);
                std::memcpy(buffer.data(), o.suggestedName.data(), n);
            }

            std::string defExt = o.defaultExtension;
            if (defExt.empty() && !o.extensions.empty()) defExt = o.extensions.front();

            OPENFILENAMEA ofn{};
            ofn.lStructSize     = sizeof(ofn);
            ofn.hwndOwner       = nullptr;
            ofn.lpstrFilter     = filter.data();
            ofn.lpstrFile       = buffer.data();
            ofn.nMaxFile        = static_cast<DWORD>(buffer.size());
            ofn.lpstrTitle      = title.c_str();
            ofn.lpstrInitialDir = o.defaultPath.empty() ? nullptr : o.defaultPath.c_str();
            ofn.lpstrDefExt     = defExt.empty() ? nullptr : defExt.c_str();
            ofn.Flags           = OFN_PATHMUSTEXIST | OFN_NOCHANGEDIR |
                                  OFN_EXPLORER | OFN_OVERWRITEPROMPT;

            if (!::GetSaveFileNameA(&ofn)) return {};
            return std::string(buffer.data());
        }

        std::wstring widen(const std::string& s) {
            if (s.empty()) return {};
            const int need = ::MultiByteToWideChar(CP_ACP, 0, s.data(),
                static_cast<int>(s.size()), nullptr, 0);
            if (need <= 0) return {};
            std::wstring out(static_cast<std::size_t>(need), L'\0');
            ::MultiByteToWideChar(CP_ACP, 0, s.data(), static_cast<int>(s.size()),
                out.data(), need);
            return out;
        }

        std::string narrow(const wchar_t* s) {
            if (!s) return {};
            const int need = ::WideCharToMultiByte(CP_ACP, 0, s, -1,
                nullptr, 0, nullptr, nullptr);
            if (need <= 1) return {};
            std::string out(static_cast<std::size_t>(need) - 1, '\0');
            ::WideCharToMultiByte(CP_ACP, 0, s, -1, out.data(), need, nullptr, nullptr);
            return out;
        }

        std::string runFolderDialog(const Options& o) {
            StaScope sta;

            IFileOpenDialog* dlg = nullptr;
            if (FAILED(::CoCreateInstance(CLSID_FileOpenDialog, nullptr, CLSCTX_INPROC_SERVER,
                                          IID_IFileOpenDialog, reinterpret_cast<void**>(&dlg))) || !dlg)
                return {};

            std::string picked;

            DWORD flags = 0;
            if (SUCCEEDED(dlg->GetOptions(&flags)))
                dlg->SetOptions(flags | FOS_PICKFOLDERS | FOS_PATHMUSTEXIST |
                                FOS_FORCEFILESYSTEM | FOS_NOCHANGEDIR);

            if (!o.title.empty()) {
                const auto wide = widen(o.title);
                if (!wide.empty()) dlg->SetTitle(wide.c_str());
            }

            if (!o.defaultPath.empty()) {
                const auto wide = widen(o.defaultPath);
                IShellItem* start = nullptr;
                if (!wide.empty() && SUCCEEDED(::SHCreateItemFromParsingName(
                        wide.c_str(), nullptr, IID_IShellItem,
                        reinterpret_cast<void**>(&start))) && start) {
                    dlg->SetFolder(start);
                    start->Release();
                }
            }

            if (SUCCEEDED(dlg->Show(nullptr))) {
                IShellItem* result = nullptr;
                if (SUCCEEDED(dlg->GetResult(&result)) && result) {
                    PWSTR raw = nullptr;
                    if (SUCCEEDED(result->GetDisplayName(SIGDN_FILESYSPATH, &raw)) && raw) {
                        picked = narrow(raw);
                        ::CoTaskMemFree(raw);
                    }
                    result->Release();
                }
            }

            dlg->Release();
            return picked;
        }

    }

    int rbx_openfiledialog(lua_State* L) {
        const auto o = readOptions(L, 1);

        return vel::yield::halt(L, [o]() -> vel::yield::ResumeFn {
            const auto picked = runOpenDialog(o, false, nullptr);

            return [picked](lua_State* L2) -> int {
                if (picked.empty()) { lua_pushnil(L2); return 1; }
                pushItem(L2, picked, false);
                return 1;
            };
        });
    }

    int rbx_openfilesdialog(lua_State* L) {
        const auto o = readOptions(L, 1);

        return vel::yield::halt(L, [o]() -> vel::yield::ResumeFn {
            auto many = std::make_shared<std::vector<std::string>>();
            runOpenDialog(o, true, many.get());

            return [many](lua_State* L2) -> int {
                if (many->empty()) { lua_pushnil(L2); return 1; }

                lua_createtable(L2, static_cast<int>(many->size()), 0);
                for (std::size_t i = 0; i < many->size(); ++i) {
                    pushItem(L2, (*many)[i], false);
                    lua_rawseti(L2, -2, static_cast<int>(i) + 1);
                }
                return 1;
            };
        });
    }

    int rbx_savefiledialog(lua_State* L) {
        std::size_t n = 0;
        const char* raw = luaL_checklstring(L, 1, &n);
        const std::string content(raw, n);

        const auto o = readOptions(L, 2);

        return vel::yield::halt(L, [o, content]() -> vel::yield::ResumeFn {
            const auto picked = runSaveDialog(o);

            bool wrote = false;
            if (!picked.empty()) {
                std::ofstream out(picked, std::ios::binary | std::ios::trunc);
                if (out) {
                    if (!content.empty())
                        out.write(content.data(), static_cast<std::streamsize>(content.size()));
                    wrote = out.good();
                }
            }

            return [picked, wrote](lua_State* L2) -> int {
                if (picked.empty()) { lua_pushnil(L2); return 1; }
                if (!wrote) luaL_error(L2, "could not write to the selected file");
                pushItem(L2, picked, false);
                return 1;
            };
        });
    }

    int rbx_openfolderdialog(lua_State* L) {
        const auto o = readOptions(L, 1);

        return vel::yield::halt(L, [o]() -> vel::yield::ResumeFn {
            const auto picked = runFolderDialog(o);

            return [picked](lua_State* L2) -> int {
                if (picked.empty()) { lua_pushnil(L2); return 1; }
                pushItem(L2, picked, true);
                return 1;
            };
        });
    }

    void registerFileDialog(lua_State* L) {
        ensureMeta(L);
        RegisterFunction(L, rbx_openfiledialog, "openfiledialog");
        RegisterFunction(L, rbx_openfilesdialog, "openfilesdialog");
        RegisterFunction(L, rbx_savefiledialog, "savefiledialog");
        RegisterFunction(L, rbx_openfolderdialog, "openfolderdialog");
    }

}
