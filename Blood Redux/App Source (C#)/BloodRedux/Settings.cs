// ByteLab .NET CIL -> C# Decompiler
// Assembly   : BloodRedux (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BloodRedux
{
    internal static class Settings
    {
        public static string FusionStatus;

        public static int get_Ver()
        {
            return Cfg.Ver;
        }

        public static bool get_Enabled()
        {
            return Cfg.B(0);
        }

        public static QualityLevel get_Quality()
        {
            return Mathf.Clamp(4);
        }

        public static StainRes get_Res()
        {
            return Mathf.Clamp(2);
        }

        public static float get_Density()
        {
            return Cfg.F(1);
        }

        public static int get_MaxStains()
        {
            return Mathf.Clamp(12000);
        }

        public static float get_LifetimeSec()
        {
            return Cfg.F(22);
        }

        public static float get_DetailDist()
        {
            return Cfg.F(27);
        }

        public static bool get_PlayerBlood()
        {
            return Cfg.B(32);
        }

        public static bool get_NetSync()
        {
            return Cfg.B(29);
        }

        public static void Init()
        {
            Cfg.Init();
            return;
        }

        public static void BuildMenu()
        {
            Menu.Build();
            return;
        }

        public static void Tick()
        {
            Time.get_realtimeSinceStartup();
            Menu.Tick(Cfg.Tick(Time.get_realtimeSinceStartup()));
            return;
        }

        private static Settings()
        {
            Settings.FusionStatus = "checking...";
            return;
        }

    }
}
