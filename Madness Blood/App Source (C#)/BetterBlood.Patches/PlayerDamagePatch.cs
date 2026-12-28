// ByteLab .NET CIL -> C# Decompiler
// Assembly   : MadnessBlood (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BetterBlood.Patches
{
    internal static class PlayerDamagePatch
    {
        private static void Postfix(Player_Health __instance, Attack attack, BodyPart part)
        {
            var local_0 = new <>c__DisplayClass0_0();
            if (Object.op_Equality(null)) goto IL_0017;
            if (!HitBridge.ReceiverHandled(__instance)) goto IL_0018;
            return;
            local_0.h = __instance;
            var local_1 = 1;
            local_1 = HitBridge.IsLocalRig(Health.get__rigManager());
            // IL_0039: ext_0x06
            // IL_0047: ext_0x16
            new (local_0);
            Object.ToString(__instance);
            String.Contains("Head");
            new (part);
            HitBridge.Send(0);
            return;
        }

    }
}
