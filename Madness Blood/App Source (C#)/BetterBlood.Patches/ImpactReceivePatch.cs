// ByteLab .NET CIL -> C# Decompiler
// Assembly   : MadnessBlood (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BetterBlood.Patches
{
    internal static class ImpactReceivePatch
    {
        private static void Prefix(Attack attack)
        {
            if (!VanillaBlood.get_Active()) goto IL_000A;
            if (attack) goto IL_000C;
            var local_0 = Type_1208066();
            if (!VanillaBlood.IsBody()) goto IL_0024;
            VanillaBlood.Record(Attack.get_origin());
            VanillaBlood.Error(local_0);
            return;
        }

    }
}
