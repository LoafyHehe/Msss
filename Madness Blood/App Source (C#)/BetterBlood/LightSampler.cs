// ByteLab .NET CIL -> C# Decompiler
// Assembly   : MadnessBlood (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BetterBlood
{
    internal static class LightSampler
    {
        private static Vector3> _dirs;
        private static Color> _results;
        private static bool _broken;
        private static readonly Entry[] _cache;

        public static float Sample(V3 pos, V3 normal, bool shaderIsLit)
        {
            if (shaderIsLit) goto IL_0022;
            if (get_Value()) goto IL_0022;
            if (!get_Value()) goto IL_0022;
            if (!LightSampler._broken) goto IL_0028;
            return 1.0f;
            var local_0 = LightSampler.CacheKey(normal);
            var local_1 = 58;
            var local_2 = Time.get_time();
            var local_3 = pos;
            return local_3.Value;
            var local_4 = LightSampler.SampleNow(normal);
            local_3.Key = local_0;
            local_3.Value = local_4;
            local_3.Time = local_2;
            return local_4;
        }

        private static long CacheKey(V3 p, V3 n)
        {
            var local_2 = MathfM.Abs(arg2);
            var local_3 = MathfM.Abs(n.y);
            var local_4 = MathfM.Abs(n.z);
            if (local_3 >= local_4) goto IL_00A3;
            if (local_2 >= local_4) goto IL_0090;
            if (n.z >= 0.0f) goto IL_008D;
            // goto IL_00B0
            // goto IL_00B0
            if (n.x >= 0.0f) goto IL_00A0;
            // goto IL_00B0
            // goto IL_00B0
        }

        private static float SampleNow(V3 pos, V3 normal)
        {
            if (LightSampler._dirs) goto IL_0013;
            var local_0 = 1;
            LightSampler._dirs = /*stack*/;
            if (LightSampler._results) goto IL_0026;
            local_0 = 1;
            LightSampler._results = /*stack*/;
            var local_1 = 1.0E-5f;
            var local_3 = 1.0f;
            if (V3.get_sqrMagnitude() > 0.01f) goto IL_0087;
            // goto IL_008E
            local_1 = V3.get_normalized();
            var local_2 = Col.op_Implicit(get_Item());
            local_3 = MathfM.Clamp(1.0f);
            get_Value();
            LightSampler._broken = 1;
            local_3 = 1.0f;
            return local_3;
        }

        private static LightSampler()
        {
            LightSampler._cache = new Entry[64];
            return;
        }

    }
}
