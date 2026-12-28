// ByteLab .NET CIL -> C# Decompiler
// Assembly   : RagdollPlayer (1.3.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace RagdollPlayer
{
    public static class FootstepSFXPatches
    {
        public static bool PlayStep(FootstepSFX __instance)
        {
            if (!RagdollPlayerMod.DisableFootstep(__instance)) goto IL_000A;
            return 0;
            return 1;
        }

    }
}
