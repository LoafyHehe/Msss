#pragma once
#include <Windows.h>
#include <cstdint>

#define REBASE(x) x + (uintptr_t)GetModuleHandleA(nullptr)

// version-cec3ad5889b447cf

namespace vel::rbx::client::addresses {
	inline uintptr_t GetGlobalStateFromInstance = REBASE(0x4210000);

	inline uintptr_t StandardOut = REBASE(0x1C65A30); // string search "Warning: `%s` property `%s` is overridden by a StyleRule. Use Instance:GetStyled(property) to get the styled property value."

	inline uintptr_t RbxLockAcquire = REBASE(0x8660); // string search "TaskScheduler::Job:"

	inline uintptr_t RbxLockRelease = REBASE(0x7F70); // string search "TaskScheduler::Job:"

	inline uintptr_t RbxCurrentThreadId = REBASE(0x6D90); // string search ", write-lock = {}", first xref, you'll land into a if statement and within that if state there will be a function call, go into it and you'll see the write-lock being compared to a sub call, that sub_call is the function

	inline uintptr_t RSL_TLS_Slot_get = REBASE(0x6BB0); // no need for notes this is used when they call luau_load and printidentity

	inline uintptr_t gSecurityContext = REBASE(0x835AD38); // first arg to RSL_TLS_Slot_get in printidentity

	inline uintptr_t sTaskScheduler = REBASE(0x8B79128); // string search "ScriptContextTaskQueue" (sub call first arg is the scheduler)

	inline uintptr_t pFlowEventsManager = REBASE(0x8AA0F68); // string search "[FLog::Output] NoReload Detector: warm start adjustment: {}"

	inline uintptr_t getIdentityCapabilities = REBASE(0x1CA23E0); // first function call inside getGlobalStateForInstance

	inline uintptr_t FLog_gFlagBank = REBASE(0x8A927F8); // string search "FixAccelerationTime" found in the first arg of the function call

	inline uintptr_t FlogGetValue = REBASE(0x498D9B0); // string search "Error Flagname=%s not found" under the std::_Throw_C_error call

	inline uintptr_t FlogSetValue = REBASE(0x498CE30); // string search "_UniverseFilter" first xref is the function

	inline uintptr_t InstanceBridgePush = REBASE(0x417A040); // 48 89 5C 24 ? 57 48 83 EC ? 48 8B FA 48 8B D9 E8 ? ? ? ? 84 C0 74 ? 48 8B D7

	inline uintptr_t RbxLuauLoad = REBASE(0x4188AF0); // string search "loadstring() is not available" you will see RSL_TLS_Slot_get being called and under that is luau_load

	inline uintptr_t RbxNameRegistry = REBASE(0x8A49208);
	inline uintptr_t RbxNameRegistryInit = REBASE(0x29B7BF0);
	inline uintptr_t RbxNameMapFind = REBASE(0x29B8200);

	inline uintptr_t RbxPropertyMapFind = REBASE(0x1CA05A0); // string search "Could not find property descriptor" look for the smallest function which this string is in

	inline uintptr_t RbxAllocate = REBASE(0x495A700); // string search "InsertKeyValue" you will see a function call with the first arg being "4u"

	inline uintptr_t RbxDeallocate = REBASE(0x495A1C0); // sized-free wrapper: size-class table qword_7FE76C0 lookup + category accounting into unk_87CE610, then raw free sub_7A6580. 100+ xrefs; this is exactly what the client's own std::string frees route through (verified in sub_477D0B0). Derives block size from the pointer, so a one-arg call(ptr) is correct. (old 0x477D7C0 was stale -> landed mid-body inside sub_477D0B0 in e7d81637)

	inline uintptr_t RbxSharedStringCreate = REBASE(0x4977D80); // string search "Cannot convert from %s to SharedString" inside this function at the very bottom you will see a vft func call and above that is RbxSharedStringCreate

	inline uintptr_t RbxSharedStringRelease = REBASE(0x997FC0); // string search "Cannot convert from %s to SharedString" inside this function at the very bottom you will see a vft func call and below that is RbxSharedStringRelease

	inline uintptr_t reportTouchEvent = REBASE(0x14DAC20); // string search "new overlap in different world" find the xref with the smallest function and above this string will be reportTouchEvent

	inline uintptr_t MtxLock = REBASE(0x89F0);
	inline uintptr_t MtxUnlock = REBASE(0x8B30);
	inline uintptr_t ConnectionDisconnect = REBASE(0x496CDC0); // string search "[FLog::AppUpdate] AppUpdateAdapter: stop" first xref and you will see the same function being called like 6 times and that is the disconnect function

	inline uintptr_t ScriptContextResume = REBASE(0x423C6F0); // string search "$Script" first xref that leads to a function

	inline uintptr_t LuaArgumentsGet = REBASE(0x40ED3F0); // string search "Argument %d missing or nil" any xref with a sub call with 5 args, usually at the top of the func

	inline uintptr_t RakPeerVftable = REBASE(0x6D03FC8); // name search "const RakNet::RakPeer::`vftable'"
	inline uintptr_t ClientReplicatorVftable = REBASE(0x6DFD0C8); // name search "const RBX::Network::ClientReplicator::`vftable'"

	inline uintptr_t RBXModuleScriptVMState = REBASE(0x41BFD10); // string search "Cannot require a non-RobloxScript module from a RobloxScript" first xref, at the very top of the parent function you will a sub call with 2 args, the last arg being mainthread
}