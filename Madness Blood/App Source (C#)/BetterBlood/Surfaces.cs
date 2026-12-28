// ByteLab .NET CIL -> C# Decompiler
// Assembly   : MadnessBlood (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BetterBlood
{
    internal static class Surfaces
    {
        private static readonly SurfaceKind> _kind;
        private static int _mask;

        public static int get_Mask()
        {
            if (!Surfaces._mask) goto IL_000D;
            return Surfaces._mask;
            var local_0 = 0;
            var local_1 = 0;
            // goto IL_002D
            if (local_1 == 2) goto IL_0029;
            if (Physics.GetIgnoreLayerCollision(local_1)) goto IL_0029;
            local_0 = (1 | (local_1 & 31));
            local_1 = (local_1 + 1);
            if (local_1 < 32) goto IL_0013;
            local_0 = (local_0 & -5);
            if (local_0) goto IL_003E;
            // goto IL_003F
            Surfaces._mask = local_0;
            if (!get_Value()) goto IL_008F;
            return Surfaces._mask;
        }

        public static void Clear()
        {
            Clear(Surfaces._kind);
            return;
        }

        public static SurfaceKind KindOf(Collider c)
        {
            if (!Object.op_Equality(null)) goto IL_000B;
            return 0;
            var local_0 = Il2CppObjectBase.get_Pointer();
            if (!TryGetValue(ref local_1)) goto IL_0023;
            return local_1;
            var local_1 = 0;
            var local_2 = null;
            var local_3 = tok_0x2b00001a(c);
            if (!Object.op_Inequality(null)) goto IL_0040;
            local_2 = Component.get_gameObject();
            // goto IL_005A
            var local_4 = tok_0x2b00001b(c);
            if (!Object.op_Inequality(null)) goto IL_005A;
            local_2 = Component.get_gameObject();
            if (!(Object.op_Inequality(null))) goto IL_012F;
            if (Object.op_Inequality(null)) goto IL_0087;
            if (Object.op_Inequality(null)) goto IL_0087;
            // goto IL_0088
            local_1 = 1;
            if (!(get_Value())) goto IL_012F;
            if (!(Object.op_Equality(null))) goto IL_012F;
            var local_5 = new DefaultInterpolatedStringHandler(4);
            if (get_Count() <= 8192) goto IL_014F;
            return local_1;
        }

        private static Surfaces()
        {
            Surfaces._kind = new ();
            return;
        }

    }
}
