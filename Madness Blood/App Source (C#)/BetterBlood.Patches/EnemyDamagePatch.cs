// ByteLab .NET CIL -> C# Decompiler
// Assembly   : MadnessBlood (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BetterBlood.Patches
{
    internal static class EnemyDamagePatch
    {
        private static void Postfix(Enemy_Health __instance, Attack attack, BodyPart part)
        {
            var local_0 = new <>c__DisplayClass0_0();
            if (!Object.op_Equality(null)) goto IL_0010;
            return;
            local_0.h = __instance;
            // IL_0019: ext_0x06
            // IL_0027: ext_0x16
            // IL_0045: ext_0x15
            new (local_0);
            Object.ToString(__instance);
            String.Contains("Head");
            HitBridge.Send(0);
            return;
        }

    }
}
