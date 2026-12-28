// ByteLab .NET CIL -> C# Decompiler
// Assembly   : MadnessBlood (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BetterBlood
{
    internal static class BloodColors
    {
        private static readonly Color> _cache;
        private static readonly HashSet`1<IntPtr> _logged;

        public static Color get_Default()
        {
            return Settings.ParsedBloodColor();
        }

        public static Color For(Collider col, Health rigHealth)
        {
            if (get_Value()) goto IL_0012;
            return BloodColors.get_Default();
            var local_0 = BloodColors.FromCollider(col);
            if (!Object.op_Equality(null)) goto IL_0033;
            if (!Object.op_Inequality(null)) goto IL_0033;
            local_0 = BloodColors.FromRig(rigHealth);
            if (Object.op_Inequality(null)) goto IL_0043;
            // goto IL_0049
            var local_1 = BloodColors.FromSurface(local_0);
            local_1 = BloodColors.get_Default();
            return local_1;
        }

        public static void ClearCache()
        {
            Clear(BloodColors._cache);
            return;
        }

        private static SurfaceData FromCollider(Collider col)
        {
            if (!Object.op_Equality(null)) goto IL_000B;
            return null;
            var local_0 = tok_0x2b000001(col);
            if (!Object.op_Equality(null)) goto IL_0035;
            if (!Object.op_Inequality(null)) goto IL_0035;
            local_0 = tok_0x2b000001(Collider.get_attachedRigidbody());
            if (!Object.op_Equality(null)) goto IL_0045;
            local_0 = tok_0x2b000002(col);
            if (!Object.op_Equality(null)) goto IL_0050;
            return null;
            var local_1 = null;
            local_1 = ImpactProperties.get_surfaceData();
            if (!Object.op_Equality(null)) goto IL_0073;
            local_1 = ImpactProperties.get__cachedSurfaceData();
            return local_1;
        }

        private static SurfaceData FromRig(Health h)
        {
            var local_0 = Health.get__rigManager();
            if (!Object.op_Equality(null)) goto IL_0012;
            return null;
            var local_1 = RigManager.get__avatar();
            if (Object.op_Inequality(null)) goto IL_0024;
            return null;
            return Avatar.get_surfaceData();
        }

        private static Color FromSurface(SurfaceData sd)
        {
            var local_0 = Il2CppObjectBase.get_Pointer();
            if (!TryGetValue(ref local_1)) goto IL_0018;
            return local_1;
            var local_2 = SurfaceData.get_ParicleColorTint();
            var local_1 = BloodColors.Map(local_2);
            if (!(Add(local_0))) goto IL_013D;
            return local_1;
        }

        private static Color Map(Color tint)
        {
            return BloodColors.get_Default();
            if (local_1 < 0.25f) goto IL_006C;
            return BloodColors.get_Default();
            if (local_0 < 0.02f) goto IL_0082;
            return BloodColors.get_Default();
            if (local_0 < 0.2f) goto IL_00A6;
            if (local_0 < 0.45f) goto IL_009F;
            // goto IL_00AB
            // goto IL_00AB
            var local_3 = 0.75f;
            return Color.HSVToRGB(local_3);
        }

        private static BloodColors()
        {
            BloodColors._cache = new ();
            BloodColors._logged = new ();
            return;
        }

    }
}
