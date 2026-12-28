// ByteLab .NET CIL -> C# Decompiler
// Assembly   : BloodRedux (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BloodRedux
{
    internal static class Decals
    {
        public const int Capacity;
        private const float DryTime;
        private static readonly float ToneLin;
        private static Dec[] _d;
        private static Vector3> _vert;
        private static Vector2> _uv;
        private static Color32> _col;
        private static Il2CppStructArray`1<int> _tri;
        private static Mesh _mesh;
        private static GameObject _go;
        private static MeshRenderer _mr;
        private static Material _mat;
        private static int _limit;
        private static int _next;
        private static int _ageCur;
        private static int _ancCur;
        private static int _count;
        private static bool _vDirty;
        private static bool _uvDirty;
        private static bool _cDirty;
        private static float _nextV;
        private static float _nextC;
        public static bool Ready;

        public static int get_Count()
        {
            return Decals._count;
        }

        public static bool Init()
        {
            if (!Decals.Ready) goto IL_0009;
            return 1;
            Decals._mat = U.NewMat(2750);
            if (!Object.op_Equality(null)) goto IL_0027;
            return 0;
            Decals._d = new Dec[12000];
            var local_0 = 0;
            // goto IL_004A
            local_0 = (local_0 + 1);
            if (local_0 < 12000) goto IL_003A;
            local_0 = 48000;
            Decals._vert = new Dec(local_0);
            local_0 = 48000;
            Decals._uv = Decals._d;
            local_0 = 48000;
            Decals._col = Decals._mat;
            local_0 = 72000;
            Decals._tri = /*stack*/;
            var local_1 = 0;
            // goto IL_00FC
            var local_2 = (local_1 * 4);
            var local_3 = (local_1 * 6);
            local_1 = (local_1 + 1);
            if (local_1 < 12000) goto IL_0096;
            Decals._mesh = new Mesh(set_Item());
            Decals._go = U.MakeMeshObject(Decals._mat);
            Decals.Ready = 1;
            return 1;
        }

        public static void BindTexture(Texture2D t)
        {
            if (!Object.op_Inequality(null)) goto IL_0018;
            Material.set_mainTexture();
            return;
        }

        public static void SetLimit(int n)
        {
            if (Decals.Ready) goto IL_001D;
            Decals._limit = n;
            Mathf.Clamp(12000);
            return;
            if (n >= Decals._limit) goto IL_003B;
            var local_0 = n;
            // goto IL_0033
            local_0 = (local_0 + 1);
            if (local_0 < 12000) goto IL_0029;
            Decals._limit = n;
            if (Decals._next < Decals._limit) goto IL_0053;
            Decals._next = 0;
            Decals.Free(local_0);
            return;
        }

        public static bool Valid(int s, int ver)
        {
            if (!Decals.Ready) goto IL_0031;
            if (s < 0) goto IL_0031;
            if (s >= 12000) goto IL_0031;
            if (!s.On) goto IL_0031;
            return (s.Ver == ver);
            return 0;
        }

        public static void Clear()
        {
            if (Decals.Ready) goto IL_0008;
            return;
            var local_0 = 0;
            // goto IL_0016
            local_0 = (local_0 + 1);
            if (local_0 < 12000) goto IL_000C;
            Decals._count = 0;
            Decals.FlushNow(Decals.Free(local_0));
            return;
        }

        private static void Free(int s)
        {
            var local_0 = s;
            if (local_0.On) goto IL_0011;
            return;
            local_0.On = 0;
            local_0.Ver = (local_0.Ver + 1);
            local_0.Anchor = null;
            local_0.HasAnchor = 0;
            Decals._count = (Decals._count - 1);
            var local_1 = (s * 4);
            var local_2 = Vector3.get_zero();
            Decals._vDirty = 1;
            set_Item();
            (local_1 + 1);
            set_Item();
            (local_1 + 2);
            set_Item();
            (local_1 + 3);
            set_Item();
            return;
        }

        private static void WriteQuad(int s)
        {
            var local_0 = s;
            var local_1 = (s * 4);
            var local_2 = Vector3.op_Addition(local_0.NOff);
            Decals._vDirty = 1;
            Vector3.op_Subtraction(local_0.Rt);
            set_Item();
            (local_1 + 1);
            Vector3.op_Addition(local_0.Rt);
            set_Item();
            (local_1 + 2);
            Vector3.op_Addition(local_0.Rt);
            set_Item();
            (local_1 + 3);
            Vector3.op_Subtraction(local_0.Rt);
            set_Item();
            return;
        }

        private static void WriteUV(int s, int variant)
        {
            var local_0 = (variant / 8.0f);
            var local_1 = 0.0015f;
            var local_2 = 0.125f;
            var local_3 = (s * 4);
            Decals._uvDirty = 1;
            (local_0 + local_1);
            set_Item();
            (local_3 + 1);
            ((local_0 + local_2) - local_1);
            set_Item();
            (local_3 + 2);
            ((local_0 + local_2) - local_1);
            set_Item();
            (local_3 + 3);
            (local_0 + local_1);
            set_Item();
            return;
        }

        public static int PutRaw(Vector3 c, Vector3 rt, Vector3 up, Vector3 n, int variant, float alpha, float wr, float wg, float wb, ColInfo ci, bool pinned, float now, ref int ver)
        {
            if (Decals.Ready) goto IL_000D;
            return -1;
            var local_0 = Decals._next;
            Decals._next = ((Decals._next + 1) % Decals._limit);
            var local_1 = local_0;
            if (local_1.On) goto IL_0041;
            Decals._count = (Decals._count + 1);
            local_1.On = 1;
            local_1.Ver = (local_1.Ver + 1);
            if (U.EyeOk) goto IL_006D;
            // goto IL_0081
            var local_4 = Vector3.op_Subtraction(U.EyePos);
            var local_2 = Vector3.get_magnitude();
            var local_3 = (0.015f + Mathf.Min((local_2 * 6.0E-4f)));
            n.NOff = Vector3.op_Multiply(local_3);
            local_1.C = c;
            local_1.Pos = c;
            local_1.Rt = rt;
            local_1.Up = up;
            local_1.Born = now;
            local_1.Alpha = (alpha * Cfg.F(18));
            local_1.WR = wr;
            local_1.WG = wg;
            local_1.WB = wb;
            local_1.Pinned = pinned;
            local_1.HasAnchor = 0;
            local_1.Anchor = null;
            if (pinned) goto IL_0147;
            if (!ci) goto IL_0147;
            if (!Object.op_Inequality(null)) goto IL_0147;
            local_1.Anchor = ci.T;
            ci.T.Local = Transform.InverseTransformPoint(c);
            local_1.HasAnchor = 1;
            Decals.UpdateColor(now);
            return local_0;
        }

        public static void Move(int s, int ver, Vector3 c, Vector3 rt, Vector3 up)
        {
            if (Decals.Valid(ver)) goto IL_000A;
            return;
            s.C = c;
            s.Pos = c;
            s.Rt = rt;
            s.Up = up;
            Decals.WriteQuad(s);
            return;
        }

        public static void Rewet(int s, float now, float amt)
        {
            if (s < 0) goto IL_000C;
            if (s < 12000) goto IL_000D;
            return;
            var local_0 = s;
            if (local_0.On) goto IL_001E;
            return;
            now.Born = Mathf.Lerp(amt);
            return;
        }

        private static bool UpdateColor(int s, Dec d, float now)
        {
            var local_0 = (now - d.Born);
            var local_1 = 0.0f;
            if (!Cfg.B(19)) goto IL_0049;
            local_1 = Mathf.Clamp01((240.0f / (0.05f / Mathf.Max(Cfg.F(24)))));
            local_1 = ((local_1 * local_1) * (3.0f - (2.0f * local_1)));
            var local_2 = Settings.get_LifetimeSec();
            var local_3 = 1.0f;
            // goto IL_0000
            local_3 = ((local_0 - local_2) - (1.0f / Mathf.Max(Cfg.F(23))));
            return 0;
            local_3 = ((local_3 * local_3) * (3.0f - (2.0f * local_3)));
            var local_4 = Pal.get_Dry();
            var local_5 = Mathf.Lerp(local_1);
            var local_6 = Mathf.Lerp(local_1);
            var local_7 = U.To32((d.Alpha * local_3));
            var local_8 = (s * 4);
            Decals._cDirty = 1;
            return 1;
        }

        public static void Tick(float now)
        {
            if (Decals.Ready) goto IL_0008;
            return;
            var local_0 = Mathf.Max((Decals._limit / 100));
            var local_1 = 0;
            // goto IL_005D
            Decals._ageCur = ((Decals._ageCur + 1) % Decals._limit);
            var local_2 = Decals._ageCur;
            if (!local_2.On) goto IL_0059;
            if (Decals.UpdateColor(now)) goto IL_0059;
            local_1 = (local_1 + 1);
            if (local_1 < local_0) goto IL_001B;
            var local_3 = 0;
            // goto IL_00F1
            Decals._ancCur = ((Decals._ancCur + 1) % Decals._limit);
            var local_4 = Decals._ancCur;
            if (!local_4.On) goto IL_00ED;
            if (!local_4.HasAnchor) goto IL_00ED;
            if (!Object.op_Equality(null)) goto IL_00B4;
            // goto IL_00ED
            var local_5 = Vector3.op_Subtraction(local_4.Pos);
            local_0 = 9.0E-4f;
            local_3 = (local_3 + 1);
            if (!arg2) goto IL_0145;
            Decals._vDirty = 0;
            Decals._nextV = (now + 0.04f);
            if (!Decals._uvDirty) goto IL_0145;
            Decals._uvDirty = 0;
            if (!Decals._cDirty) goto IL_0175;
            Decals._cDirty = 0;
            Decals._nextC = (now + 0.1f);
            if (!Object.op_Inequality(null)) goto IL_0194;
            Decals.Free(Decals._ageCur);
            Decals.Free(Decals._ancCur);
            Transform.TransformPoint(local_4.Local);
            Vector3.get_sqrMagnitude();
            Decals.Free(Decals._ancCur);
            tok_0x7effffff(16);
            Mesh.set_vertices();
            Mesh.set_uv();
            Mesh.set_colors32();
            Renderer.set_enabled();
            return;
        }

        private static void FlushNow()
        {
            Decals._cDirty = 0;
            Decals._uvDirty = 0;
            Decals._vDirty = 0;
            if (!Object.op_Inequality(null)) goto IL_0057;
            Mesh.set_vertices();
            Mesh.set_uv();
            Mesh.set_colors32();
            Renderer.set_enabled();
            return;
        }

        private static Decals()
        {
            Decals.ToneLin = Mathf.GammaToLinearSpace(0.74f);
            Decals._limit = 800;
            return;
        }

    }
}
