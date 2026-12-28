// ByteLab .NET CIL -> C# Decompiler
// Assembly   : MadnessBlood (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BetterBlood.Patches
{
    internal static class NpcDamagePatch
    {
        private static void Postfix(SubBehaviourHealth __instance, int m, Attack attack)
        {
            var local_0 = new <>c__DisplayClass0_0();
            if (__instance) goto IL_000A;
            return;
            if (SubBehaviourHealth.get_isOrganic()) goto IL_0054;
            if (!get_Value()) goto IL_0052;
            var local_2 = new DefaultInterpolatedStringHandler(1);
            local_0.h = __instance;
            var local_1 = NpcDamagePatch.MusclePart(attack);
            // IL_0070: ext_0x06
            var local_3 = Object.op_Inequality(null);
            // IL_008E: ext_0x15
            DefaultInterpolatedStringHandler.AppendLiteral("MadnessBlood hit skipped (not organic): dmg=");
            Attack.get_damage();
            tok_0x2b000003("0.###");
            MelonLogger.Msg(DefaultInterpolatedStringHandler.ToStringAndClear(ref local_2));
            new (local_0);
            HitBridge.Send(local_3);
            return;
        }

        private static Component MusclePart(SubBehaviourHealth h, int m, Attack attack)
        {
            var local_0 = BehaviourBase.get_puppetMaster();
            if (!Object.op_Equality(null)) goto IL_0019;
            var local_3 = null;
            var local_1 = Attack.get_collider();
            if (!Object.op_Inequality(null)) goto IL_0040;
            if (!IntPtr.op_Equality(Il2CppObjectBase.get_Pointer())) goto IL_0040;
            local_3 = null;
            if (BloodSystem.BodyId(local_1)) goto IL_E96F4A;
            local_0 = local_1;
            var local_2 = (/*stack*/ ^ local_0);
            if (!local_2) goto IL_0052;
            if (get_Length()) goto IL_0056;
            local_3 = null;
            if (m < 0) goto IL_0064;
            if (m < get_Length()) goto IL_0067;
            // goto IL_0068
            local_3 = Muscle.get_transform();
            local_3 = null;
            return local_3;
        }

    }
}
