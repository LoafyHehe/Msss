#pragma once

#include <Roblox/Update/Client/Definitions.h>

#ifndef VEL_LOGGING
#define VEL_LOGGING 0
#endif

#if VEL_LOGGING
#define VEL_LOG(...)   ::vel::rbx::client::definitions::StandardOut(1, __VA_ARGS__)
#else
#define VEL_LOG(...)   ((void)0)
#endif
