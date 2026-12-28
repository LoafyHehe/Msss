// ByteLab .NET CIL -> C# Decompiler
// Assembly   : MadnessBlood (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BetterBlood.FastMath
{
    public static class Rng
    {
        private static ulong _s0;
        private static ulong _s1;

        private static ulong Next()
        {
            var local_0 = Rng._s0;
            var local_1 = Rng._s1;
            Rng._s0 = local_1;
            local_0 = (local_0 ^ 23);
            Rng._s1 = (local_1 ^ 26);
            return (Rng._s1 + local_1);
        }

        public static float get_value()
        {
            return (40 * 5.960465E-8f);
        }

        public static float Range(float min, float max)
        {
            return (/*stack*/ + (min * Rng.get_value()));
        }

        public static int Range(int min, int max)
        {
            if (max <= min) goto IL_0015;
            return min;
        }

        public static V3 get_onUnitSphere()
        {
            var local_0 = Rng.Range(1.0f);
            var local_1 = Rng.Range(6.2831855f);
            var local_2 = MathF.Sqrt((1.0f - (local_0 * local_0)));
            return new V3(local_0);
        }

        public static V3 get_insideUnitSphere()
        {
            return V3.op_Multiply(MathF.Cbrt(Rng.get_value()));
        }

        public static V2 get_insideUnitCircle()
        {
            var local_0 = Rng.Range(6.2831855f);
            var local_1 = MathF.Sqrt(Rng.get_value());
            return new V2((local_1 * MathF.Sin(local_0)));
        }

        private static Rng()
        {
            Rng._s0 = (/*stack*/ ^ Environment.get_TickCount64());
            Rng._s1 = -4658895280553007687L;
            return;
        }

    }
}
