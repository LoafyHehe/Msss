#include "Http.hpp"
#include "Register.hpp"

#include "../../Execution/Yielder.hpp"
#include "../../core/HttpClient.hpp"
#include "../../core/Fingerprint.hpp"
#include "../../core/Utils.hpp"

#include "../../Roblox/Luau/VM/include/lua.h"
#include "../../Roblox/Luau/VM/include/lualib.h"

#include <algorithm>
#include <mutex>
#include <string>
#include <unordered_map>
#include <unordered_set>

namespace vel::modules::http {

    namespace {

        std::unordered_map<std::string, std::string> g_getCache;
        std::mutex                                   g_getCacheMu;

        const std::unordered_set<std::uint32_t>& blockedUrls() {
            static const std::unordered_set<std::uint32_t> s = {
                0x6c1c91a0, 0x2c7bc773, 0x9fb19bb0, 0xf94cbfdc,
                0xf252e8b0, 0x67def8c5, 0x4b0cbaab, 0x59969e59,
                0x678c95f0, 0xea708869, 0x921fefd5, 0xfe5cbf69,
                0x1f3fe49e, 0x29f6a698
            };
            return s;
        }

        bool isBlocked(const std::string& url) {
            const auto& s = blockedUrls();
            return s.find(vel::utils::hashLower(url.c_str())) != s.end();
        }

        void requireHttpScheme(lua_State* L, int argIdx, const std::string& url) {
            if (url.rfind("http://", 0) != 0 && url.rfind("https://", 0) != 0)
                luaL_argerror(L, argIdx, "Invalid protocol specified (expected 'http://' or 'https://')");
        }

        void guardUrl(lua_State* L, int argIdx, const std::string& url) {
            requireHttpScheme(L, argIdx, url);
            if (isBlocked(url))
                luaL_error(L, "'%s' has been blocked from being fetched", url.c_str());
        }

        bool hasHeader(const vel::http::HeaderList& headers, const char* name) {
            const auto want = vel::utils::hashLower(name);
            for (const auto& h : headers)
                if (vel::utils::hashLower(h.first.c_str()) == want) return true;
            return false;
        }

        void addHeader(vel::http::HeaderList& headers, std::string name, std::string value) {
            if (hasHeader(headers, name.c_str())) return;
            headers.emplace_back(std::move(name), std::move(value));
        }

        void setHeader(vel::http::HeaderList& headers, std::string name, std::string value) {
            const auto want = vel::utils::hashLower(name.c_str());

            headers.erase(
                std::remove_if(headers.begin(), headers.end(),
                    [want](const std::pair<std::string, std::string>& h) {
                        return vel::utils::hashLower(h.first.c_str()) == want;
                    }),
                headers.end());

            headers.emplace_back(std::move(name), std::move(value));
        }

        void addDefaultHeaders(lua_State* L, vel::http::HeaderList& headers) {
            const std::string jobId = vel::utils::jobId(L);
            const std::string& guid = vel::utils::hwid();

            std::string sessionId;
            sessionId.reserve(jobId.size() * 2 + 32);
            sessionId += "{\"GameId\":\"";
            sessionId += jobId;
            sessionId += "\",\"PlaceId\":\"";
            sessionId += jobId;
            sessionId += "\"}";

            addHeader(headers, "User-Agent", "Roblox/WinInet");//vel::utils::kExploitName + "/" + vel::utils::kExploitVersion);
            addHeader(headers, "Roblox-Session-Id", std::move(sessionId));
            addHeader(headers, "Roblox-Place-Id", jobId);
            addHeader(headers, "Roblox-Game-Id", jobId);
            addHeader(headers, "Accept", "*/*");

            setHeader(headers, "ExploitIdentifier", vel::utils::kExploitName);
            setHeader(headers, "Exploit-Guid", guid);
            setHeader(headers, vel::utils::kExploitName + "-Fingerprint", guid);
        }

        int pushError(lua_State* L, const vel::http::Response& r) {
            if (!r.ok)
                luaL_error(L, "Http request failed: %s", r.error.c_str());
            return 0;
        }

    }

    int rbx_httpget(lua_State* L) {
        const int urlIdx = lua_isstring(L, 1) && !lua_isuserdata(L, 1) ? 1 : 2;

        std::size_t len = 0;
        const char* raw = luaL_checklstring(L, urlIdx, &len);
        const std::string url(raw, len);

        const bool shouldCache = lua_isboolean(L, urlIdx + 1)
            ? lua_toboolean(L, urlIdx + 1) != 0 : false;

        guardUrl(L, urlIdx, url);

        {
            std::lock_guard<std::mutex> lock(g_getCacheMu);
            auto it = g_getCache.find(url);
            if (it != g_getCache.end()) {
                lua_pushlstring(L, it->second.data(), it->second.size());
                return 1;
            }
        }

        vel::http::Request req;
        req.method = "GET";
        req.url = url;
        addDefaultHeaders(L, req.headers);

        return vel::yield::halt(L, [req, url, shouldCache]() -> vel::yield::ResumeFn {
            const auto res = vel::http::perform(req);

            return [res, url, shouldCache](lua_State* L) -> int {
                pushError(L, res);

                if (res.statusCode != 200)
                    luaL_error(L, "Http Error %d - %s", res.statusCode, res.statusMessage.c_str());

                if (shouldCache) {
                    std::lock_guard<std::mutex> lock(g_getCacheMu);
                    g_getCache[url] = res.body;
                }

                lua_pushlstring(L, res.body.data(), res.body.size());
                return 1;
            };
        });
    }

    int rbx_httppost(lua_State* L) {
        const int urlIdx = lua_isstring(L, 1) && !lua_isuserdata(L, 1) ? 1 : 2;

        std::size_t urlLen = 0;
        const char* rawUrl = luaL_checklstring(L, urlIdx, &urlLen);
        const std::string url(rawUrl, urlLen);

        guardUrl(L, urlIdx, url);

        std::size_t bodyLen = 0;
        const char* rawBody = luaL_optlstring(L, urlIdx + 1, "", &bodyLen);

        vel::http::Request req;
        req.method = "POST";
        req.url = url;
        req.body.assign(rawBody, bodyLen);

        if (lua_isstring(L, urlIdx + 2))
            req.headers.emplace_back("Content-Type", lua_tostring(L, urlIdx + 2));

        addDefaultHeaders(L, req.headers);

        return vel::yield::halt(L, [req]() -> vel::yield::ResumeFn {
            const auto res = vel::http::perform(req);

            return [res, req](lua_State* L) -> int {
                pushError(L, res);

                if (res.statusCode != 200)
                    luaL_error(L, "Http Error %d - %s", res.statusCode, res.statusMessage.c_str());

                lua_pushlstring(L, res.body.data(), res.body.size());
                return 1;
            };
        });
    }

    int rbx_request(lua_State* L) {
        luaL_checktype(L, 1, LUA_TTABLE);

        lua_getfield(L, 1, "Url");
        if (lua_type(L, -1) != LUA_TSTRING)
            luaL_error(L, "Invalid or no 'Url' field specified in request table");

        std::size_t urlLen = 0;
        const char* rawUrl = luaL_checklstring(L, -1, &urlLen);
        const std::string url(rawUrl, urlLen);
        lua_pop(L, 1);

        guardUrl(L, 1, url);

        std::string method = "GET";
        lua_getfield(L, 1, "Method");
        if (lua_type(L, -1) == LUA_TSTRING) {
            method = lua_tostring(L, -1);
            std::transform(method.begin(), method.end(), method.begin(),
                [](unsigned char c) { return static_cast<char>(std::toupper(c)); });
        }
        lua_pop(L, 1);

        static const std::unordered_set<std::string> kMethods = {
            "GET", "HEAD", "POST", "PUT", "DELETE", "OPTIONS", "PATCH"
        };
        if (kMethods.find(method) == kMethods.end())
            luaL_error(L, "Request type '%s' is not a valid http request type.", method.c_str());

        vel::http::Request req;
        req.method = method;
        req.url = url;

        lua_getfield(L, 1, "Headers");
        if (lua_type(L, -1) == LUA_TTABLE) {
            lua_pushnil(L);
            while (lua_next(L, -2) != 0) {
                if (lua_type(L, -2) == LUA_TSTRING && lua_type(L, -1) == LUA_TSTRING)
                    req.headers.emplace_back(lua_tostring(L, -2), lua_tostring(L, -1));
                lua_pop(L, 1);
            }
        }
        lua_pop(L, 1);

        std::string cookieBlob;
        lua_getfield(L, 1, "Cookies");
        if (lua_type(L, -1) == LUA_TTABLE) {
            lua_pushnil(L);
            while (lua_next(L, -2) != 0) {
                if (lua_type(L, -2) == LUA_TSTRING && lua_type(L, -1) == LUA_TSTRING) {
                    cookieBlob += lua_tostring(L, -2);
                    cookieBlob += '=';
                    cookieBlob += lua_tostring(L, -1);
                    cookieBlob += "; ";
                }
                lua_pop(L, 1);
            }
        }
        lua_pop(L, 1);

        if (!cookieBlob.empty())
            req.headers.emplace_back("Cookie", cookieBlob);

        lua_getfield(L, 1, "Body");
        if (lua_type(L, -1) == LUA_TSTRING) {
            std::size_t n = 0;
            const char* b = luaL_checklstring(L, -1, &n);
            req.body.assign(b, n);
        }
        lua_pop(L, 1);

        addDefaultHeaders(L, req.headers);

        return vel::yield::halt(L, [req]() -> vel::yield::ResumeFn {
            const auto res = vel::http::perform(req);

            return [res, req](lua_State* L) -> int {
                pushError(L, res);

                lua_createtable(L, 0, 5);

                lua_pushlstring(L, res.body.data(), res.body.size());
                lua_setfield(L, -2, "Body");

                lua_pushboolean(L, res.statusCode >= 200 && res.statusCode < 300);
                lua_setfield(L, -2, "Success");

                lua_pushinteger(L, res.statusCode);
                lua_setfield(L, -2, "StatusCode");

                lua_pushlstring(L, res.statusMessage.data(), res.statusMessage.size());
                lua_setfield(L, -2, "StatusMessage");

                lua_createtable(L, 0, static_cast<int>(res.headers.size()));
                for (const auto& h : res.headers) {
                    lua_pushlstring(L, h.second.data(), h.second.size());
                    lua_setfield(L, -2, h.first.c_str());
                }
                lua_setfield(L, -2, "Headers");

                return 1;
            };
        });
    }

    int rbx_getobjects(lua_State* L) {
        const int urlIdx = (lua_type(L, 1) == LUA_TSTRING) ? 1 : 2;

        std::size_t len = 0;
        const char* raw = luaL_checklstring(L, urlIdx, &len);
        const std::string assetUrl(raw, len);

        lua_rawcheckstack(L, 5);

        lua_getglobal(L, "game");
        lua_getfield(L, -1, "GetService");
        lua_pushvalue(L, -2);
        lua_pushstring(L, "InsertService");

        if (lua_pcall(L, 2, 1, 0) != LUA_OK)
            luaL_error(L, "GetService(\"InsertService\") failed: %s", luaL_optstring(L, -1, "?"));

        lua_getfield(L, -1, "LoadLocalAsset");
        lua_pushvalue(L, -2);
        lua_pushlstring(L, assetUrl.data(), assetUrl.size());

        if (lua_pcall(L, 2, 1, 0) != LUA_OK)
            luaL_error(L, "LoadLocalAsset failed: %s", luaL_optstring(L, -1, "?"));

        if (lua_type(L, -1) != LUA_TUSERDATA) {
            const char* err = luaL_optstring(L, -1, "LoadLocalAsset returned no asset");
            luaL_error(L, "%s", err);
        }

        lua_createtable(L, 1, 0);
        lua_pushvalue(L, -2);
        lua_rawseti(L, -2, 1);
        return 1;
    }

    void registerHttp(lua_State* L) {
        {
            std::lock_guard<std::mutex> lock(g_getCacheMu);
            g_getCache.clear();
        }

        (void)vel::utils::hwid();

        RegisterFunction(L, rbx_httpget,  "httpget");
        RegisterFunction(L, rbx_httpget,  "HttpGet");
        RegisterFunction(L, rbx_httpget,  "HttpGetAsync");
        RegisterFunction(L, rbx_httppost, "httppost");
        RegisterFunction(L, rbx_httppost, "HttpPost");

        RegisterFunction(L, rbx_request, "request");
        RegisterFunction(L, rbx_request, "http_request");

        RegisterFunction(L, rbx_getobjects, "getobjects");

        lua_newtable(L);
        RegisterFunctionInTable(L, rbx_request, "request");
        lua_setglobal(L, "http");
    }

}
