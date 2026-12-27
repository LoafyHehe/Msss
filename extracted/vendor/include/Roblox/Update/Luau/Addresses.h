#pragma once
#include <Windows.h>
#include <cstdint>

#define REBASE(x) x + (uintptr_t)GetModuleHandleA(nullptr)

namespace Luau {
	namespace Addresses {
		inline uintptr_t luau_execute_addr = REBASE(0x25CB0D0); // done ( luau 0.742)
		inline uintptr_t luaD_throw_addr = REBASE(0x259B470); // done ( luau 0.742)
		inline uintptr_t luaH_dummynode_addr = REBASE(0x6500E48); // done ( luau 0.742)
		inline uintptr_t luaO_nilobject_addr = REBASE(0x6504708); // done ( luau 0.742)
		inline uintptr_t LuaOpcodeLookup_addr = REBASE(0x6F7FC40); // done ( luau 0.742)
		inline uintptr_t LuaOpcodeStock_addr = REBASE(0x6F80920); // done ( luau 0.742)
	}

	#define VEL_OP_INTERNAL(stock) \
		(reinterpret_cast<const uint8_t*>(Luau::Addresses::LuaOpcodeLookup_addr)[uint8_t((stock) * 227)])

	#define VEL_OP_STOCK(internal) \
		(reinterpret_cast<const uint8_t*>(Luau::Addresses::LuaOpcodeStock_addr)[(internal)])
}