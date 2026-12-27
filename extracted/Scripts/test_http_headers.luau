local ECHO = "https://httpbin.org/anything"

local pass, fail = 0, 0

local function check(label, ok, detail)
    if ok then
        pass += 1
        print(("  [PASS] %s%s"):format(label, detail and (" -> " .. detail) or ""))
    else
        fail += 1
        warn(("  [FAIL] %s%s"):format(label, detail and (" -> " .. detail) or ""))
    end
end

local function header(body, name)
    local escaped = string.gsub(name, "(%W)", "%%%1")
    return string.match(body, '"' .. escaped .. '"%s*:%s*"([^"]*)"')
end

local function sessionId(body)
    return string.match(body, '"Roblox%-Session%-Id"%s*:%s*"(.-[^\\])"')
end

local EXPECTED = {
    { "User-Agent", "Roblox/WinInet" },
    { "Accept", "*/*" },
    { "Exploitidentifier", "Velocity" },
    { "Roblox-Place-Id", nil },
    { "Roblox-Game-Id", nil },
    { "Exploit-Guid", nil },
    { "Velocity-Fingerprint", nil },
}

local function verify(label, body)
    print(("\n== %s =="):format(label))

    if not body or #body == 0 then
        check(label, false, "empty response")
        return
    end

    for _, entry in EXPECTED do
        local name, expected = entry[1], entry[2]
        local got = header(body, name)

        if got == nil then
            check(name, false, "missing")
        elseif expected then
            check(name, got == expected, got)
        else
            check(name, true, got)
        end
    end

    local session = sessionId(body)
    check("Roblox-Session-Id",
        session ~= nil
        and string.find(session, "GameId", 1, true) ~= nil
        and string.find(session, "PlaceId", 1, true) ~= nil,
        session)

    local guid = header(body, "Exploit-Guid")
    local fp = header(body, "Velocity-Fingerprint")

    check("guid == fingerprint", guid ~= nil and guid == fp, tostring(guid))
    check("guid is 30 hex chars",
        guid ~= nil and #guid == 30 and string.match(guid, "^%x+$") ~= nil,
        guid and ("len=" .. #guid) or "nil")

    local place = header(body, "Roblox-Place-Id")
    check("Roblox-Place-Id == JobId", place == game.JobId, tostring(place))
end

verify("game:HttpGet", game:HttpGet(ECHO))
verify("game:HttpPost", game:HttpPost(ECHO, "{}", "application/json"))
verify("request", request({ Url = ECHO, Method = "GET" }).Body)

print("\n== hwid is stable across runs ==")
do
    local guid = header(game:HttpGet(ECHO), "Exploit-Guid")
    local path = "velocity_hwid_probe.txt"

    if isfile(path) then
        local prev = readfile(path)
        check("matches the hwid recorded by an earlier run", guid == prev,
            ("now=%s was=%s"):format(tostring(guid), tostring(prev)))
    else
        if guid then writefile(path, guid) end
        check("recorded for the next run to compare against", guid ~= nil, tostring(guid))
    end
end

print("\n== caller headers win ==")
do
    local body = request({
        Url = ECHO,
        Method = "GET",
        Headers = {
            ["User-Agent"] = "cook45/1.0",
            ["Accept"] = "application/json",
        },
    }).Body

    check("User-Agent not overwritten", header(body, "User-Agent") == "cook45/1.0", header(body, "User-Agent"))
    check("Accept not overwritten", header(body, "Accept") == "application/json", header(body, "Accept"))
    check("defaults still applied", header(body, "Exploitidentifier") == "Velocity", header(body, "Exploitidentifier"))
end

print("\n== identity headers cannot be forged ==")
do
    local real = header(game:HttpGet(ECHO), "Exploit-Guid")

    local body = request({
        Url = ECHO,
        Method = "GET",
        Headers = {
            ["Exploit-Guid"] = "0000000000000000000000000000",
            ["Velocity-Fingerprint"] = "0000000000000000000000000000",
            ["ExploitIdentifier"] = "NotVelocity",
        },
    }).Body

    check("Exploit-Guid is ours, not the caller's", header(body, "Exploit-Guid") == real, header(body, "Exploit-Guid"))
    check("Velocity-Fingerprint is ours", header(body, "Velocity-Fingerprint") == real, header(body, "Velocity-Fingerprint"))
    check("ExploitIdentifier is ours", header(body, "Exploitidentifier") == "Velocity", header(body, "Exploitidentifier"))
end

print("\n== Content-Type survives on HttpPost ==")
do
    local body = game:HttpPost(ECHO, '{"a":1}', "application/json")
    check("Content-Type", header(body, "Content-Type") == "application/json", header(body, "Content-Type"))
end

print(("\n%d passed, %d failed"):format(pass, fail))
