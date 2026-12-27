#pragma once

#include <string>
#include <utility>
#include <vector>

namespace vel::http {

    using HeaderList = std::vector<std::pair<std::string, std::string>>;

    struct Request {
        std::string method = "GET";
        std::string url;
        HeaderList  headers;
        std::string body;
    };

    struct Response {
        bool        ok = false;
        int         statusCode = 0;
        std::string statusMessage;
        std::string body;
        HeaderList  headers;
        std::string error;
    };

    Response perform(const Request& req);

}
