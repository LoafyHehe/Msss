// ByteLab .NET CIL -> C# Decompiler
// Assembly   : BloodRedux (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BloodRedux
{
    internal static class ColCache
    {
        private static readonly ColInfo> _cache;
        private static readonly HashSet`1<string> _logged;
        private static readonly ColInfo _none;

        public static void Clear()
        {
            Clear(ColCache._cache);
            return;
        }

        public static ColInfo Get(Collider col)
        {
            if (!Object.op_Equality(null)) goto IL_000F;
            return ColCache._none;
            var local_0 = IntPtr.op_Explicit(Il2CppObjectBase.get_Pointer());
            if (!TryGetValue(ref local_1)) goto IL_002C;
            return local_1;
            if (get_Count() <= 6000) goto IL_0047;
            var local_1 = ColCache.Build(col);
            return local_1;
        }

        private static bool HasPlayerReceiver(Transform t)
        {
            var local_0 = 0;
            // goto IL_0052
            var local_1 = tok_0x2b000003(t);
            var local_2 = 0;
            // goto IL_003D
            var local_3 = get_Item();
            if (!Object.op_Inequality(null)) goto IL_0039;
            if (!String.op_Equality("PlayerDamageReceiver")) goto IL_0039;
            return 1;
            local_2 = (local_2 + 1);
            if (local_2 < get_Length()) goto IL_000F;
            local_0 = (local_0 + 1);
            if (!Object.op_Inequality(null)) goto IL_0060;
            if (local_0 < 10) goto IL_0004;
            return 0;
        }

        private static ColInfo Build(Collider col)
        {
            var local_0 = new ColInfo();
            local_0.Real = 1;
            local_0.T = Component.get_transform();
            var local_1 = U.PlayerRoot();
            if (!Object.op_Inequality(null)) goto IL_003F;
            if (!Transform.IsChildOf(local_1)) goto IL_003F;
            local_0.Player = 1;
            // goto IL_006A
            if (!Object.op_Inequality(null)) goto IL_0056;
            local_0.Npc = 1;
            // goto IL_006A
            if (!ColCache.HasPlayerReceiver(Component.get_transform())) goto IL_006A;
            local_0.Npc = 1;
            var local_2 = tok_0x2b000005(col);
            if (!Object.op_Equality(null)) goto IL_0081;
            local_2 = tok_0x2b000006(col);
            if (!Object.op_Equality(null)) goto IL_0091;
            local_2 = tok_0x2b000007(col);
            if (!Object.op_Equality(null)) goto IL_00DB;
            var local_5 = Transform.get_parent();
            var local_6 = 0;
            // goto IL_00C3
            local_2 = tok_0x2b000007(local_5);
            local_5 = Transform.get_parent();
            local_6 = (local_6 + 1);
            if (local_6 >= 3) goto IL_00DB;
            if (!Object.op_Inequality(null)) goto IL_00DB;
            if (Object.op_Equality(null)) goto IL_00AC;
            var local_3 = Object.op_Inequality(null);
            if (local_3) goto IL_011F;
            var local_7 = Transform.get_root();
            if (!Object.op_Inequality(null)) goto IL_011F;
            if (Transform.get_childCount() <= 300) goto IL_010F;
            local_3 = 1;
            // goto IL_011F
            local_3 = (get_Length() > 0);
            local_0.Real = local_3;
            var local_4 = U.BodyOf(col);
            if (!Object.op_Inequality(null)) goto IL_014B;
            // goto IL_014C
            (U.ReadBool(0) == 0).Dynamic = 0;
            if (local_0.Real) goto IL_01A5;
            if (ColInfo.get_Body()) goto IL_01A5;
            if (get_Count() >= 30) goto IL_01A5;
            if (!Add(Object.get_name())) goto IL_01A5;
            var local_8 = 4;
            return local_0;
        }

        private static ColCache()
        {
            ColCache._cache = new ();
            ColCache._logged = new ();
            ColCache._none = new ColInfo();
            return;
        }

    }
}
