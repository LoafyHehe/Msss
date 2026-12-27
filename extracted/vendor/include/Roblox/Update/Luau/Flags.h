#pragma once

#include <Luau/Common.h>

#define VEL_FFLAG_LuauSolverV2                                      false // done
#define VEL_FFLAG_LuauIntegerType2                                  false // done
#define VEL_FFLAG_LuauExportValueSyntax                             false // done
#define VEL_FFLAG_DebugLuauNoInline                                 false // done
#define VEL_FFLAG_DebugLuauUserDefinedClasses                       false // done
#define VEL_FFLAG_LuauAllowGlobalDeclarationToBeCalledClass         true // done
#define VEL_FFLAG_LuauSingleTypeOptionalPackReturnsAttributeParens  true // done
#define VEL_FFLAG_LuauEmitCallFeedback                              true // done
#define VEL_FFLAG_LuauBytecodeCostModel                             true // done
#define VEL_FFLAG_LuauCompileEmitVectorDouble                       true // done
#define VEL_FFLAG_LuauCompileFastpcall                              false // done
#define VEL_FFLAG_DebugLuauTimeTracing                              false // doesn't exist in Roblox
#define VEL_FFLAG_LuauIntegerFastcalls                              false // doesn't exist in Roblox
#define VEL_FFLAG_LuauIntegerBufferFastcalls                        false // doesn't exist in Roblox
#define VEL_FFLAG_LuauCompileMoveElision                            true // done
#define VEL_FFLAG_LuauCompileConcatTargetTop                        true // done
#define VEL_FFLAG_LuauOptimizeExportTable                           false // doesn't exist in Roblox
#define VEL_FFLAG_LuauExportedTypesParticipateInScc                 false // doesn't exist in Roblox
#define VEL_FFLAG_LuauCompileRecursiveAliases                       true // live (clientsettings)
#define VEL_FFLAG_LuauNewPointerEncode                              true // done
#define VEL_FFLAG_LuauFastpcall                                     true // done
#define VEL_FFLAG_LuauPcallOptimize                                 true // done
#define VEL_FFLAG_LuauGcTraceUdata                                  false // done
#define VEL_FFLAG_LuauEnumMoreEdges                                 true // done
#define VEL_FFLAG_LuauIntegerLibrary                                false // done
#define VEL_FFLAG_FixMathNoisePrecision                             false // done
#define VEL_FFLAG_LuauEasyStateInit                                 true // done
#define VEL_FFLAG_DebugLuauUserDefinedClassesRuntime                false // done
#define VEL_FFLAG_LuauPromoteProto                                  true // done
#define VEL_FFLAG_LuauBackedgeHeapCheck                             true // done
#define VEL_FFLAG_LuauFastpcallInterrupt                            true // done
#define VEL_FFLAG_LuauCostModel                                     true // done
#define VEL_FFLAG_LuauCompileCleanBlockDeadClose                    true // done
#define VEL_FFLAG_DebugLuauParseExactTables                         false   // done
#define VEL_FFLAG_LuauBufferCage                                    true // live (clientsettings)
#define VEL_FFLAG_LuauCallLuauTm                                    true   // done
#define VEL_FFLAG_LuauCompileLoopUnrollZero                         true   // done
#define VEL_FFLAG_LuauCompileNoFoldVectorEqW                        true // live (clientsettings)
#define VEL_FFLAG_LuauCompileUndoEmitAdjust                         true   // done
#define VEL_FFLAG_LuauExperimentalIfLocalSyntax                     false   // done
#define VEL_FFLAG_LuauFrozenMetaButterfly                           true   // done
#define VEL_FFLAG_LuauLoadRemapOptionalUserdata                     true // live (clientsettings)
#define VEL_FFLAG_LuauSandboxFreezesVectorMetatable                 false   // done
#define VEL_FFLAG_LuauTableArrayAdjustCheck                         true   // done
#define VEL_FFLAG_LuauTableArrayShrinkOrder                         true   // done
#define VEL_FFLAG_LuauCompileRefactorFeedback                      true // live (clientsettings)
#define VEL_FFLAG_LuauCompileReuseLocalRegs                        false // doesn't exist in Roblox
#define VEL_FFLAG_LuauCompileCallFbRemap                           false // NEW FLAG
#define VEL_FFLAG_LuauCompileMoveElisionFix                        false // NEW FLAG
#define VEL_FFLAG_LuauCompileTableFoldFix                          false // NEW FLAG
#define VEL_FFLAG_LuauCoroutineFinally                             false // NEW FLAG
#define VEL_FFLAG_LuauPcallErrorContinuationReentry                false // NEW FLAG

#define VEL_FINT_LuauRecursionLimit                                 1000 // done
#define VEL_FINT_LuauTypeLengthLimit                                1000 // done
#define VEL_FINT_LuauParseErrorLimit                                100 // done
#define VEL_FINT_LuauCompileLoopUnrollThreshold                     25 // (doesn't exist in Roblox)
#define VEL_FINT_LuauCompileLoopUnrollThresholdMaxBoost             300 // (doesn't exist in Roblox)
#define VEL_FINT_LuauCompileInlineThreshold                         25 // (doesn't exist in Roblox)
#define VEL_FINT_LuauCompileInlineThresholdMaxBoost                 300 // (doesn't exist in Roblox)
#define VEL_FINT_LuauCompileInlineDepth                             5 // (doesn't exist in Roblox)
#define VEL_FINT_LuauInlineHitsThreshold                            32 // done

#define VEL_DFFLAG_DebugLuauReportReturnTypeVariadicWithTypeSuffix  false // done
#define VEL_DFFLAG_LuauTableMoveTimeoutFix                          true // done
#define VEL_DFFLAG_LuauOptimizeStringSplit                          false   // (doesn't exist in Roblox)
#define VEL_DFFLAG_LuauSplitTableLookups                            true   // done
#define VEL_DFFLAG_LuauTableRobustOom                               true // live (clientsettings)
#define VEL_DFFLAG_LuauGcHeapShrinkFix                              false   // Unknown as of right now
#define VEL_DFFLAG_LuauOptimizeStringGsub                          false // NEW FLAG

LUAU_FASTFLAG(LuauSolverV2)
LUAU_FASTFLAG(LuauIntegerType2)
LUAU_FASTFLAG(LuauExportValueSyntax)
LUAU_FASTFLAG(DebugLuauNoInline)
LUAU_FASTFLAG(DebugLuauUserDefinedClasses)
LUAU_FASTFLAG(LuauAllowGlobalDeclarationToBeCalledClass)
LUAU_FASTFLAG(LuauSingleTypeOptionalPackReturnsAttributeParens)
LUAU_FASTFLAG(LuauEmitCallFeedback)
LUAU_FASTFLAG(LuauBytecodeCostModel)
LUAU_FASTFLAG(LuauCompileEmitVectorDouble)
LUAU_FASTFLAG(LuauCompileFastpcall)
LUAU_FASTFLAG(DebugLuauTimeTracing)
LUAU_FASTFLAG(LuauIntegerFastcalls)
LUAU_FASTFLAG(LuauIntegerBufferFastcalls)
LUAU_FASTFLAG(LuauCompileMoveElision)
LUAU_FASTFLAG(LuauCompileConcatTargetTop)
LUAU_FASTFLAG(LuauOptimizeExportTable)
LUAU_FASTFLAG(LuauExportedTypesParticipateInScc)
LUAU_FASTFLAG(LuauCompileRecursiveAliases)
LUAU_FASTFLAG(LuauNewPointerEncode)
LUAU_FASTFLAG(LuauFastpcall)
LUAU_FASTFLAG(LuauPcallOptimize)
LUAU_FASTFLAG(LuauGcTraceUdata)
LUAU_FASTFLAG(LuauEnumMoreEdges)
LUAU_FASTFLAG(LuauIntegerLibrary)
LUAU_FASTFLAG(FixMathNoisePrecision)
LUAU_FASTFLAG(LuauEasyStateInit)
LUAU_FASTFLAG(DebugLuauUserDefinedClassesRuntime)
LUAU_FASTFLAG(LuauPromoteProto)
LUAU_FASTFLAG(LuauBackedgeHeapCheck)
LUAU_FASTFLAG(LuauFastpcallInterrupt)
LUAU_FASTFLAG(LuauCostModel)
LUAU_FASTFLAG(LuauCompileCleanBlockDeadClose)
LUAU_FASTFLAG(DebugLuauParseExactTables)   
LUAU_FASTFLAG(LuauBufferCage)   
LUAU_FASTFLAG(LuauCallLuauTm)   
LUAU_FASTFLAG(LuauCompileLoopUnrollZero)   
LUAU_FASTFLAG(LuauCompileNoFoldVectorEqW)   
LUAU_FASTFLAG(LuauCompileUndoEmitAdjust)   
LUAU_FASTFLAG(LuauExperimentalIfLocalSyntax)   
LUAU_FASTFLAG(LuauFrozenMetaButterfly)   
LUAU_FASTFLAG(LuauLoadRemapOptionalUserdata)   
LUAU_FASTFLAG(LuauSandboxFreezesVectorMetatable)   
LUAU_FASTFLAG(LuauTableArrayAdjustCheck)   
LUAU_FASTFLAG(LuauTableArrayShrinkOrder)   
LUAU_FASTFLAG(LuauCompileRefactorFeedback)
LUAU_FASTFLAG(LuauCompileReuseLocalRegs)
LUAU_FASTFLAG(LuauCompileCallFbRemap)
LUAU_FASTFLAG(LuauCompileMoveElisionFix)
LUAU_FASTFLAG(LuauCompileTableFoldFix)
LUAU_FASTFLAG(LuauCoroutineFinally)
LUAU_FASTFLAG(LuauPcallErrorContinuationReentry)

LUAU_FASTINT(LuauRecursionLimit)
LUAU_FASTINT(LuauTypeLengthLimit)
LUAU_FASTINT(LuauParseErrorLimit)
LUAU_FASTINT(LuauCompileLoopUnrollThreshold)
LUAU_FASTINT(LuauCompileLoopUnrollThresholdMaxBoost)
LUAU_FASTINT(LuauCompileInlineThreshold)
LUAU_FASTINT(LuauCompileInlineThresholdMaxBoost)
LUAU_FASTINT(LuauCompileInlineDepth)
LUAU_FASTINT(LuauInlineHitsThreshold)

LUAU_DYNAMIC_FASTFLAG(DebugLuauReportReturnTypeVariadicWithTypeSuffix)
LUAU_DYNAMIC_FASTFLAG(LuauTableMoveTimeoutFix)
LUAU_DYNAMIC_FASTFLAG(LuauOptimizeStringSplit)   
LUAU_DYNAMIC_FASTFLAG(LuauSplitTableLookups)   
LUAU_DYNAMIC_FASTFLAG(LuauTableRobustOom)   
LUAU_DYNAMIC_FASTFLAG(LuauGcHeapShrinkFix) 
LUAU_DYNAMIC_FASTFLAG(LuauOptimizeStringGsub)

namespace vel::luau_flags {

    inline void apply() {
        FFlag::LuauSolverV2.value = VEL_FFLAG_LuauSolverV2;
        FFlag::LuauIntegerType2.value = VEL_FFLAG_LuauIntegerType2;
        FFlag::LuauExportValueSyntax.value = VEL_FFLAG_LuauExportValueSyntax;
        FFlag::DebugLuauNoInline.value = VEL_FFLAG_DebugLuauNoInline;
        FFlag::DebugLuauUserDefinedClasses.value = VEL_FFLAG_DebugLuauUserDefinedClasses;
        FFlag::LuauAllowGlobalDeclarationToBeCalledClass.value = VEL_FFLAG_LuauAllowGlobalDeclarationToBeCalledClass;
        FFlag::LuauSingleTypeOptionalPackReturnsAttributeParens.value = VEL_FFLAG_LuauSingleTypeOptionalPackReturnsAttributeParens;
        FFlag::LuauEmitCallFeedback.value = VEL_FFLAG_LuauEmitCallFeedback;
        FFlag::LuauBytecodeCostModel.value = VEL_FFLAG_LuauBytecodeCostModel;
        FFlag::LuauCompileEmitVectorDouble.value = VEL_FFLAG_LuauCompileEmitVectorDouble;
        FFlag::LuauCompileFastpcall.value = VEL_FFLAG_LuauCompileFastpcall;
        FFlag::DebugLuauTimeTracing.value = VEL_FFLAG_DebugLuauTimeTracing;
        FFlag::LuauIntegerFastcalls.value = VEL_FFLAG_LuauIntegerFastcalls;
        FFlag::LuauIntegerBufferFastcalls.value = VEL_FFLAG_LuauIntegerBufferFastcalls;
        FFlag::LuauCompileMoveElision.value = VEL_FFLAG_LuauCompileMoveElision;
        FFlag::LuauCompileConcatTargetTop.value = VEL_FFLAG_LuauCompileConcatTargetTop;
        FFlag::LuauOptimizeExportTable.value = VEL_FFLAG_LuauOptimizeExportTable;
        FFlag::LuauExportedTypesParticipateInScc.value = VEL_FFLAG_LuauExportedTypesParticipateInScc;
        FFlag::LuauCompileRecursiveAliases.value = VEL_FFLAG_LuauCompileRecursiveAliases;
        FFlag::LuauNewPointerEncode.value = VEL_FFLAG_LuauNewPointerEncode;
        FFlag::LuauFastpcall.value = VEL_FFLAG_LuauFastpcall;
        FFlag::LuauPcallOptimize.value = VEL_FFLAG_LuauPcallOptimize;
        FFlag::LuauGcTraceUdata.value = VEL_FFLAG_LuauGcTraceUdata;
        FFlag::LuauEnumMoreEdges.value = VEL_FFLAG_LuauEnumMoreEdges;
        FFlag::LuauIntegerLibrary.value = VEL_FFLAG_LuauIntegerLibrary;
        FFlag::FixMathNoisePrecision.value = VEL_FFLAG_FixMathNoisePrecision;
        FFlag::LuauEasyStateInit.value = VEL_FFLAG_LuauEasyStateInit;
        FFlag::DebugLuauUserDefinedClassesRuntime.value = VEL_FFLAG_DebugLuauUserDefinedClassesRuntime;
        FFlag::LuauPromoteProto.value = VEL_FFLAG_LuauPromoteProto;
        FFlag::LuauBackedgeHeapCheck.value = VEL_FFLAG_LuauBackedgeHeapCheck;
        FFlag::LuauFastpcallInterrupt.value = VEL_FFLAG_LuauFastpcallInterrupt;
        FFlag::LuauCostModel.value = VEL_FFLAG_LuauCostModel;
        FFlag::LuauCompileCleanBlockDeadClose.value = VEL_FFLAG_LuauCompileCleanBlockDeadClose;
        FFlag::DebugLuauParseExactTables.value = VEL_FFLAG_DebugLuauParseExactTables;   
        FFlag::LuauBufferCage.value = VEL_FFLAG_LuauBufferCage;   
        FFlag::LuauCallLuauTm.value = VEL_FFLAG_LuauCallLuauTm;   
        FFlag::LuauCompileLoopUnrollZero.value = VEL_FFLAG_LuauCompileLoopUnrollZero;   
        FFlag::LuauCompileNoFoldVectorEqW.value = VEL_FFLAG_LuauCompileNoFoldVectorEqW;   
        FFlag::LuauCompileUndoEmitAdjust.value = VEL_FFLAG_LuauCompileUndoEmitAdjust;   
        FFlag::LuauExperimentalIfLocalSyntax.value = VEL_FFLAG_LuauExperimentalIfLocalSyntax;   
        FFlag::LuauFrozenMetaButterfly.value = VEL_FFLAG_LuauFrozenMetaButterfly;   
        FFlag::LuauLoadRemapOptionalUserdata.value = VEL_FFLAG_LuauLoadRemapOptionalUserdata;   
        FFlag::LuauSandboxFreezesVectorMetatable.value = VEL_FFLAG_LuauSandboxFreezesVectorMetatable;   
        FFlag::LuauTableArrayAdjustCheck.value = VEL_FFLAG_LuauTableArrayAdjustCheck;   
        FFlag::LuauTableArrayShrinkOrder.value = VEL_FFLAG_LuauTableArrayShrinkOrder;   
        FFlag::LuauCompileRefactorFeedback.value = VEL_FFLAG_LuauCompileRefactorFeedback;
        FFlag::LuauCompileReuseLocalRegs.value = VEL_FFLAG_LuauCompileReuseLocalRegs;
        FFlag::LuauCompileCallFbRemap.value = VEL_FFLAG_LuauCompileCallFbRemap;
        FFlag::LuauCompileMoveElisionFix.value = VEL_FFLAG_LuauCompileMoveElisionFix;
        FFlag::LuauCompileTableFoldFix.value = VEL_FFLAG_LuauCompileTableFoldFix;
        FFlag::LuauCoroutineFinally.value = VEL_FFLAG_LuauCoroutineFinally;
        FFlag::LuauPcallErrorContinuationReentry.value = VEL_FFLAG_LuauPcallErrorContinuationReentry;

        FInt::LuauRecursionLimit.value = VEL_FINT_LuauRecursionLimit;
        FInt::LuauTypeLengthLimit.value = VEL_FINT_LuauTypeLengthLimit;
        FInt::LuauParseErrorLimit.value = VEL_FINT_LuauParseErrorLimit;
        FInt::LuauCompileLoopUnrollThreshold.value = VEL_FINT_LuauCompileLoopUnrollThreshold;
        FInt::LuauCompileLoopUnrollThresholdMaxBoost.value = VEL_FINT_LuauCompileLoopUnrollThresholdMaxBoost;
        FInt::LuauCompileInlineThreshold.value = VEL_FINT_LuauCompileInlineThreshold;
        FInt::LuauCompileInlineThresholdMaxBoost.value = VEL_FINT_LuauCompileInlineThresholdMaxBoost;
        FInt::LuauCompileInlineDepth.value = VEL_FINT_LuauCompileInlineDepth;
        FInt::LuauInlineHitsThreshold.value = VEL_FINT_LuauInlineHitsThreshold;

        DFFlag::DebugLuauReportReturnTypeVariadicWithTypeSuffix.value = VEL_DFFLAG_DebugLuauReportReturnTypeVariadicWithTypeSuffix;
        DFFlag::LuauTableMoveTimeoutFix.value = VEL_DFFLAG_LuauTableMoveTimeoutFix;
        DFFlag::LuauOptimizeStringSplit.value = VEL_DFFLAG_LuauOptimizeStringSplit;   
        DFFlag::LuauSplitTableLookups.value = VEL_DFFLAG_LuauSplitTableLookups;   
        DFFlag::LuauTableRobustOom.value = VEL_DFFLAG_LuauTableRobustOom;   
        DFFlag::LuauGcHeapShrinkFix.value = VEL_DFFLAG_LuauGcHeapShrinkFix;   
        DFFlag::LuauOptimizeStringGsub.value = VEL_DFFLAG_LuauOptimizeStringGsub;
    }

}
