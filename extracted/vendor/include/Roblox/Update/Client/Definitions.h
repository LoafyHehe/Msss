#pragma once
#include <cstdint>
#include <optional>

#include "Typedefs.h"
#include "Addresses.h"
#include "Offsets.h"

#define __PAIR64__(high, low) (((uint64_t)(high) << 32) | (uint32_t)(low))

// version-cec3ad5889b447cf

namespace vel::rbx::client::definitions {
	inline uintptr_t CAPABILITY_MAGIC_CONSTANT = 0x3FFFFFFFFFFF00LL;

	inline vel::rbx::typedefs::GetGlobalStateFromInstance_t RbxGetGlobalStateFromInstance = reinterpret_cast<vel::rbx::typedefs::GetGlobalStateFromInstance_t>(vel::rbx::client::addresses::GetGlobalStateFromInstance);

	inline vel::rbx::typedefs::RSL_TLS_Slot_get_t RSL_TLS_Slot_get = reinterpret_cast<vel::rbx::typedefs::RSL_TLS_Slot_get_t>(vel::rbx::client::addresses::RSL_TLS_Slot_get);

	inline vel::rbx::typedefs::RbxStandardOut_t StandardOut = reinterpret_cast<vel::rbx::typedefs::RbxStandardOut_t>(vel::rbx::client::addresses::StandardOut);

	inline vel::rbx::typedefs::RbxLockAcquire_t RbxLockAcquire = reinterpret_cast<vel::rbx::typedefs::RbxLockAcquire_t>(vel::rbx::client::addresses::RbxLockAcquire);

	inline vel::rbx::typedefs::RbxLockRelease_t RbxLockRelease = reinterpret_cast<vel::rbx::typedefs::RbxLockRelease_t>(vel::rbx::client::addresses::RbxLockRelease);

	inline vel::rbx::typedefs::RbxCurrentThreadId_t RbxCurrentThreadId = reinterpret_cast<vel::rbx::typedefs::RbxCurrentThreadId_t>(vel::rbx::client::addresses::RbxCurrentThreadId);

	inline vel::rbx::typedefs::RbxGetIdentityCapabilities_t GetIdentityCapabilities = reinterpret_cast<vel::rbx::typedefs::RbxGetIdentityCapabilities_t>(vel::rbx::client::addresses::getIdentityCapabilities);

	inline void** sTaskScheduler = reinterpret_cast<void**>(vel::rbx::client::addresses::sTaskScheduler);

	inline std::uintptr_t* pFlowEventsManager = reinterpret_cast<std::uintptr_t*>(vel::rbx::client::addresses::pFlowEventsManager);

	inline vel::rbx::typedefs::RbxFlogGetValue_t FlogGetValue = reinterpret_cast<vel::rbx::typedefs::RbxFlogGetValue_t>(vel::rbx::client::addresses::FlogGetValue);

	inline vel::rbx::typedefs::RbxFlogSetValue_t FlogSetValue = reinterpret_cast<vel::rbx::typedefs::RbxFlogSetValue_t>(vel::rbx::client::addresses::FlogSetValue);

	inline vel::rbx::typedefs::RbxInstanceBridgePush_t InstanceBridgePush = reinterpret_cast<vel::rbx::typedefs::RbxInstanceBridgePush_t>(vel::rbx::client::addresses::InstanceBridgePush);

	inline vel::rbx::typedefs::RbxLuauLoad_t RbxLuauLoad = reinterpret_cast<vel::rbx::typedefs::RbxLuauLoad_t>(vel::rbx::client::addresses::RbxLuauLoad);

	inline vel::rbx::typedefs::RbxNameRegistryInit_t RbxNameRegistryInit = reinterpret_cast<vel::rbx::typedefs::RbxNameRegistryInit_t>(vel::rbx::client::addresses::RbxNameRegistryInit);

	inline vel::rbx::typedefs::RbxNameMapFind_t RbxNameMapFind = reinterpret_cast<vel::rbx::typedefs::RbxNameMapFind_t>(vel::rbx::client::addresses::RbxNameMapFind);

	inline vel::rbx::typedefs::RbxPropertyMapFind_t RbxPropertyMapFind = reinterpret_cast<vel::rbx::typedefs::RbxPropertyMapFind_t>(vel::rbx::client::addresses::RbxPropertyMapFind);

	inline vel::rbx::typedefs::RbxAllocate_t RbxAllocate = reinterpret_cast<vel::rbx::typedefs::RbxAllocate_t>(vel::rbx::client::addresses::RbxAllocate);

	inline vel::rbx::typedefs::RbxDeallocate_t RbxDeallocate = reinterpret_cast<vel::rbx::typedefs::RbxDeallocate_t>(vel::rbx::client::addresses::RbxDeallocate);

	inline vel::rbx::typedefs::RbxSharedStringCreate_t RbxSharedStringCreate = reinterpret_cast<vel::rbx::typedefs::RbxSharedStringCreate_t>(vel::rbx::client::addresses::RbxSharedStringCreate);

	inline vel::rbx::typedefs::RbxSharedStringRelease_t RbxSharedStringRelease = reinterpret_cast<vel::rbx::typedefs::RbxSharedStringRelease_t>(vel::rbx::client::addresses::RbxSharedStringRelease);

	inline vel::rbx::typedefs::RbxReportTouchEvent_t RbxReportTouchEvent = reinterpret_cast<vel::rbx::typedefs::RbxReportTouchEvent_t>(vel::rbx::client::addresses::reportTouchEvent);

	inline vel::rbx::typedefs::RBXModuleScriptVMState_t RBXModuleScriptVMState = reinterpret_cast<vel::rbx::typedefs::RBXModuleScriptVMState_t>(vel::rbx::client::addresses::RBXModuleScriptVMState);

	template<typename>
	struct is_weak_ptr : std::false_type {};

	template<typename U>
	struct is_weak_ptr<std::weak_ptr<U>> : std::true_type {};

	template<typename T>
	bool PushInstance(lua_State* L, const T& instance) {
		if constexpr (is_weak_ptr<T>::value) {
			const auto locked = instance.lock();
			if (!locked) {
				return false;
			}
			vel::rbx::client::definitions::InstanceBridgePush(L, &locked);
			return true;
		}
		else {
			vel::rbx::client::definitions::InstanceBridgePush(L, &instance);
			return true;
		}
	}

	template<typename T>
	T RBXDecryptState(uintptr_t a1) {
		return reinterpret_cast<T>(__PAIR64__(
			*reinterpret_cast<DWORD*>(a1 + sizeof(DWORD)) - a1,
			*reinterpret_cast<DWORD*>(a1) - a1
		));
	}

	template<typename T>
	std::optional<T> GetRbxLuaState(uintptr_t sc, int32_t level) {
		int32_t   state_identity = level;
		uintptr_t state_actor = {};

		const auto encryptedStage = RbxGetGlobalStateFromInstance(sc + vel::rbx::offsets::ScriptContext::GlobalStates, &state_identity, &state_actor);
		if (!encryptedStage)
			return std::nullopt;

		return RBXDecryptState<T>(encryptedStage + vel::rbx::offsets::GlobalStates::State);
	}
}
