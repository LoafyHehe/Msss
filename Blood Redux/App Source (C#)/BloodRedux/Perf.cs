// ByteLab .NET CIL -> C# Decompiler
// Assembly   : BloodRedux (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BloodRedux
{
    internal static class Perf
    {
        public static float Adapt;
        private static double _avg;
        private static float _nextAdj;

        private static float QMul()
        {
            var local_0 = Settings.get_Quality();
            // goto IL_003A
            return 0.45f;
            return 0.75f;
            return 1.35f;
            return 2.0f;
            return 1.0f;
        }

        public static float get_Spawn()
        {
            return ((/*stack*/ * Settings.get_Density()) * Perf.Adapt);
        }

        public static int get_ParticleCap()
        {
            var local_0 = Settings.get_Quality();
            // goto IL_003A
            return 700;
            return 1500;
            return 4200;
            return 9000;
            return 2800;
        }

        public static int get_RayBudget()
        {
            var local_1 = Settings.get_Quality();
            // goto IL_003F
            var local_0 = 90;
            // goto IL_0045
            local_0 = 150;
            // goto IL_0045
            local_0 = 320;
            // goto IL_0045
            local_0 = 450;
            // goto IL_0045
            local_0 = 230;
            return Mathf.Max((local_0 * Perf.Adapt));
        }

        public static int get_MaxWounds()
        {
            var local_0 = Settings.get_Quality();
            var local_1 = local_2;
            // goto IL_0031
            return 12;
            return 24;
            return 64;
            return 128;
            return 40;
        }

        public static bool get_SecondaryOn()
        {
            return Cfg.B(7);
        }

        public static bool get_RunsOn()
        {
            return (Cfg.F(6) > 0.01f);
        }

        public static void Record(double ms, float now)
        {
            if (Cfg.B(28)) goto IL_0014;
            Perf.Adapt = 1.0f;
            return;
            Perf._avg = ((Perf._avg * 0.97) + (ms * 0.03));
            return;
            Perf._nextAdj = (now + 1.0f);
            Perf.Adapt = Mathf.Max((Perf.Adapt * 0.88f));
            return;
            Perf.Adapt = Mathf.Min((Perf.Adapt * 1.04f));
            return;
        }

        private static Perf()
        {
            Perf.Adapt = 1.0f;
            Perf._avg = 0.5;
            return;
        }

    }
}
