// ByteLab .NET CIL -> C# Decompiler
// Assembly   : MadnessBlood (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BetterBlood.Patches
{
    internal static class NpcImpactPatch
    {
        private static void Postfix(MuscleCollisionBroadcaster __instance, Collision collision)
        {
            var local_0 = new <>c__DisplayClass0_0();
            var local_1 = get_Value();
            if (Object.op_Equality(null)) goto IL_0023;
            if (ImpactBridge.FastEnough(local_1)) goto IL_0025;
            var local_2 = MuscleCollisionBroadcaster.get_puppetMaster();
            if (Object.op_Equality(null)) goto IL_0043;
            if (ImpactBridge.Organic(local_0)) goto IL_0045;
            if (local_2 == local_2) goto IL_004C;
            if (collision.h) goto IL_0050;
            // goto IL_005C
            // IL_0051: ext_0x06
            var local_3 = new (local_0);
            ImpactBridge.Handle(0);
            ImpactBridge.Error(local_1);
            return;
        }

    }
}
