#pragma once
#include <cstddef>
#include <cstdint>

// version-cec3ad5889b447cf

namespace vel::rbx::offsets {

    // Manually updated
    namespace TaskScheduler {
        inline std::ptrdiff_t FpsCap = 0xB0;
        inline std::ptrdiff_t JobsList = 0xC8;
        inline std::ptrdiff_t JobsMutex = 0x90;
        inline std::size_t    JobStepSlot = 0x1;
    }

    namespace Job {
        inline std::ptrdiff_t Name = 0x18;
    }

    namespace ScriptContext {
        inline std::uintptr_t GlobalStates = 0x1B0;
        inline std::uintptr_t RequireLock = 0x975;
        inline std::uintptr_t LoadedModules = 0x9E8;
        inline std::uintptr_t ResumeBias = 0x8F0;

        inline std::uintptr_t Lifecycle = 0x13D8;
        inline std::int32_t   LifecycleClosed = 3;

        inline std::uintptr_t ParallelHolder = 0x108;
        inline std::uintptr_t ParallelFlag = 0x545;
    }

    namespace GlobalStates {
        inline std::uintptr_t State = 0x1F8;
    }

    namespace Actors {
        inline std::uintptr_t VmStatesList = 0x558;
        inline std::uintptr_t VmStatesListStride = 0x60;
        inline std::size_t    VmStatesListCount = 2;

        inline std::size_t    MaxVmStates = 0x1000; // just a limit for vm states
        inline std::uintptr_t SlotScanEnd = 0x400; // the stopping point for the Actor instance offset bruteforce
    }

    namespace FlowEvents {
        inline std::uintptr_t Pool = 0x18;
    }

    namespace RunService {
        inline std::uintptr_t renderSteppedList = 0x118; // string search "BindToRenderStep", go to the first xref, and look for this at the very top (_QWORD *)&v14 = sub_???????, go in that function and you will see in a sub call a1 + ??? and the second arg will be the 3rd arg in the main function
    }

    namespace RakPeer {
        inline std::size_t SendSlot = 20; // RakPeer vftable, verify the target takes (this, bitStream, priority, reliability, orderingChannel, systemIdentifier, broadcast, forceReceipt) and returns 0 on its early-out
    }

    namespace ClientReplicator {
        inline std::size_t ProcessPacketSlot = 0x90; // ClientReplicator vftable, verify the target does data[0] - 129 and builds a NetworkStream
    }

    namespace LiveLuaRef { // rarely changes
        inline std::uintptr_t Owner = 0x10;
        inline std::uintptr_t Thread = 0x28;
        inline std::uintptr_t ThreadId = 0x30;
        inline std::uintptr_t ObjectRef = 0x34;
    }

    namespace CallbackDescriptor {
        inline std::uintptr_t CallbackMember = 0x88; // go to names in ida and search "const RBX::Reflection::BoundAsyncCallbackDesc<RBX::DataModel,std::shared_ptr<RBX::Reflection::Tuple const> (void),0>::`vftable'" then go to the second function in the vft
        inline std::uintptr_t AsyncMember = 0x1F0;
    }

    namespace PropertyMap { // (rarely changes)
        inline std::uintptr_t Base = 0x1D8;
        inline std::uintptr_t Count = 0x00;
        inline std::uintptr_t Control = 0x08;
        inline std::uintptr_t Entries = 0x10;
        inline std::uintptr_t Mask = 0x18;
        inline std::uintptr_t EntryStride = 0x10;
    }

    namespace NameRegistry { // RBX::Name singleton, relative to addresses::RbxNameRegistry's value. Moved in 02c37bc5 (was Map=0x50 Empty=0x80 in 2366ba21) - re-read both offsets off the inlined lookup, do not assume.
        inline std::uintptr_t Mutex = 0x00; // passed straight to MtxLock / MtxUnlock
        inline std::uintptr_t Map = 0x08;
        inline std::uintptr_t Empty = 0x38; // sentinel Name* returned for an unknown or empty string
    }

    namespace PropertyDescriptor { // (rarely changes)
        inline std::uintptr_t ScriptableFlags = 0x94;
        inline std::uint32_t  ScriptableMask = 0x10;
        inline std::uintptr_t Type = 0x70;
        inline std::uintptr_t GetSetImpl = 0x98;
    }

    namespace GetSetVft { // (rarely changes)
        inline std::uintptr_t Getter = 0x18;
        inline std::uintptr_t Setter = 0x20;
    }

    namespace DescriptorVft { // (rarely changes) ( needs updating ) ( DO NOT IGNORE THIS )
        inline std::uintptr_t GetString = 0xC0;
        inline std::uintptr_t SetString = 0xC8;
        inline std::uintptr_t SetInt = 0x108;
        inline std::uintptr_t GetItem = 0x110;
    }

    namespace DescriptorEntry { // (rarely changes)
        inline std::uintptr_t Kind = 0x08;
    }

    namespace EnumItem { // (rarely changes)
        inline std::uintptr_t Value = 0x30;
    }

    namespace ReflectionType { // (rarely changes)
        inline std::uintptr_t Name = 0x08;
        inline std::uintptr_t Tag = 0x30;
    }

    namespace SignatureArgument {
        inline std::size_t MaxArgs = 16; // our own sanity cap, not a client offset
    }

    namespace InstanceVft { // rarely ever changes
        inline std::uintptr_t RaiseEventInvocation = 0x18; // slot 3
    }
    //

    // Auto updated by the velocity external offset dumper
    namespace Instance {
        inline std::uintptr_t Children = 0x78;
        inline std::uintptr_t ClassDescriptor = 0x18;
        inline std::uintptr_t NameField = 0x8;
        inline std::uintptr_t NameStorage = 0x70;
        inline std::uintptr_t Parent = 0x68;
    }

    namespace BasePart {
        inline std::uintptr_t Primitive = 0x178;
    }

    namespace Primitive {
        inline std::uintptr_t World = 0x1F8;
    }

    namespace ClassDescriptor {
        inline std::uintptr_t Base = 0x1B0;
        inline std::uintptr_t ClassName = 0x8;
    }

    namespace DataModel {
        inline std::uintptr_t GameStatus = 0x5D0;
        inline std::uintptr_t writeRequestingThread = 0x6D8; // base-relative (the DataModel ctor sets *(base+0x6E0))
        inline std::uintptr_t WriteMutex = 0x8A8; // base-relative; string search "DMHackFlagSetMutex" first xref and search for the last use of Mtx_init_in_situ and the offset being applied in the first argument is the WriteMutex
        inline std::uintptr_t InstanceToBase = 0x1F0; // same xref as WriteMutex, at the very top of the xref function you'll see "&RBX::Described<RBX::ServiceProvider,RBX::Instance>::`vftable'" being set and the offset it is being set too is InstanceToBase
    }
    namespace FakeDataModel {
        inline std::uintptr_t DataModel = 0x1F8;
    }

    namespace RenderView {
        inline std::uintptr_t VisualEngine = 0x18;
    }

    namespace VisualEngine {
        inline std::uintptr_t FakeDataModel = 0xAF0;
        inline std::uintptr_t D3DDevice = 0xD8; // wrapped device
    }

    namespace WrappedD3DDevice {
        inline std::uintptr_t SwapChain = 0x80;
    }

    namespace PreRenderJob {
        inline std::uintptr_t RenderView = 0x1C8;
    }

    namespace RenderJob {
        inline std::uintptr_t RenderView = 0x1E0;
    }

    namespace LocalScript {
        inline std::uintptr_t EmbeddedSourceProtectedString = 0x180;
    }

    namespace ModuleScript {
        inline std::uintptr_t ProtectedSource = 0x128;
    }

    namespace ProtectedSource {
        inline std::uintptr_t Bytecode = 0x18;
        inline std::uintptr_t BytecodeSize = 0x28;
    }
    //

    namespace StdFunction { // Standard MSVC std::function
        inline std::uintptr_t Impl = 0x38;
        inline std::uintptr_t AsyncCapture = 0x18;
        inline std::uintptr_t SyncCapture = 0x08;
        inline std::uintptr_t SyncLiveRef = 0x10;
    }

    namespace RefCount { // MSVC _Ref_count_base { vfptr, _Uses, _Weaks }
        inline std::uintptr_t Strong = 0x08;
    }

    namespace Rtti { // Wouldn't need updating unless Microsoft changes ABI
        inline std::uintptr_t ColSignature = 0x00;
        inline std::uintptr_t ColTypeDesc = 0x0C;
        inline std::uintptr_t ColSelf = 0x14;
    }
}