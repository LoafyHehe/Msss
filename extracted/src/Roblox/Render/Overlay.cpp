#include "Overlay.hpp"

#include "../Engine/TaskScheduler.hpp"
#include "../../core/Log.hpp"

#include <Roblox/Update/Client/Offsets.h>

#include <imgui/imgui.h>
#include <imgui/imgui_impl_dx11.h>
#include <imgui/imgui_impl_win32.h>
#include <imgui/fonts.hpp>

#include <atomic>
#include <cstdint>
#include <cstring>
#include <mutex>

#include <Windows.h>
#include <d3d11.h>

extern IMGUI_IMPL_API LRESULT ImGui_ImplWin32_WndProcHandler(
    HWND hWnd, UINT msg, WPARAM wParam, LPARAM lParam);

namespace vel::rbx::render {

    namespace {

        namespace off = vel::rbx::offsets;

        constexpr std::size_t kVtSlots       = 64;
        constexpr std::size_t kPresentSlot   = 8;
        constexpr std::size_t kResizeSlot    = 13;

        using PresentFn = std::int32_t(__stdcall*)(IDXGISwapChain*, std::uint32_t, std::uint32_t);
        using ResizeFn  = std::int32_t(__stdcall*)(IDXGISwapChain*, std::uint32_t,
                                                   std::uint32_t, std::uint32_t,
                                                   std::uint32_t, std::uint32_t);

        HWND                    g_hwnd    = nullptr;
        IDXGISwapChain*         g_swap    = nullptr;
        ID3D11Device*           g_device  = nullptr;
        ID3D11DeviceContext*    g_context = nullptr;
        ID3D11RenderTargetView* g_rtv     = nullptr;

        PresentFn g_origPresent = nullptr;
        ResizeFn  g_origResize  = nullptr;
        WNDPROC   g_origWndProc = nullptr;

        std::uintptr_t* g_origVtable = nullptr;
        std::uintptr_t* g_ourVtable  = nullptr;

        std::atomic<bool> g_imguiReady{ false };
        std::atomic<bool> g_armed{ false };

        std::mutex            g_drawMu;
        std::function<void()> g_draw;

        bool rdPtr(std::uintptr_t at, std::uintptr_t& out) noexcept {
            __try { out = *reinterpret_cast<const std::uintptr_t*>(at); return true; }
            __except (EXCEPTION_EXECUTE_HANDLER) { out = 0; return false; }
        }

        void createTarget() {
            ID3D11Texture2D* back = nullptr;
            if (SUCCEEDED(g_swap->GetBuffer(0, __uuidof(ID3D11Texture2D),
                                            reinterpret_cast<void**>(&back)))) {
                g_device->CreateRenderTargetView(back, nullptr, &g_rtv);
                back->Release();
            }
        }

        void releaseTarget() {
            if (g_rtv) { g_rtv->Release(); g_rtv = nullptr; }
        }

        void initImGui() {
            if (g_imguiReady.load(std::memory_order_acquire)) return;

            ImGui::CreateContext();
            ImGuiIO& io = ImGui::GetIO();
            io.ConfigFlags |= ImGuiConfigFlags_NoMouseCursorChange;
            io.IniFilename = nullptr;
            io.LogFilename = nullptr;

            if (!ImGui_ImplWin32_Init(g_hwnd) ||
                !ImGui_ImplDX11_Init(g_device, g_context)) {
                VEL_LOG("[overlay] ImGui backend init failed");
                return;
            }

            ImFontConfig defaultCfg{};
            defaultCfg.OversampleH = 3;
            defaultCfg.OversampleV = 3;

            ImFontConfig memCfg{};
            memCfg.FontDataOwnedByAtlas = false;

            fonts::system    = io.Fonts->AddFontDefault(&defaultCfg);
            fonts::ui        = io.Fonts->AddFontFromMemoryCompressedTTF(
                (void*)seoge_ui_compressed_data, seoge_ui_compressed_size, 32.0f, &memCfg);
            fonts::monospace = io.Fonts->AddFontFromMemoryCompressedTTF(
                (void*)sometype_mono_compressed_data, sometype_mono_compressed_size, 32.0f, &memCfg);
            fonts::plex      = io.Fonts->AddFontFromMemoryCompressedTTF(
                (void*)ibm_plex_compressed_data, ibm_plex_compressed_size, 32.0f, &memCfg);

            g_imguiReady.store(true, std::memory_order_release);
            VEL_LOG("[overlay] ImGui %s ready", IMGUI_VERSION);
        }

        void shutdownImGui() {
            if (!g_imguiReady.exchange(false, std::memory_order_acq_rel)) return;

            ImGui_ImplDX11_Shutdown();
            ImGui_ImplWin32_Shutdown();
            ImGui::DestroyContext();

            fonts::ui = fonts::system = fonts::plex = fonts::monospace = nullptr;
        }

        void runFrame() {
            std::function<void()> draw;
            {
                std::lock_guard<std::mutex> lk(g_drawMu);
                draw = g_draw;
            }
            if (!draw) return;

            ImGui_ImplDX11_NewFrame();
            ImGui_ImplWin32_NewFrame();
            ImGui::NewFrame();

            try { draw(); } catch (...) {}

            ImGui::EndFrame();
            ImGui::Render();

            g_context->OMSetRenderTargets(1, &g_rtv, nullptr);
            ImGui_ImplDX11_RenderDrawData(ImGui::GetDrawData());
        }

        std::int32_t presentBody(IDXGISwapChain* swap, std::uint32_t sync, std::uint32_t flags) {
            if (!g_imguiReady.load(std::memory_order_acquire)) initImGui();
            if (g_imguiReady.load(std::memory_order_acquire) && g_rtv) runFrame();
            return g_origPresent(swap, sync, flags);
        }

        std::int32_t __stdcall presentHook(IDXGISwapChain* swap, std::uint32_t sync,
                                           std::uint32_t flags) noexcept {
            __try {
                return presentBody(swap, sync, flags);
            }
            __except (EXCEPTION_EXECUTE_HANDLER) {
                g_imguiReady.store(false, std::memory_order_release);
                return g_origPresent(swap, sync, flags);
            }
        }

        std::int32_t __stdcall resizeHook(IDXGISwapChain* swap, std::uint32_t count,
                                          std::uint32_t w, std::uint32_t h,
                                          std::uint32_t fmt, std::uint32_t flags) noexcept {
            shutdownImGui();
            releaseTarget();

            const auto rv = g_origResize(swap, count, w, h, fmt, flags);
            createTarget();
            return rv;
        }

        LRESULT __stdcall wndProcHook(HWND hwnd, UINT msg, WPARAM wp, LPARAM lp) noexcept {
            if (g_imguiReady.load(std::memory_order_acquire) &&
                ImGui_ImplWin32_WndProcHandler(hwnd, msg, wp, lp))
                return 1;

            return CallWindowProcW(g_origWndProc, hwnd, msg, wp, lp);
        }

        bool findSwapChain() {
            void* job = vel::rbx::TaskScheduler::instance().findJob("RenderJob");
            if (!job) { VEL_LOG("[overlay] RenderJob not found"); return false; }

            std::uintptr_t view = 0, engine = 0, wrapped = 0, swap = 0;
            if (!rdPtr(reinterpret_cast<std::uintptr_t>(job) + off::RenderJob::RenderView, view) || !view)
                return false;
            if (!rdPtr(view + off::RenderView::VisualEngine, engine) || !engine)
                return false;
            if (!rdPtr(engine + off::VisualEngine::D3DDevice, wrapped) || !wrapped)
                return false;
            if (!rdPtr(wrapped + off::WrappedD3DDevice::SwapChain, swap) || !swap)
                return false;

            g_swap = reinterpret_cast<IDXGISwapChain*>(swap);
            return true;
        }

    }

    bool ready() noexcept { return g_imguiReady.load(std::memory_order_acquire); }

    void* device() noexcept { return g_device; }

    void setDrawCallback(std::function<void()> fn) {
        std::lock_guard<std::mutex> lk(g_drawMu);
        g_draw = std::move(fn);
    }

    bool initialize() {
        if (g_armed.load(std::memory_order_acquire)) return true;
        if (!findSwapChain()) return false;

        if (FAILED(g_swap->GetDevice(__uuidof(ID3D11Device),
                                     reinterpret_cast<void**>(&g_device)))) {
            VEL_LOG("[overlay] GetDevice failed");
            g_swap = nullptr;
            return false;
        }

        g_device->GetImmediateContext(&g_context);
        createTarget();
        if (!g_rtv) {
            VEL_LOG("[overlay] could not create the render target");
            shutdown();
            return false;
        }

        DXGI_SWAP_CHAIN_DESC desc{};
        if (FAILED(g_swap->GetDesc(&desc)) || !desc.OutputWindow) {
            VEL_LOG("[overlay] GetDesc failed");
            shutdown();
            return false;
        }

        g_hwnd = desc.OutputWindow;
        g_origWndProc = reinterpret_cast<WNDPROC>(SetWindowLongPtrW(
            g_hwnd, GWLP_WNDPROC, reinterpret_cast<LONG_PTR>(wndProcHook)));

        g_origVtable = *reinterpret_cast<std::uintptr_t**>(g_swap);
        g_origPresent = reinterpret_cast<PresentFn>(g_origVtable[kPresentSlot]);
        g_origResize  = reinterpret_cast<ResizeFn>(g_origVtable[kResizeSlot]);

        g_ourVtable = new std::uintptr_t[kVtSlots];
        std::memcpy(g_ourVtable, g_origVtable, kVtSlots * sizeof(std::uintptr_t));
        g_ourVtable[kPresentSlot] = reinterpret_cast<std::uintptr_t>(presentHook);
        g_ourVtable[kResizeSlot]  = reinterpret_cast<std::uintptr_t>(resizeHook);

        *reinterpret_cast<std::uintptr_t**>(g_swap) = g_ourVtable;

        g_armed.store(true, std::memory_order_release);
        VEL_LOG("[overlay] hooked swapchain %p (hwnd %p)", (void*)g_swap, (void*)g_hwnd);
        return true;
    }

    void shutdown() {
        if (g_armed.exchange(false, std::memory_order_acq_rel)) {
            if (g_swap && g_origVtable)
                *reinterpret_cast<std::uintptr_t**>(g_swap) = g_origVtable;

            if (g_hwnd && g_origWndProc)
                SetWindowLongPtrW(g_hwnd, GWLP_WNDPROC,
                                  reinterpret_cast<LONG_PTR>(g_origWndProc));
        }

        {
            std::lock_guard<std::mutex> lk(g_drawMu);
            g_draw = nullptr;
        }

        shutdownImGui();
        releaseTarget();

        if (g_context) { g_context->Release(); g_context = nullptr; }
        if (g_device)  { g_device->Release();  g_device  = nullptr; }

        g_swap = nullptr;
        g_hwnd = nullptr;
        g_origPresent = nullptr;
        g_origResize = nullptr;
        g_origWndProc = nullptr;
        g_origVtable = nullptr;
    }

}
