// ByteLab .NET CIL -> C# Decompiler
// Assembly   : BloodRedux (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BloodRedux
{
    internal static class Runs
    {
        private static readonly Run> _r;
        private static float _last;

        public static void Clear()
        {
            Clear(Runs._r);
            return;
        }

        public static void TryStart(Vector3 p, Vector3 n, ColInfo ci, float D, float wr, float wg, float wb, float alpha, float now)
        {
            if (get_Count() < 40) goto IL_000F;
            return;
            var local_0 = ((0.6f * Mathf.Clamp(1.8f)) * Cfg.F(6));
            U.R((D / 0.015f));
            return;
            var local_1 = Vector3.op_Subtraction(Vector3.op_Multiply(Vector3.Dot(n)));
            Vector3.get_down();
            Vector3.get_down();
            Vector3.get_sqrMagnitude();
            return;
            var local_2 = new Run(Vector3.Normalize(ref local_1));
            local_2.Top = p;
            local_2.Down = local_1;
            local_2.N = n;
            var local_3 = Vector3.Cross(local_1);
            n.Right = Vector3.get_normalized();
            (D / 0.012f).Max = (0.6f * Mathf.Clamp(1.8f));
            0.012f.Speed0 = U.R(0.03f);
            0.0025f.Width = Mathf.Clamp(0.006f);
            local_2.Len = 0.006f;
            local_2.Ci = ci;
            local_2.Wr = (wr * 0.9f);
            local_2.Wg = (wg * 0.9f);
            local_2.Wb = (wb * 0.9f);
            0.92f.Alpha = Mathf.Clamp(1.0f);
            U.R(0.34f);
            (D * 0.22f);
            Add(local_2);
            Runs.UpdateGeom(now);
            return;
        }

        private static void UpdateGeom(Run r, float now)
        {
            var local_0 = (r.Width / 0.19f);
            var local_1 = Mathf.Max((r.Len * 0.5f));
            var local_2 = Vector3.op_Addition(Vector3.op_Multiply((r.Len * 0.5f)));
            var local_3 = Vector3.op_Multiply(local_0);
            var local_4 = Vector3.op_Multiply(local_1);
            if (!Decals.Valid(r.LineVer)) goto IL_0091;
            // goto IL_00CD
            now.LineSlot = Decals.PutRaw(r);
            var local_5 = ((r.Width * 2.6f) / 1.32f);
            var local_6 = Vector3.op_Addition(Vector3.op_Multiply(r.Len));
            var local_7 = Vector3.op_Multiply(local_5);
            var local_8 = Vector3.op_Multiply(local_5);
            if (!Decals.Valid(r.BeadVer)) goto IL_0153;
            Vector3.op_UnaryNegation(r.Down);
            Decals.Move(local_4);
            Vector3.Cross(r.Right);
            Decals.Move(local_8);
            return;
            now.BeadSlot = Decals.PutRaw(r);
            (r.Wr * 0.8f);
            (r.Wg * 0.8f);
            (r.Wb * 0.8f);
            return;
        }

        public static void Tick(float now)
        {
            if (get_Count()) goto IL_0013;
            Runs._last = now;
            return;
            (now - Runs._last);
            return;
            var local_0 = Mathf.Min((now - Runs._last));
            Runs._last = now;
            var local_1 = (get_Count() - 1);
            // goto IL_00F3
            var local_2 = get_Item();
            if (Decals.Valid(local_2.LineVer)) goto IL_0078;
            // goto IL_00EF
            var local_3 = Mathf.Clamp01((1.0f - (local_2.Len / local_2.Max)));
            var local_4 = (((local_2.Speed0 * local_3) * local_3) + 4.0E-4f);
            local_2.Len = (local_2.Len + (local_4 * local_0));
            276498440.Len = arg2;
            // goto IL_00EF
            local_1 = (local_1 - 1);
            RemoveAt(local_1);
            (local_2.Max * 0.995f);
            Runs.UpdateGeom(now);
            RemoveAt(local_1);
            Runs.UpdateGeom(now);
            return;
        }

        private static Runs()
        {
            Runs._r = new ();
            return;
        }

    }
}
