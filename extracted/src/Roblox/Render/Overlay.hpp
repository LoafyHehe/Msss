#pragma once

#include <functional>

struct ImFont;

namespace vel::rbx::render {

    bool initialize();
    void shutdown();

    bool ready() noexcept;

    void setDrawCallback(std::function<void()> fn);

    void* device() noexcept; // ID3D11Device*, for texture uploads

    namespace fonts {
        inline ImFont* ui        = nullptr;
        inline ImFont* system    = nullptr;
        inline ImFont* plex      = nullptr;
        inline ImFont* monospace = nullptr;
    }

}
