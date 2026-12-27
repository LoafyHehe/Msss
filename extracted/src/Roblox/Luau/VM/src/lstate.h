// This file is part of the Luau programming language and is licensed under MIT License; see LICENSE.txt for details
// This code is based on Lua 5.x implementation licensed under MIT License; see lua_LICENSE.txt for details
#pragma once

#include "lobject.h"
#include "ltm.h"
#include "ludata.h"

// registry
#define registry(L) (&L->global->registry)

// extra stack space to handle TM calls and some other extras
#define EXTRA_STACK 5

#define BASIC_CI_SIZE 8

#define BASIC_STACK_SIZE (2 * LUA_MINSTACK)

#define LUAI_GCMETRICS 1

// clang-format off
struct stringtable {
    int        size;   // +0x00
    uint32_t   nuse;   // +0x04
    TString** hash;   // +0x08
};
// clang-format on

/*
** information about a call
**
** the general Lua stack frame structure is as follows:
** - each function gets a stack frame, with function "registers" being stack slots on the frame
** - function arguments are associated with registers 0+
** - function locals and temporaries follow after; usually locals are a consecutive block per scope, and temporaries are allocated after this, but
*this is up to the compiler
**
** when function doesn't have varargs, the stack layout is as follows:
** ^ (func) ^^ [fixed args] [locals + temporaries]
** where ^ is the 'func' pointer in CallInfo struct, and ^^ is the 'base' pointer (which is what registers are relative to)
**
** when function *does* have varargs, the stack layout is more complex - the runtime has to copy the fixed arguments so that the 0+ addressing still
*works as follows:
** ^ (func) [fixed args] [varargs] ^^ [fixed args] [locals + temporaries]
**
** computing the sizes of these individual blocks works as follows:
** - the number of fixed args is always matching the `numparams` in a function's Proto object; runtime adds `nil` during the call execution as
*necessary
** - the number of variadic args can be computed by evaluating (ci->base - ci->func - 1 - numparams)
**
** the CallInfo structures are allocated as an array, with each subsequent call being *appended* to this array (so if f calls g, CallInfo for g
*immediately follows CallInfo for f)
** the `nresults` field in CallInfo is set by the caller to tell the function how many arguments the caller is expecting on the stack after the
*function returns
** the `flags` field in CallInfo contains internal execution flags that are important for pcall/etc, see LUA_CALLINFO_*
*/
// clang-format off
struct CallInfo {
    StkId          base;           // +0x00
    StkId          top;            // +0x08
    Proto* p;              // +0x10
    StkId          func;           // +0x18
    union {                        // +0x20
        const Instruction* savedpc;
        int                errfunc;
    };
    int            nresults;       // +0x28
    unsigned int   flags;          // +0x2C
};
// clang-format on

#define LUA_CALLINFO_RETURN (1 << 0)  // should the interpreter return after returning from this callinfo? first frame must have this set
#define LUA_CALLINFO_HANDLE (1 << 1)  // should the error thrown during execution get handled by continuation from this callinfo? func must be C
#define LUA_CALLINFO_NATIVE (1 << 2)  // should this function be executed using execution callback for native code
#define LUA_CALLINFO_OPYIELD (1 << 3) // call frame has yielded on a non-call opcode and requires luau_finishop
#define LUA_CALLINFO_PCALL (1 << 4)   // call frame was setup by a synthetic protected call and requires luau_pospcallsuccess

#define curr_func(L) (clvalue(L->ci->func))
#define ci_func(ci) (clvalue((ci)->func))
#define f_isLua(ci) (!ci_func(ci)->isC)
#define isLua(ci) (ttisfunction((ci)->func) && f_isLua(ci))

struct GCStats
{
    // data for proportional-integral controller of heap trigger value
    int32_t triggerterms[32] = {0};
    uint32_t triggertermpos = 0;
    int32_t triggerintegral = 0;

    size_t atomicstarttotalsizebytes = 0;
    size_t endtotalsizebytes = 0;
    size_t heapgoalsizebytes = 0;

    double starttimestamp = 0;
    double atomicstarttimestamp = 0;
    double endtimestamp = 0;
};

#ifdef LUAI_GCMETRICS
struct GCCycleMetrics
{
    size_t starttotalsizebytes = 0;
    size_t heaptriggersizebytes = 0;

    double pausetime = 0.0; // time from end of the last cycle to the start of a new one

    double starttimestamp = 0.0;
    double endtimestamp = 0.0;

    double marktime = 0.0;
    double markassisttime = 0.0;
    double markmaxexplicittime = 0.0;
    size_t markexplicitsteps = 0;
    size_t markwork = 0;

    double atomicstarttimestamp = 0.0;
    size_t atomicstarttotalsizebytes = 0;
    double atomictime = 0.0;

    // specific atomic stage parts
    double atomictimeupval = 0.0;
    double atomictimeweak = 0.0;
    double atomictimegray = 0.0;
    double atomictimeembedder = 0.0;
    double atomictimeclear = 0.0;

    double sweeptime = 0.0;
    double sweepassisttime = 0.0;
    double sweepmaxexplicittime = 0.0;
    size_t sweepexplicitsteps = 0;
    size_t sweepwork = 0;

    size_t assistwork = 0;
    size_t explicitwork = 0;

    size_t propagatework = 0;
    size_t propagateagainwork = 0;

    size_t endtotalsizebytes = 0;
};

struct GCMetrics
{
    double stepexplicittimeacc = 0.0;
    double stepassisttimeacc = 0.0;

    // when cycle is completed, last cycle values are updated
    uint64_t completedcycles = 0;

    GCCycleMetrics lastcycle;
    GCCycleMetrics currcycle;
};
#endif

// Callbacks that can be used to to redirect code execution from Luau bytecode VM to a custom implementation (AoT/JiT/sandboxing/...)
struct lua_ExecutionCallbacks
{
    void* context;
    void (*close)(lua_State* L);                 // called when global VM state is closed
    void (*destroy)(lua_State* L, Proto* proto); // called when function is destroyed
    int (*enter)(lua_State* L, Proto* proto);    // called when function is about to start/resume (when execdata is present), return 0 to exit VM
    void (*disable)(lua_State* L, Proto* proto); // called when function has to be switched from native to bytecode in the debugger
    size_t (*getmemorysize)(lua_State* L, Proto* proto); // called to request the size of memory associated with native part of the Proto
    uint8_t (*gettypemapping)(lua_State* L, const char* str, size_t len); // called to get the userdata type index
    char* (*getcounterdata)(
        lua_State* L,
        Proto* proto,
        size_t* count
    ); // called to get the execution counter data and count {uint32_t, uint32_t, uint64_t}
    Proto* (*inlinefunction)(lua_State* L, Closure* caller, Closure* target, uint32_t pc); // called when inlining threshold is reached
};

struct lua_UdataDirectAccessData
{
    TValue indextm;
    TValue newindextm;
    TValue namecalltm;
    lua_UserdataDirectAccess index;
    lua_UserdataDirectAccess newindex;
    lua_UserdataDirectNamecall namecall;
};

/*
** `global state', shared by all threads of this state
*/
// clang-format off
struct global_State {
    uint8_t                      currentwhite;              // +0x0000
    uint8_t                      gcstate;                   // +0x0001
    size_t                       GCthreshold;               // +0x0008
    size_t                       totalbytes;                // +0x0010
    stringtable                  strt;                      // +0x0018
    lua_Alloc                    frealloc;                  // +0x0028
    void* ud;                        // +0x0030
    int                          gcgoal;                    // +0x0038
    int                          gcstepsize;                // +0x003C
    int                          gcstepmul;                 // +0x0040
    GCObject* gray;                      // +0x0048
    GCObject* weak;                      // +0x0050
    GCObject* grayagain;                 // +0x0058
    struct lua_Page* freepages[40];             // +0x0060
    struct lua_Page* allpages;                  // +0x01A0
    struct lua_Page* freegcopages[40];          // +0x01A8
    lua_State* mainthread;                // +0x02E8
    UpVal                        uvhead;                    // +0x02F0
    struct lua_Page* sweepgcopage;              // +0x0318
    struct lua_Page* allgcopages;               // +0x0320
    struct LuaTable* mt[14];                    // +0x0328
    TString* tmname[21];                // +0x0398
    TString* ttname[14];                // +0x0440
    lua_CageAlloc                cagealloc;                 // +0x04B0
    struct lua_Page* allgcopages_cage;          // +0x04B8
    struct lua_Page* sweepgcopage_cage;         // +0x04C0
    void* cageud;                    // +0x04C8
    struct lua_Page* freegcopages_cage[40];     // +0x04D0
    TValue                       pseudotemp;                // +0x0610
    TValue                       registry;                  // +0x0620
    registryfree_value                     registryfree;              // +0x0630
    lua_Callbacks                cb;                        // +0x0638
    uint64_t                     rngstate;                  // +0x06A8
    struct lua_jmpbuf* errorjmp;                  // +0x06B0
    uint64_t                     ptrenckey[4];              // +0x06B8
    lua_ExecutionCallbacks       ecb;                       // +0x06D8
    alignas(16) uint8_t          ecbdata[512];              // +0x0720
    lua_UdataDirectAccessData    udatadirect[130];          // +0x0920
    size_t                       memcatbytes[256];          // +0x2DB0
    lua_Destructor               udatagc[128];              // +0x35B0
    lua_UserdataMark             udatamark[128];            // +0x39B0
    LuaTable* udatamt[128];              // +0x3DB0
    TValue                       weakregistry;              // +0x41B0
    int                          weakregistryfree;          // +0x41C0
    int                          weakregistrytop;           // +0x41C4
    lua_EmbedderGc               embeddergc;                // +0x41C8
    TString* lightuserdataname[128];    // +0x41D0
    struct LuaTable* udatadirectfields[130];    // +0x45D0
    struct Closure* builtinPcall;              // +0x49E0
    struct Closure* builtinXpcall;             // +0x49E8
    uint64_t                     ptrenckeynew[8];           // +0x49F0
    bool                         ptrencactive;              // +0x4A30
    GCStats                      gcstats;                   // +0x4A38
    uint32_t                     lastprotoid;               // +0x4AF0
    uint32_t                     lastclassid;               // +0x4AF4
    GCMetrics                    gcmetrics;                 // +0x4AF8
};
// clang-format on

/*
** `per thread' state
*/
// clang-format off
struct lua_State {
    CommonHeader;                               // +0x00
    uint8_t            status;                  // +0x03
    uint8_t            activememcat;            // +0x04
    uint8_t            isactive;                // +0x05
    uint8_t            singlestep;              // +0x06
    CallInfo*          ci;                      // +0x08
    StkId              stack_last;              // +0x10
    global_State*      global;                  // +0x18
    StkId              top;                     // +0x20
    StkId              base;                    // +0x28
    StkId              stack;                   // +0x30
    LuaTable*          finalizers;              // +0x38
    LSTATE_STACKSIZE_ENC<int32_t>  stacksize;   // +0x40
    int32_t            size_ci;                 // +0x44
    UpVal*             openupval;               // +0x48
    GCObject*          gclist;                  // +0x50
    uint16_t           nCcalls;                 // +0x58
    uint16_t           baseCcalls;              // +0x5A
    int32_t            cachedslot;              // +0x5C
    TString*           namecall;                // +0x60
    LuaTable*          gt;                      // +0x68
    CallInfo*          end_ci;                  // +0x70
    CallInfo*          base_ci;                 // +0x78
    vel::rbx::client::structs::RbxExtraSpace*              userdata;                // +0x80
};
// clang-format on

/*
** Union of all collectible objects
*/
union GCObject
{
    GCheader gch;
    struct TString ts;
    struct Udata u;
    struct Closure cl;
    struct LuaTable h;
    struct Proto p;
    struct UpVal uv;
    struct lua_State th; // thread
    struct LuauBuffer buf;
    struct LuauClass lclass;
    struct LuauObject lobject;
    struct LuauVector vec;
};

// macros to convert a GCObject into a specific value
#define gco2ts(o) check_exp((o)->gch.tt == LUA_TSTRING, &((o)->ts))
#define gco2u(o) check_exp((o)->gch.tt == LUA_TUSERDATA, &((o)->u))
#define gco2cl(o) check_exp((o)->gch.tt == LUA_TFUNCTION, &((o)->cl))
#define gco2h(o) check_exp((o)->gch.tt == LUA_TTABLE, &((o)->h))
#define gco2p(o) check_exp((o)->gch.tt == LUA_TPROTO, &((o)->p))
#define gco2uv(o) check_exp((o)->gch.tt == LUA_TUPVAL, &((o)->uv))
#define gco2th(o) check_exp((o)->gch.tt == LUA_TTHREAD, &((o)->th))
#define gco2buf(o) check_exp((o)->gch.tt == LUA_TBUFFER, &((o)->buf))
#define gco2class(o) check_exp((o)->gch.tt == LUA_TCLASS, &((o)->lclass))
#define gco2object(o) check_exp((o)->gch.tt == LUA_TOBJECT, &((o)->lobject))
#define gco2vec(o) check_exp((o)->gch.tt == LUA_TVECTOR, &((o)->vec))

// macro to convert any Lua object into a GCObject
#define obj2gco(v) check_exp(iscollectable(v), cast_to(GCObject*, (v) + 0))

LUAI_FUNC lua_State* luaE_newthread(lua_State* L);
LUAI_FUNC void luaE_freethread(lua_State* L, lua_State* L1, struct lua_Page* page);
