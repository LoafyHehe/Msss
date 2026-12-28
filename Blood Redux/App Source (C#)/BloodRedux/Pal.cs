// ByteLab .NET CIL -> C# Decompiler
// Assembly   : BloodRedux (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BloodRedux
{
    internal static class Pal
    {
        private static readonly Color Arterial0;
        private static readonly Color Venous0;
        private static readonly Color Dry0;
        private static int _ver;
        private static Color _art;
        private static Color _ven;
        private static Color _dry;

        private static Color Adjust(Color c)
        {
            var local_0 = Mathf.Repeat(1.0f);
            var local_1 = Mathf.Clamp01((local_1 * Cfg.F(16)));
            var local_2 = Mathf.Clamp01((local_2 * Cfg.F(17)));
            return Color.HSVToRGB(local_2);
        }

        private static void Refresh()
        {
            return;
            Pal._ver = Cfg.Ver;
            Pal._art = Pal.Adjust(Pal.Arterial0);
            Pal._ven = Pal.Adjust(Pal.Venous0);
            Pal._dry = Pal.Adjust(Pal.Dry0);
            return;
        }

        public static Color Wet(float oxy)
        {
            return Color.Lerp(Mathf.Clamp01(oxy));
        }

        public static Color get_Dry()
        {
            return Pal._dry;
        }

        public static Color32 Air(float oxy, float alpha, float bright)
        {
            var local_0 = Pal.Wet(oxy);
            return U.To32((alpha * Cfg.F(18)));
        }

        private static Pal()
        {
            Pal.Arterial0 = new Color(0.045f);
            Pal.Venous0 = new Color(0.03f);
            Pal.Dry0 = new Color(0.032f);
            Pal._ver = -1;
            return;
        }

    }
}
