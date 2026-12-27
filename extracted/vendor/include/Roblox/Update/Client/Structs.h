#pragma once
#include <cstdint>
#include <memory>
#include <string>

// version-cec3ad5889b447cf

struct lua_State;

namespace vel::rbx::client::structs {
	struct RbxMutex { // rarely changes
		std::uint32_t lockid;
		std::uint32_t padding;
		void* lockData;
		std::uint8_t  isLocked;
	};

	struct RbxSecurityContext { // Manually constructed by CG (rarely changes)
		uint64_t level;		                      // 0x0
		char _pad0[0x18];
		lua_State* thread;                      // 0x20
		char _pad1[0x8];
		uint64_t capabilities;			      // 0x30
		uint64_t getUpdatedCapabilitiesFunc;  // 0x38
	};

	static_assert(offsetof(RbxSecurityContext, level) == 0x0, "RbxSecurityContext::level is at the wrong offset");
	static_assert(offsetof(RbxSecurityContext, thread) == 0x20, "RbxSecurityContext::thread is at the wrong offset");
	static_assert(offsetof(RbxSecurityContext, capabilities) == 0x30, "RbxSecurityContext::capabilities is at the wrong offset");
	static_assert(offsetof(RbxSecurityContext, getUpdatedCapabilitiesFunc) == 0x38, "RbxSecurityContext::getUpdatedCapabilitiesFunc is at the wrong offset");

	struct RbxExtraSpace {
		struct Container {
			uint64_t       threadCount; // 0x00
			RbxExtraSpace* HeadRef;     // 0x08
		};

		struct SShared {
			char      pad_00[0x18];
			Container allThreads;    // 0x18
			uintptr_t scriptContext; // 0x28
			int       threadCount;   // 0x30
		};

		RbxExtraSpace* Next;          // 0x00
		Container* Container;     // 0x08
		RbxExtraSpace* Prev;          // 0x10
		SShared* Shared;        // 0x18
		char           pad_20[0x20];
		int64_t        capabilities;  // 0x40
		char           pad_48[0x10];
		int32_t        identity;      // 0x58
		char           pad_5C[0x2C];
		std::weak_ptr<uintptr_t> source; // 0x88
	};

	static_assert(offsetof(RbxExtraSpace, Next) == 0x0, "RbxExtraSpace::Next is at the wrong offset");
	static_assert(offsetof(RbxExtraSpace, Container) == 0x8, "RbxExtraSpace::Container is at the wrong offset");
	static_assert(offsetof(RbxExtraSpace, Prev) == 0x10, "RbxExtraSpace::Prev is at the wrong offset");
	static_assert(offsetof(RbxExtraSpace, Shared) == 0x18, "RbxExtraSpace::Shared is at the wrong offset");

	static_assert(offsetof(RbxExtraSpace, capabilities) == 0x40, "RbxExtraSpace::capabilities is at the wrong offset");
	static_assert(offsetof(RbxExtraSpace, identity) == 0x58, "RbxExtraSpace::identity is at the wrong offset");
	static_assert(offsetof(RbxExtraSpace, source) == 0x88, "RbxExtraSpace::source is at the wrong offset");

	static_assert(offsetof(RbxExtraSpace::SShared, allThreads) == 0x18, "RbxExtraSpace::allThreads is at the wrong offset");
	static_assert(offsetof(RbxExtraSpace::SShared, scriptContext) == 0x28, "RbxExtraSpace::SShared::scriptContext is at the wrong offset");
	static_assert(offsetof(RbxExtraSpace::SShared, threadCount) == 0x30, "RbxExtraSpace::SShared is at the wrong offset");

	struct RbxTypeHolder { // Reflection::Variant's type-erased manager (rarely changes)
		void* construct;
		void* moveConstruct;
		void(__fastcall* destruct)(void*);
	};

	struct RbxVariant { // RBX::Reflection::Variant (rarely changes)
		std::uintptr_t type;     // 0x00  Reflection::Type*
		RbxTypeHolder* holder;   // 0x08  null when empty
		char           data[64]; // 0x10
	};

	struct RbxResumeResult { // ScriptContext::resume out-param (rarely changes)
		std::int32_t outcome;  // 0 finished, 1 did not finish, 2 error
		std::int32_t _pad0;
		double       elapsed;
		std::int32_t detail;   // raw Luau status
		std::int32_t _pad1;
	};

	struct RbxResumeThreadRef { // hand-built LiveLuaRef; resume reads only +0x28 (rarely changes)
		char           _pad0[0x10];
		std::uintptr_t owner;
		std::uintptr_t tag;
		char           _pad1[0x08];
		lua_State* thread;
		std::int32_t   objectRef;
		std::int32_t   _pad2;
	};

	struct RbxEventInvocationOptions { // Reflection::EventSource::RemoteEventInvocationTargetOptions (rarely changes)
		std::uintptr_t target;        // 0x00  SystemAddress*, null = every replicator
		std::uint32_t  excludeTarget; // 0x08  0 = only target, 1 = all but target
		std::uint32_t  pad;
	};

	struct RbxWeakPtr { // standard std::weak_ptr layout (never will require updating unless microsoft)
		std::uintptr_t ptr;
		std::uintptr_t control; // _Ref_count_base*, strong count gates deref of ptr
	};

	struct RbxRenderStepEntry { // name + RBX::Lua::WeakObjectRef; view only, never construct one
		std::string    name;     // 0x00
		std::uintptr_t _pad0[2]; // 0x20  vftable, tag
		RbxWeakPtr     ref;      // 0x30  LiveLuaRef
		RbxWeakPtr     _owner;   // 0x40  script/security owner, unused
	};

	static_assert(sizeof(RbxRenderStepEntry) == 0x50,
		"render step entry stride must stay 80 bytes");
	static_assert(offsetof(RbxRenderStepEntry, ref) == 0x30,
		"RbxRenderStepEntry::ref is at the wrong offset");

	struct RbxNetworkStream { // RBX::Network::NetworkStream; view only, never construct one
		std::uintptr_t vftable;        // 0x00
		std::uint8_t   isJoinData;     // 0x08
		std::uint8_t   _pad0[7];
		std::uint8_t* data;           // 0x10
		std::uintptr_t _vector[3];     // 0x18  std::vector<uint8_t>, unused
		std::uint32_t  bytesUsed;      // 0x30
		std::uint32_t  bytesAllocated; // 0x34
		std::uint32_t  readOffset;     // 0x38
		std::uint8_t   _pad1[2];       // 0x3C
		std::uint8_t   ownedData;      // 0x3E
		std::uint8_t   _pad2;
	};

	static_assert(sizeof(RbxNetworkStream) == 0x40, "RbxNetworkStream must stay 64 bytes");
	static_assert(offsetof(RbxNetworkStream, data) == 0x10, "RbxNetworkStream::data moved");
	static_assert(offsetof(RbxNetworkStream, bytesUsed) == 0x30, "RbxNetworkStream::bytesUsed moved");

	struct RbxNetworkPacket { // 3rd arg of ClientReplicator::ProcessPacket, NOT a RakNet::Packet
		std::uintptr_t _unknown0; // 0x00
		std::uint8_t* data;      // 0x08
		std::uint64_t  length;    // 0x10
	};

	static_assert(offsetof(RbxNetworkPacket, data) == 0x08, "RbxNetworkPacket::data moved");
	static_assert(offsetof(RbxNetworkPacket, length) == 0x10, "RbxNetworkPacket::length moved");

	struct RbxModuleVMState { // returned by RBXModuleScriptVMState; view only
		std::uint8_t   status;    // 0x00  3 = loaded
		std::uint8_t   _pad0[15];
		std::uintptr_t vm;        // 0x10  lua_State* the result ref lives in
		std::int32_t   resultRef; // 0x18  registry ref of the module's return value
	};

	static_assert(offsetof(RbxModuleVMState, vm) == 0x10, "RbxModuleVMState::vm moved");
	static_assert(offsetof(RbxModuleVMState, resultRef) == 0x18, "RbxModuleVMState::resultRef moved");
}