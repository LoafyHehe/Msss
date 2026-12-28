// ByteLab .NET CIL -> C# Decompiler
// Assembly   : BloodRedux (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BloodRedux
{
    internal static class Pools
    {
        private static readonly Pool> _p;
        private static float _next;

        public static void Clear()
        {
            Clear(Pools._p);
            return;
        }

        private static float Radius(float vol)
        {
            return Mathf.Min(Mathf.Sqrt((vol / 0.005026548f)));
        }

        public static void Feed(Vector3 p, Vector3 n, float vol, float oxy, float now)
        {
            return;
            var local_2 = 0;
            // goto IL_00DD
            var local_3 = get_Item();
            var local_4 = Vector3.op_Subtraction(local_3.C);
            if (Vector3.get_magnitude() > (local_3.Rad + 0.1f)) goto IL_00D9;
            local_3.Vol = (local_3.Vol + vol);
            local_3.Rad = Pools.Radius(local_3.Vol);
            p.C = Vector3.Lerp((Mathf.Clamp01((vol / local_3.Vol)) * 0.3f));
            local_3.Dirty = 1;
            if (local_3.Slot < 0) goto IL_00D8;
            if (!Decals.Valid(local_3.Ver)) goto IL_00D8;
            (vol * Cfg.F(5));
            Vector3.Dot(local_3.N);
            Decals.Rewet(0.12f);
            return;
            local_2 = (local_2 + 1);
            if (get_Count()) goto IL_00EA;
            if (get_Count() < 16) goto IL_0106;
            var local_0 = new Pool(RemoveAt(0));
            local_0.C = p;
            local_0.N = n;
            local_0.Vol = vol;
            local_0.Rad = Pools.Radius(vol);
            0.8f.Asp = U.R(1.25f);
            var local_1 = Pal.Wet(oxy);
            local_0.Wr = (local_1.r * 0.8f);
            local_0.Wg = (local_1.g * 0.8f);
            local_0.Wb = (local_1.b * 0.8f);
            local_0.Ax = Impacts.RandTangent(n);
            local_0.Dirty = 1;
            Add(local_0);
            return;
        }

        public static void Tick(float now)
        {
            if (now < Pools._next) goto IL_001B;
            if (!get_Count()) goto IL_001B;
            if (Atlas.Ready) goto IL_001C;
            return;
            Pools._next = (now + 0.3f);
            var local_0 = 0;
            // goto IL_0121
            var local_1 = get_Item();
            if (!(local_1.Dirty)) goto IL_011D;
            local_1.Dirty = 0;
            local_1.Shown = local_1.Rad;
            var local_2 = (local_1.Rad / 0.58f);
            var local_3 = Vector3.op_Multiply((local_2 * local_1.Asp));
            var local_4 = Vector3.op_Multiply((local_2 / local_1.Asp));
            if (local_1.Slot < 0) goto IL_00E2;
            if (!Decals.Valid(local_1.Ver)) goto IL_00E2;
            // goto IL_011D
            now.Slot = Decals.PutRaw(local_1);
            local_0 = (local_0 + 1);
            // IL_012D: ext_0xFE
            Vector3.Cross(local_1.Ax);
            Decals.Move(local_4);
            get_Count();
            return;
        }

        private static Pools()
        {
            Pools._p = new ();
            return;
        }

    }
}
