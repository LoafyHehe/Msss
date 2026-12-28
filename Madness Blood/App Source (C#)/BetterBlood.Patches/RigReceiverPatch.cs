// ByteLab .NET CIL -> C# Decompiler
// Assembly   : MadnessBlood (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BetterBlood.Patches
{
    internal static class RigReceiverPatch
    {
        private static void Prefix(PlayerDamageReceiver __instance, Attack attack, ref float __state)
        {
            if (!attack) goto IL_0012;
            if (!Object.op_Inequality(null)) goto IL_002C;
            Attack.get_damage();
            HitBridge.MarkReceiver(PlayerDamageReceiver.get_health());
            return;
        }

        private static void Postfix(PlayerDamageReceiver __instance, Attack attack, float __state, bool __runOriginal)
        {
            if (Object.op_Equality(null)) goto IL_000F;
            if (!attack) goto IL_000F;
            if (__runOriginal) goto IL_0010;
            return;
            var local_0 = new <>c__DisplayClass1_0();
            var local_1 = PlayerDamageReceiver.get_health();
            var local_2 = null;
            if (Object.op_Inequality(null)) goto IL_0031;
            // goto IL_0037
            local_2 = Health.get__rigManager();
            var local_3 = HitBridge.IsLocalRig(local_2);
            var local_5 = PlayerDamageReceiver.get_bodyPart();
            // IL_004E: ext_0x16
            var local_4 = String.Contains("Head");
            local_0.hh = local_1;
            // IL_006E: ext_0x06
            // IL_0081: ext_0x15
            var local_7 = HitBridge.Send(0);
            tok_0x2b000008(__instance);
            Object.ToString(ref local_5);
            new (local_0);
            VanillaBlood.Error(local_7);
            return;
        }

    }
}
