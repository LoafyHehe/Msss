// ByteLab .NET CIL -> C# Decompiler
// Assembly   : MadnessBlood (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BetterBlood.Patches
{
    internal static class PooleeSpawnPatch
    {
        private static void Postfix(Poolee __instance)
        {
            VanillaBlood.OnPooleeSpawn(__instance);
            VanillaBlood.Error(local_0);
            return;
        }

    }
}
