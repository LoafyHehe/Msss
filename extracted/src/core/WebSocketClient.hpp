#pragma once

#include <atomic>
#include <functional>
#include <memory>
#include <string>
#include <thread>

namespace vel::ws {

    class Client {
    public:
        using MessageFn = std::function<void(std::string, bool)>;
        using CloseFn   = std::function<void()>;

        ~Client();

        static std::shared_ptr<Client> connect(const std::string& url, std::string& error);

        bool send(const std::string& payload, bool binary);
        void close();

        bool open() const noexcept { return open_.load(std::memory_order_acquire); }

        void onMessage(MessageFn fn) { onMessage_ = std::move(fn); }
        void onClose(CloseFn fn)     { onClose_ = std::move(fn); }

        void startReceiving(std::shared_ptr<Client> self);

    private:
        void receiveLoop(std::shared_ptr<Client> self);
        void fireClosedOnce();

        void*             session_ = nullptr;
        void*             connect_ = nullptr;
        void*             request_ = nullptr;
        void*             socket_  = nullptr;

        std::atomic<bool> open_{ false };
        std::atomic<bool> closeFired_{ false };
        std::thread       worker_;

        MessageFn onMessage_;
        CloseFn   onClose_;
    };

}
