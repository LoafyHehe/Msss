// ByteLab .NET CIL -> C# Decompiler
// Assembly   : BloodRedux (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BloodRedux
{
    internal static class Atlas
    {
        public const int Variants;
        public static Texture2D Tex;
        public static bool Started;
        public static bool Ready;
        private static Color32> _px;
        private static int _cell;
        private static int _w;
        private static int _step;
        private static CellGen _cur;
        private static bool _dirty;
        private static long _t0;

        public static void Rebuild(int cell)
        {
            if (!Object.op_Inequality(null)) goto IL_0017;
            Atlas._cell = cell;
            Atlas._w = (cell * 8);
            Atlas.Tex = new Texture2D(1);
            var local_0 = (Atlas._w * Atlas._cell);
            Atlas._px = Texture.set_filterMode();
            Atlas.Ready = 0;
            Atlas._step = 0;
            Atlas._cur = null;
            Atlas._dirty = 0;
            Atlas.Started = 1;
            Atlas._t0 = Stopwatch.GetTimestamp(Atlas.Tex);
            Object.Destroy(Atlas.Tex);
            Object.set_hideFlags();
            Texture.set_wrapMode();
            Int32.ToString("Stain texture generation started (cell ");
            MelonLogger.Msg(String.Concat(" px)."));
            return;
        }

        public static void Pump(float budgetMs, float now)
        {
            if (Object.op_Equality(null)) goto IL_0014;
            if (!Atlas.Ready) goto IL_0015;
            return;
            var local_0 = Stopwatch.GetTimestamp();
            var local_1 = ((budgetMs / 1000.0) * Stopwatch.Frequency);
            // goto IL_009C
            if (Atlas._cur) goto IL_0062;
            Atlas._cur = new CellGen(Atlas._px);
            if (!CellGen.get_Done()) goto IL_0091;
            Atlas._cur = null;
            Atlas._step = (Atlas._step + 1);
            Atlas._dirty = 1;
            if ((Stopwatch.GetTimestamp(CellGen.Rows(4)) - local_0) > local_1) goto IL_00A4;
            if (Atlas._step < 8) goto IL_0031;
            if (Atlas._step < 8) goto IL_0114;
            if (!Atlas._dirty) goto IL_0114;
            Atlas._dirty = 0;
            Atlas.Ready = 1;
            var local_2 = (((Stopwatch.GetTimestamp(Texture2D.Apply(Atlas.Tex)) - Atlas._t0) * 1000.0) / Stopwatch.Frequency);
            var local_3 = local_2;
            (Atlas._step * Atlas._cell);
            Texture2D.SetPixels32(Atlas._px);
            "Stain texture ready (";
            Int32.ToString(ref local_3);
            MelonLogger.Msg(String.Concat(" ms wall time, spread over frames)."));
            return;
        }

    }
}
