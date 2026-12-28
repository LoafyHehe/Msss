// ByteLab .NET CIL -> C# Decompiler
// Assembly   : MadnessBlood (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BetterBlood.Patches
{
    internal static class SplatterPatch
    {
        private static bool Prefix(ParticleImpactSpawn __instance)
        {
            var local_0 = (VanillaBlood.BlockSplatter(__instance) == 0);
            var local_1 = /*stack*/;
            local_0 = 1;
            return local_0;
        }

    }
}
