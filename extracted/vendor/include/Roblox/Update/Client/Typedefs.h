#pragma once
#include <cstdint>
#include <memory>
#include <vector>
#include <set>
#include <map>
#include <string>

#include "Structs.h"

struct lua_State;

namespace vel::rbx::typedefs {


	using LoadedModulesList_t = std::set<std::weak_ptr<std::uintptr_t>>;
	using TaskSchedulerJobList_t = std::vector<std::shared_ptr<uintptr_t>>;
	using ChildrenList_t = std::vector<std::shared_ptr<std::uintptr_t>>;
	using RenderSteppedList_t = std::map<int,
		std::vector<vel::rbx::client::structs::RbxRenderStepEntry>>;

	typedef uintptr_t (__fastcall* GetGlobalStateFromInstance_t)(uintptr_t, int32_t*, uintptr_t*);

	typedef uintptr_t(__fastcall* RSL_TLS_Slot_get_t)(uintptr_t);

	typedef uintptr_t(__fastcall* RbxGetIdentityCapabilities_t)(int32_t* identity);

	typedef uintptr_t(__fastcall* RBXModuleScriptVMState_t)(uintptr_t, lua_State*);

	typedef void(__fastcall* RbxStandardOut_t)(int, const char*, ...);

	typedef std::uint64_t* (__fastcall* RbxLockAcquire_t)(std::uint64_t* guard, vel::rbx::client::structs::RbxMutex* mutex, char mode);
	
	typedef void           (__fastcall* RbxLockRelease_t)(std::uint64_t* guard);

	typedef std::uint64_t  (__fastcall* RbxCurrentThreadId_t)();

	using RbxFlogSetValue_t = bool(__fastcall*)(uintptr_t, std::string*, std::string*, std::uintptr_t, std::int32_t, std::int32_t);

	using RbxFlogGetValue_t = bool(__fastcall*)(uintptr_t, std::string*, std::string*, int32_t);

	typedef void(__fastcall* RbxInstanceBridgePush_t)(lua_State* L, const void* sharedInstance);

	typedef int(__fastcall* RbxLuauLoad_t)(lua_State*, void* source, const char* name, int env);

	typedef std::uintptr_t(__fastcall* RbxNameRegistryInit_t)();
	typedef std::uintptr_t*(__fastcall* RbxNameMapFind_t)(std::uintptr_t map, const char** key);

	typedef void* (__fastcall* RbxPropertyMapFind_t)(std::uintptr_t map, void* out, const std::uintptr_t* key, int insertMode);

	typedef void* (__fastcall* RbxAllocate_t)(std::size_t size);

	typedef void  (__fastcall* RbxDeallocate_t)(void* ptr);

	typedef void* (__fastcall* RbxSharedStringCreate_t)(void* outHandle, void* movedStdString);

	typedef int   (__fastcall* RbxSharedStringRelease_t)(void** handle);

	typedef void  (__fastcall* RbxReportTouchEvent_t)(uintptr_t world, uintptr_t prim1, uintptr_t prim2, bool touch, bool unk);

	// ScriptContext::resume. First argument is ScriptContext + ResumeBias, an LTCG
	// this-bias the callee immediately undoes - there is no object at that address.
	// nargs is ignored when errorFlag is non-zero; errorMessage is std::string-shaped.
	typedef vel::rbx::client::structs::RbxResumeResult* (__fastcall* RbxScriptContextResume_t)(
		void* biasedContext,
		vel::rbx::client::structs::RbxResumeResult* out,
		void** threadRef,
		int nargs,
		unsigned char errorFlag,
		const void* errorMessage);

	// RBX::Lua::LuaArguments::get - boxes one Lua stack value into a Variant.
	typedef bool  (__fastcall* RbxLuaArgumentsGet_t)(lua_State* L, int index,
		vel::rbx::client::structs::RbxVariant* out, bool recurse, std::uintptr_t cycleMap);

	// RBX::Instance::raiseEventInvocation - Instance vtable slot 3.
	typedef std::int64_t(__fastcall* RbxRaiseEventInvocation_t)(std::uintptr_t instance,
		std::uintptr_t descriptor, void* variants, void* options);

	typedef void  (__fastcall* RbxConnectionDisconnect_t)(std::uintptr_t* node);

	typedef std::uintptr_t(__fastcall* RbxSignalsMutex_t)();

	typedef int   (__fastcall* RbxSignalsMutexOp_t)(std::uintptr_t mutex);
}
