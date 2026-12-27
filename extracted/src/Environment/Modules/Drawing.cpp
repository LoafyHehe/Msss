#include "Drawing.hpp"
#include "Register.hpp"

#include "../../core/Utils.hpp"
#include "../../core/crypto/base64.h"
#include "../../Roblox/Render/Overlay.hpp"

#include "../../Roblox/Luau/VM/include/lua.h"
#include "../../Roblox/Luau/VM/include/lualib.h"

#include <imgui/imgui.h>

#include <algorithm>
#include <cfloat>
#include <cstdint>
#include <functional>
#include <memory>
#include <new>
#include <cstring>
#include <mutex>
#include <sstream>
#include <string>
#include <unordered_map>
#include <vector>

#include <d3d11.h>

#define STB_IMAGE_IMPLEMENTATION
#define STBI_NO_STDIO
#include <stb/stb_image.h>

namespace vel::modules::drawing {

    namespace {

        constexpr const char* kMeta = "vel.drawing.object";

        enum class Kind { None, Line, Circle, Square, Triangle, Quad, Text, Image };

        struct Vec2 { float x = 0.0f, y = 0.0f; };
        struct Col3 { float r = 1.0f, g = 1.0f, b = 1.0f; };

        struct DrawObject {
            Kind  kind = Kind::None;
            bool  visible = false;
            int   zIndex = 0;
            float transparency = 1.0f;
            Col3  color{};

            Vec2  a{}, b{}, c{}, d{};
            Vec2  size{};
            float thickness = 1.0f;
            float radius = 1.0f;
            int   sides = 12;
            bool  filled = false;

            std::string text;
            int   font = 0;
            float fontSize = 14.0f;
            bool  outline = false;
            Col3  outlineColor{ 0.0f, 0.0f, 0.0f };
            bool  center = false;
            Vec2  textBounds{};

            std::string data;
            float rounding = 0.0f;

            ID3D11ShaderResourceView* texture = nullptr;
            int         texW = 0, texH = 0;
            std::size_t dataHash = 0;
            bool        loadFailed = false;

            void releaseTexture();
        };

        struct DrawHandle { std::uint64_t id = 0; };

        std::mutex    g_mu;
        std::uint64_t g_nextId = 1;
        std::unordered_map<std::uint64_t, std::unique_ptr<DrawObject>> g_objects;

        std::vector<ID3D11ShaderResourceView*> g_retired;

        void DrawObject::releaseTexture() {
            if (texture) { g_retired.push_back(texture); texture = nullptr; }
            texW = texH = 0;
            dataHash = 0;
            loadFailed = false;
        }

        void reapRetired() {
            for (auto* srv : g_retired) if (srv) srv->Release();
            g_retired.clear();
        }

        DrawObject* lookup(std::uint64_t id) {
            std::lock_guard<std::mutex> lk(g_mu);
            const auto it = g_objects.find(id);
            return it == g_objects.end() ? nullptr : it->second.get();
        }

        void pushVector2(lua_State* L, float x, float y) {
            lua_getglobal(L, "Vector2");
            if (!lua_istable(L, -1)) { lua_pop(L, 1); lua_pushnil(L); return; }

            lua_getfield(L, -1, "new");
            lua_remove(L, -2);
            lua_pushnumber(L, x);
            lua_pushnumber(L, y);
            if (lua_pcall(L, 2, 1, 0) != LUA_OK) { lua_pop(L, 1); lua_pushnil(L); }
        }

        void pushColor3(lua_State* L, float r, float g, float b) {
            lua_getglobal(L, "Color3");
            if (!lua_istable(L, -1)) { lua_pop(L, 1); lua_pushnil(L); return; }

            lua_getfield(L, -1, "new");
            lua_remove(L, -2);
            lua_pushnumber(L, r);
            lua_pushnumber(L, g);
            lua_pushnumber(L, b);
            if (lua_pcall(L, 3, 1, 0) != LUA_OK) { lua_pop(L, 1); lua_pushnil(L); }
        }

        float fieldNumber(lua_State* L, int idx, const char* key) {
            lua_getfield(L, idx, key);
            const float v = static_cast<float>(lua_tonumber(L, -1));
            lua_pop(L, 1);
            return v;
        }

        Vec2 toVector2(lua_State* L, int idx) {
            if (lua_isvector(L, idx)) {
                const float* v = lua_tovector(L, idx);
                return { v[0], v[1] };
            }
            if (!lua_istable(L, idx) && !lua_isuserdata(L, idx)) return {};
            return { fieldNumber(L, idx, "X"), fieldNumber(L, idx, "Y") };
        }

        Col3 toColor3(lua_State* L, int idx) {
            if (!lua_istable(L, idx) && !lua_isuserdata(L, idx)) return {};
            return { fieldNumber(L, idx, "R"),
                     fieldNumber(L, idx, "G"),
                     fieldNumber(L, idx, "B") };
        }

        bool uploadTexture(const unsigned char* bytes, int len, ID3D11Device* dev,
                           ID3D11ShaderResourceView** out, int* w, int* h) {
            int channels = 0;
            unsigned char* pixels = stbi_load_from_memory(bytes, len, w, h, &channels, 4);
            if (!pixels) return false;

            D3D11_TEXTURE2D_DESC desc{};
            desc.Width = *w;
            desc.Height = *h;
            desc.MipLevels = 1;
            desc.ArraySize = 1;
            desc.Format = DXGI_FORMAT_R8G8B8A8_UNORM;
            desc.SampleDesc.Count = 1;
            desc.Usage = D3D11_USAGE_DEFAULT;
            desc.BindFlags = D3D11_BIND_SHADER_RESOURCE;

            D3D11_SUBRESOURCE_DATA sub{};
            sub.pSysMem = pixels;
            sub.SysMemPitch = *w * 4;

            ID3D11Texture2D* tex = nullptr;
            const bool madeTex = SUCCEEDED(dev->CreateTexture2D(&desc, &sub, &tex)) && tex;
            stbi_image_free(pixels);
            if (!madeTex) return false;

            D3D11_SHADER_RESOURCE_VIEW_DESC srv{};
            srv.Format = desc.Format;
            srv.ViewDimension = D3D11_SRV_DIMENSION_TEXTURE2D;
            srv.Texture2D.MipLevels = 1;

            const bool ok = SUCCEEDED(dev->CreateShaderResourceView(tex, &srv, out));
            tex->Release();
            return ok;
        }

        void drawText(ImDrawList* dl, ImFont* font, DrawObject* o,
                      ImU32 col, ImU32 outlineCol) {
            std::istringstream lines(o->text);
            std::string line;

            float maxW = 0.0f, totalH = 0.0f;
            int i = 0;

            while (std::getline(lines, line)) {
                const ImVec2 sz = font->CalcTextSizeA(o->fontSize, FLT_MAX, 0.0f, line.c_str());
                maxW = (std::max)(maxW, sz.x);

                const float y = o->a.y + sz.y * static_cast<float>(i);
                const float x = o->center ? o->a.x - sz.x * 0.5f : o->a.x;

                if (o->outline) {
                    dl->AddText(font, o->fontSize, ImVec2(x + 1, y + 1), outlineCol, line.c_str());
                    dl->AddText(font, o->fontSize, ImVec2(x - 1, y - 1), outlineCol, line.c_str());
                    dl->AddText(font, o->fontSize, ImVec2(x + 1, y - 1), outlineCol, line.c_str());
                    dl->AddText(font, o->fontSize, ImVec2(x - 1, y + 1), outlineCol, line.c_str());
                }
                dl->AddText(font, o->fontSize, ImVec2(x, y), col, line.c_str());

                totalH += sz.y;
                ++i;
            }

            o->textBounds = { maxW, totalH };
        }

        void drawImage(ImDrawList* dl, DrawObject* o, ImU32 col) {
            if (o->data.empty()) return;

            auto* dev = static_cast<ID3D11Device*>(vel::rbx::render::device());
            if (!dev) return;

            const std::size_t hash = std::hash<std::string>{}(o->data);
            if (hash != o->dataHash) {
                o->releaseTexture();
                o->dataHash = hash;

                ID3D11ShaderResourceView* srv = nullptr;
                int w = 0, h = 0;

                bool ok = uploadTexture(
                    reinterpret_cast<const unsigned char*>(o->data.data()),
                    static_cast<int>(o->data.size()), dev, &srv, &w, &h);

                if (!ok) {
                    try {
                        const std::string decoded =
                            base64::from_base64(std::string_view(o->data));
                        if (!decoded.empty())
                            ok = uploadTexture(
                                reinterpret_cast<const unsigned char*>(decoded.data()),
                                static_cast<int>(decoded.size()), dev, &srv, &w, &h);
                    }
                    catch (...) {}
                }

                if (ok) { o->texture = srv; o->texW = w; o->texH = h; }
                else    { o->loadFailed = true; }
            }

            if (o->loadFailed || !o->texture) return;

            const float w = o->size.x > 0.0f ? o->size.x : static_cast<float>(o->texW);
            const float h = o->size.y > 0.0f ? o->size.y : static_cast<float>(o->texH);

            const ImVec2 pMin(o->a.x, o->a.y);
            const ImVec2 pMax(pMin.x + w, pMin.y + h);
            const auto   tex = reinterpret_cast<ImTextureID>(o->texture);

            if (o->rounding > 0.0f)
                dl->AddImageRounded(tex, pMin, pMax, ImVec2(0, 0), ImVec2(1, 1),
                                    col, o->rounding, ImDrawFlags_RoundCornersAll);
            else
                dl->AddImage(tex, pMin, pMax, ImVec2(0, 0), ImVec2(1, 1), col);
        }

        ImFont* fontFor(int id) {
            using namespace vel::rbx::render;
            switch (id) {
            case 0:  return fonts::ui ? fonts::ui : fonts::system;
            case 2:  return fonts::plex ? fonts::plex : fonts::system;
            case 3:  return fonts::monospace ? fonts::monospace : fonts::system;
            default: return fonts::system;
            }
        }

        void renderAll() {
            std::lock_guard<std::mutex> lk(g_mu);

            reapRetired();

            if (g_objects.empty()) return;

            ImDrawList* dl = ImGui::GetBackgroundDrawList();

            std::vector<DrawObject*> order;
            order.reserve(g_objects.size());
            for (auto& kv : g_objects) order.push_back(kv.second.get());
            std::stable_sort(order.begin(), order.end(),
                [](const DrawObject* x, const DrawObject* y) {
                    return x->zIndex < y->zIndex;
                });

            for (DrawObject* o : order) {
                if (!o || !o->visible) continue;

                const ImU32 col = ImGui::GetColorU32(
                    ImVec4(o->color.r, o->color.g, o->color.b, o->transparency));

                switch (o->kind) {
                case Kind::Line:
                    dl->AddLine(ImVec2(o->a.x, o->a.y), ImVec2(o->b.x, o->b.y),
                                col, o->thickness);
                    break;

                case Kind::Circle:
                    if (o->filled)
                        dl->AddCircleFilled(ImVec2(o->a.x, o->a.y), o->radius, col, o->sides);
                    else
                        dl->AddCircle(ImVec2(o->a.x, o->a.y), o->radius, col, o->sides,
                                      o->thickness);
                    break;

                case Kind::Square: {
                    const ImVec2 p0(o->a.x, o->a.y);
                    const ImVec2 p1(p0.x + o->size.x, p0.y + o->size.y);
                    if (o->filled) dl->AddRectFilled(p0, p1, col, 0.0f);
                    else           dl->AddRect(p0, p1, col, 0.0f, 0, o->thickness);
                    break;
                }

                case Kind::Triangle: {
                    const ImVec2 p0(o->a.x, o->a.y), p1(o->b.x, o->b.y), p2(o->c.x, o->c.y);
                    if (o->filled) dl->AddTriangleFilled(p0, p1, p2, col);
                    else           dl->AddTriangle(p0, p1, p2, col, o->thickness);
                    break;
                }

                case Kind::Quad: {
                    const ImVec2 p0(o->a.x, o->a.y), p1(o->b.x, o->b.y);
                    const ImVec2 p2(o->c.x, o->c.y), p3(o->d.x, o->d.y);
                    if (o->filled) dl->AddQuadFilled(p0, p1, p2, p3, col);
                    else           dl->AddQuad(p0, p1, p2, p3, col, o->thickness);
                    break;
                }

                case Kind::Text: {
                    ImFont* f = fontFor(o->font);
                    if (!f) break;
                    const ImU32 oc = ImGui::GetColorU32(ImVec4(
                        o->outlineColor.r, o->outlineColor.g, o->outlineColor.b,
                        o->transparency));
                    drawText(dl, f, o, col, oc);
                    break;
                }

                case Kind::Image:
                    drawImage(dl, o, col);
                    break;

                default:
                    break;
                }
            }
        }

        DrawObject* self(lua_State* L) {
            auto* h = static_cast<DrawHandle*>(luaL_checkudata(L, 1, kMeta));
            DrawObject* o = lookup(h->id);
            if (!o) luaL_error(L, "drawing object has been destroyed");
            return o;
        }

        int obj_remove(lua_State* L) {
            auto* h = static_cast<DrawHandle*>(luaL_checkudata(L, 1, kMeta));

            std::unique_ptr<DrawObject> gone;
            {
                std::lock_guard<std::mutex> lk(g_mu);
                const auto it = g_objects.find(h->id);
                if (it == g_objects.end()) return 0;
                it->second->releaseTexture();
                gone = std::move(it->second);
                g_objects.erase(it);
            }
            return 0;
        }

        DrawObject* asDrawObject(lua_State* L, int idx) {
            if (lua_type(L, idx) != LUA_TUSERDATA) return nullptr;
            if (!lua_getmetatable(L, idx)) return nullptr;

            luaL_getmetatable(L, kMeta);
            const bool ours = lua_rawequal(L, -1, -2) != 0;
            lua_pop(L, 2);
            if (!ours) return nullptr;

            auto* h = static_cast<DrawHandle*>(lua_touserdata(L, idx));
            return lookup(h->id);
        }

        int obj_index(lua_State* L) {
            const char* key = luaL_checkstring(L, 2);

            if (vel::utils::hashLower(key) == vel::utils::hashLower("__object_exists")) {
                auto* h = static_cast<DrawHandle*>(luaL_checkudata(L, 1, kMeta));
                lua_pushboolean(L, lookup(h->id) != nullptr);
                return 1;
            }

            DrawObject* o = self(L);

            switch (vel::utils::hashLower(key)) {
            case vel::utils::hashLower("remove"):
            case vel::utils::hashLower("destroy"):
                lua_pushcclosure(L, obj_remove, nullptr, 0);
                return 1;

            case vel::utils::hashLower("visible"):      lua_pushboolean(L, o->visible); return 1;
            case vel::utils::hashLower("zindex"):       lua_pushnumber(L, o->zIndex); return 1;
            case vel::utils::hashLower("transparency"): lua_pushnumber(L, o->transparency); return 1;
            case vel::utils::hashLower("color"):        pushColor3(L, o->color.r, o->color.g, o->color.b); return 1;
            default: break;
            }

            const auto h = vel::utils::hashLower(key);

            if (o->kind == Kind::Line) {
                if (h == vel::utils::hashLower("from"))      { pushVector2(L, o->a.x, o->a.y); return 1; }
                if (h == vel::utils::hashLower("to"))        { pushVector2(L, o->b.x, o->b.y); return 1; }
                if (h == vel::utils::hashLower("thickness")) { lua_pushnumber(L, o->thickness); return 1; }
            }
            else if (o->kind == Kind::Circle) {
                if (h == vel::utils::hashLower("position"))      { pushVector2(L, o->a.x, o->a.y); return 1; }
                if (h == vel::utils::hashLower("radius"))        { lua_pushnumber(L, o->radius); return 1; }
                if (h == vel::utils::hashLower("numberofsides") ||
                    h == vel::utils::hashLower("numsides") ||
                    h == vel::utils::hashLower("numofsides"))    { lua_pushnumber(L, o->sides); return 1; }
                if (h == vel::utils::hashLower("filled"))        { lua_pushboolean(L, o->filled); return 1; }
                if (h == vel::utils::hashLower("thickness"))     { lua_pushnumber(L, o->thickness); return 1; }
            }
            else if (o->kind == Kind::Square) {
                if (h == vel::utils::hashLower("position"))  { pushVector2(L, o->a.x, o->a.y); return 1; }
                if (h == vel::utils::hashLower("size"))      { pushVector2(L, o->size.x, o->size.y); return 1; }
                if (h == vel::utils::hashLower("filled"))    { lua_pushboolean(L, o->filled); return 1; }
                if (h == vel::utils::hashLower("thickness")) { lua_pushnumber(L, o->thickness); return 1; }
            }
            else if (o->kind == Kind::Triangle || o->kind == Kind::Quad) {
                if (h == vel::utils::hashLower("pointa"))    { pushVector2(L, o->a.x, o->a.y); return 1; }
                if (h == vel::utils::hashLower("pointb"))    { pushVector2(L, o->b.x, o->b.y); return 1; }
                if (h == vel::utils::hashLower("pointc"))    { pushVector2(L, o->c.x, o->c.y); return 1; }
                if (o->kind == Kind::Quad &&
                    h == vel::utils::hashLower("pointd"))    { pushVector2(L, o->d.x, o->d.y); return 1; }
                if (h == vel::utils::hashLower("filled"))    { lua_pushboolean(L, o->filled); return 1; }
                if (h == vel::utils::hashLower("thickness")) { lua_pushnumber(L, o->thickness); return 1; }
            }
            else if (o->kind == Kind::Text) {
                if (h == vel::utils::hashLower("text"))         { lua_pushlstring(L, o->text.data(), o->text.size()); return 1; }
                if (h == vel::utils::hashLower("font"))         { lua_pushnumber(L, o->font); return 1; }
                if (h == vel::utils::hashLower("fontsize") ||
                    h == vel::utils::hashLower("size"))         { lua_pushnumber(L, o->fontSize); return 1; }
                if (h == vel::utils::hashLower("position"))     { pushVector2(L, o->a.x, o->a.y); return 1; }
                if (h == vel::utils::hashLower("outline"))      { lua_pushboolean(L, o->outline); return 1; }
                if (h == vel::utils::hashLower("outlinecolor")) { pushColor3(L, o->outlineColor.r, o->outlineColor.g, o->outlineColor.b); return 1; }
                if (h == vel::utils::hashLower("center"))       { lua_pushboolean(L, o->center); return 1; }
                if (h == vel::utils::hashLower("textbounds"))   { pushVector2(L, o->textBounds.x, o->textBounds.y); return 1; }
            }
            else if (o->kind == Kind::Image) {
                if (h == vel::utils::hashLower("data"))     { lua_pushlstring(L, o->data.data(), o->data.size()); return 1; }
                if (h == vel::utils::hashLower("size"))     { pushVector2(L, o->size.x, o->size.y); return 1; }
                if (h == vel::utils::hashLower("position")) { pushVector2(L, o->a.x, o->a.y); return 1; }
                if (h == vel::utils::hashLower("rounding")) { lua_pushnumber(L, o->rounding); return 1; }
                if (h == vel::utils::hashLower("loaded"))   { lua_pushboolean(L, o->texture != nullptr && !o->loadFailed); return 1; }
            }

            lua_pushnil(L);
            return 1;
        }

        int obj_newindex(lua_State* L) {
            DrawObject* o = self(L);
            const char* key = luaL_checkstring(L, 2);
            luaL_checkany(L, 3);

            const auto h = vel::utils::hashLower(key);
            std::lock_guard<std::mutex> lk(g_mu);

            if (h == vel::utils::hashLower("visible"))      { o->visible = lua_toboolean(L, 3) != 0; return 0; }
            if (h == vel::utils::hashLower("zindex"))       { o->zIndex = static_cast<int>(luaL_checknumber(L, 3)); return 0; }
            if (h == vel::utils::hashLower("transparency")) { o->transparency = static_cast<float>(luaL_checknumber(L, 3)); return 0; }
            if (h == vel::utils::hashLower("color"))        { o->color = toColor3(L, 3); return 0; }

            if (o->kind == Kind::Line) {
                if (h == vel::utils::hashLower("from"))      { o->a = toVector2(L, 3); return 0; }
                if (h == vel::utils::hashLower("to"))        { o->b = toVector2(L, 3); return 0; }
                if (h == vel::utils::hashLower("thickness")) { o->thickness = static_cast<float>(luaL_checknumber(L, 3)); return 0; }
            }
            else if (o->kind == Kind::Circle) {
                if (h == vel::utils::hashLower("position"))      { o->a = toVector2(L, 3); return 0; }
                if (h == vel::utils::hashLower("radius"))        { o->radius = static_cast<float>(luaL_checknumber(L, 3)); return 0; }
                if (h == vel::utils::hashLower("numberofsides") ||
                    h == vel::utils::hashLower("numsides") ||
                    h == vel::utils::hashLower("numofsides"))    { o->sides = static_cast<int>(luaL_checknumber(L, 3)); return 0; }
                if (h == vel::utils::hashLower("filled"))        { o->filled = lua_toboolean(L, 3) != 0; return 0; }
                if (h == vel::utils::hashLower("thickness"))     { o->thickness = static_cast<float>(luaL_checknumber(L, 3)); return 0; }
            }
            else if (o->kind == Kind::Square) {
                if (h == vel::utils::hashLower("position"))  { o->a = toVector2(L, 3); return 0; }
                if (h == vel::utils::hashLower("size"))      { o->size = toVector2(L, 3); return 0; }
                if (h == vel::utils::hashLower("filled"))    { o->filled = lua_toboolean(L, 3) != 0; return 0; }
                if (h == vel::utils::hashLower("thickness")) { o->thickness = static_cast<float>(luaL_checknumber(L, 3)); return 0; }
            }
            else if (o->kind == Kind::Triangle || o->kind == Kind::Quad) {
                if (h == vel::utils::hashLower("pointa"))    { o->a = toVector2(L, 3); return 0; }
                if (h == vel::utils::hashLower("pointb"))    { o->b = toVector2(L, 3); return 0; }
                if (h == vel::utils::hashLower("pointc"))    { o->c = toVector2(L, 3); return 0; }
                if (o->kind == Kind::Quad &&
                    h == vel::utils::hashLower("pointd"))    { o->d = toVector2(L, 3); return 0; }
                if (h == vel::utils::hashLower("filled"))    { o->filled = lua_toboolean(L, 3) != 0; return 0; }
                if (h == vel::utils::hashLower("thickness")) { o->thickness = static_cast<float>(luaL_checknumber(L, 3)); return 0; }
            }
            else if (o->kind == Kind::Text) {
                if (h == vel::utils::hashLower("text")) {
                    std::size_t n = 0;
                    const char* s = luaL_checklstring(L, 3, &n);
                    o->text.assign(s, n);
                    return 0;
                }
                if (h == vel::utils::hashLower("font"))         { o->font = static_cast<int>(luaL_checknumber(L, 3)); return 0; }
                if (h == vel::utils::hashLower("fontsize") ||
                    h == vel::utils::hashLower("size"))         { o->fontSize = static_cast<float>(luaL_checknumber(L, 3)); return 0; }
                if (h == vel::utils::hashLower("position"))     { o->a = toVector2(L, 3); return 0; }
                if (h == vel::utils::hashLower("outline"))      { o->outline = lua_toboolean(L, 3) != 0; return 0; }
                if (h == vel::utils::hashLower("outlinecolor")) { o->outlineColor = toColor3(L, 3); return 0; }
                if (h == vel::utils::hashLower("center"))       { o->center = lua_toboolean(L, 3) != 0; return 0; }
            }
            else if (o->kind == Kind::Image) {
                if (h == vel::utils::hashLower("data")) {
                    std::size_t n = 0;
                    const char* s = luaL_checklstring(L, 3, &n);
                    o->data.assign(s, n);
                    return 0;
                }
                if (h == vel::utils::hashLower("size"))     { o->size = toVector2(L, 3); return 0; }
                if (h == vel::utils::hashLower("position")) { o->a = toVector2(L, 3); return 0; }
                if (h == vel::utils::hashLower("rounding")) { o->rounding = static_cast<float>(luaL_checknumber(L, 3)); return 0; }
            }

            return 0;
        }

        void ensureMeta(lua_State* L) {
            if (luaL_newmetatable(L, kMeta)) {
                RegisterFunctionInTable(L, obj_index,    "__index");
                RegisterFunctionInTable(L, obj_newindex, "__newindex");
                lua_pushstring(L, "Drawing");
                lua_setfield(L, -2, "__type");
                lua_pushboolean(L, 0);
                lua_setfield(L, -2, "__metatable");
            }
            lua_pop(L, 1);
        }

        Kind kindFromName(const char* s) {
            switch (vel::utils::hashLower(s)) {
            case vel::utils::hashLower("line"):     return Kind::Line;
            case vel::utils::hashLower("circle"):   return Kind::Circle;
            case vel::utils::hashLower("square"):   return Kind::Square;
            case vel::utils::hashLower("triangle"): return Kind::Triangle;
            case vel::utils::hashLower("quad"):     return Kind::Quad;
            case vel::utils::hashLower("text"):     return Kind::Text;
            case vel::utils::hashLower("image"):    return Kind::Image;
            default:                                return Kind::None;
            }
        }

        int drawing_new(lua_State* L) {
            const char* what = luaL_checkstring(L, 1);
            const Kind kind = kindFromName(what);
            if (kind == Kind::None)
                luaL_argerror(L, 1, "invalid drawing type");

            ensureMeta(L);

            auto obj = std::make_unique<DrawObject>();
            obj->kind = kind;
            if (kind == Kind::Square || kind == Kind::Triangle || kind == Kind::Quad)
                obj->thickness = 0.0f;

            auto* h = static_cast<DrawHandle*>(
                lua_newuserdatadtor(L, sizeof(DrawHandle), nullptr));
            new (h) DrawHandle();

            luaL_getmetatable(L, kMeta);
            lua_setmetatable(L, -2);

            {
                std::lock_guard<std::mutex> lk(g_mu);
                h->id = g_nextId++;
                g_objects[h->id] = std::move(obj);
            }
            return 1;
        }

        int drawing_clearcache(lua_State*) {
            std::unordered_map<std::uint64_t, std::unique_ptr<DrawObject>> doomed;
            {
                std::lock_guard<std::mutex> lk(g_mu);
                for (auto& kv : g_objects) kv.second->releaseTexture();
                doomed.swap(g_objects);
            }
            return 0;
        }

        int drawing_isrenderobj(lua_State* L) {
            if (lua_type(L, 1) != LUA_TUSERDATA) { lua_pushboolean(L, false); return 1; }

            DrawObject* o = asDrawObject(L, 1);
            lua_pushboolean(L, o != nullptr);
            return 1;
        }

        int drawing_getrenderproperty(lua_State* L) {
            luaL_checktype(L, 1, LUA_TUSERDATA);
            luaL_checktype(L, 2, LUA_TSTRING);
            return obj_index(L);
        }

        int drawing_setrenderproperty(lua_State* L) {
            luaL_checktype(L, 1, LUA_TUSERDATA);
            luaL_checktype(L, 2, LUA_TSTRING);
            luaL_checkany(L, 3);
            return obj_newindex(L);
        }

    }

    void resetDrawing() noexcept {
        std::unordered_map<std::uint64_t, std::unique_ptr<DrawObject>> doomed;
        {
            std::lock_guard<std::mutex> lk(g_mu);
            if (!vel::rbx::render::ready()) reapRetired();
            for (auto& kv : g_objects) kv.second->releaseTexture();
            doomed.swap(g_objects);
        }
    }

    void registerDrawing(lua_State* L) {
        ensureMeta(L);

        vel::rbx::render::setDrawCallback(&renderAll);

        lua_createtable(L, 0, 2);

        RegisterFunctionInTable(L, drawing_new, "new");

        lua_createtable(L, 0, 4);
        lua_pushinteger(L, 0); lua_setfield(L, -2, "UI");
        lua_pushinteger(L, 1); lua_setfield(L, -2, "System");
        lua_pushinteger(L, 2); lua_setfield(L, -2, "Plex");
        lua_pushinteger(L, 3); lua_setfield(L, -2, "Monospace");
        lua_setfield(L, -2, "Fonts");

        lua_setglobal(L, "Drawing");

        RegisterFunction(L, drawing_clearcache,        "cleardrawcache");
        RegisterFunction(L, drawing_isrenderobj,       "isrenderobj");
        RegisterFunction(L, drawing_getrenderproperty, "getrenderproperty");
        RegisterFunction(L, drawing_setrenderproperty, "setrenderproperty");
    }

}
