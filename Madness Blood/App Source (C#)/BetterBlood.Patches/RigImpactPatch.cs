// ByteLab .NET CIL -> C# Decompiler
// Assembly   : MadnessBlood (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BetterBlood.Patches
{
    internal static class RigImpactPatch
    {
        private static void Postfix(PlayerDamageReceiver __instance, Collision collision)
        {
            var local_0 = new <>c__DisplayClass0_0();
            var local_1 = (get_Value() * 1.4f);
            if (Object.op_Equality(null)) goto IL_0029;
            if (ImpactBridge.FastEnough(local_1)) goto IL_002E;
            var local_2 = PlayerDamageReceiver.get_bodyPart();
            if (local_2 == 13) goto IL_0048;
            if (local_2 == 16) goto IL_0048;
            if (local_2 == 7) goto IL_0048;
            var local_3 = PlayerDamageReceiver.get_health();
            var local_4 = null;
            if (Object.op_Inequality(null)) goto IL_0068;
            // goto IL_006E
            local_4 = Health.get__rigManager();
            var local_5 = HitBridge.IsLocalRig(local_4);
            if (!local_5) goto IL_008B;
            if (!local_2) goto IL_0089;
            if (local_2 == 4) goto IL_00A5;
            if (local_2 == 11) goto IL_00A5;
            if (local_2 == 14) goto IL_00A5;
            if (local_2 == 12) goto IL_00A5;
            // goto IL_00A6
            var local_6 = 1;
            local_0.hh = local_3;
            // IL_00B4: ext_0x06
            tok_0x2b000008(__instance);
            (local_2 == 15);
            new (local_0);
            ImpactBridge.Handle(local_6);
            ImpactBridge.Error(local_1);
            return;
        }

    }
}
