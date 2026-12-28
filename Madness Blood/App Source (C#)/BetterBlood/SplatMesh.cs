// ByteLab .NET CIL -> C# Decompiler
// Assembly   : MadnessBlood (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BetterBlood
{
    internal sealed class SplatMesh
    {
        private readonly V3> _v;
        private readonly V2> _uv;
        private readonly V3> _n;
        private readonly List`1<int> _t;
        private static readonly RectM Disc;
        private static readonly RectM Line;
        private bool _singleSided;

        public int get_VertexCount()
        {
            return get_Count();
        }

        public V3> get_Verts()
        {
            return this._v;
        }

        public V3> get_Normals()
        {
            return this._n;
        }

        public V2> get_Uvs()
        {
            return this._uv;
        }

        public List`1<int> get_Tris()
        {
            return this._t;
        }

        public void Clear()
        {
            this._singleSided = 0;
            Clear(this._v);
            Clear(this._uv);
            Clear(this._n);
            Clear(this._t);
            return;
        }

        public void Splat(float r0, float elong, float speed)
        {
            SplatMesh.Splat(1);
            return;
        }

        public void Splat(float r0, float elong, float speed, bool allowDoubleSided)
        {
            var local_0 = new <>c__DisplayClass19_0();
            local_0.r0 = r0;
            this._singleSided = (allowDoubleSided == 0);
            local_0.a = (local_0.r0 * MathfM.Sqrt(elong));
            local_0.b = (local_0.r0 / MathfM.Sqrt(elong));
            0.0f.tail = MathfM.Clamp(1.6f);
            Rng.Range(18).h = Harmonics.Make((MathfM.Clamp01((speed / 6.0f)) * 0.05f));
            var local_2 = MathfM.Clamp(0.0026f);
            // IL_00E0: ext_0x06
            var local_3 = MathfM.Lerp(MathfM.Clamp01(((elong - 1.0f) / 2.0f)));
            var local_4 = MathfM.Clamp(10);
            var local_7 = 0;
            // goto IL_028C
            var local_8 = (0 + ((SplatMesh.Gauss(1.5707964f) * local_3) * 0.6f));
            var local_10 = (<>c__DisplayClass19_0.<Splat>g__Main|0(local_8) * 0.85f);
            var local_11 = ((0.5f * Rng.Range(1.7f)) * (0.6f + (speed * 0.15f)));
            var local_12 = (0.1f * Rng.Range(0.22f));
            var local_13 = V2.op_Addition(V2.op_Multiply((local_10 + (local_11 * 0.5f))));
            local_7 = (local_7 + 1);
            // IL_0292: ext_0xFF
            var local_5 = MathfM.Clamp(16);
            var local_6 = MathfM.Max(local_0.b);
            var local_14 = 0;
            // goto IL_03A0
            var local_15 = ((local_0.a + (local_0.tail * local_0.r0)) + (SplatMesh.Gauss(1.5707964f) * local_3));
            var local_17 = (local_6 + (local_0.r0 * (Rng.get_value() + (MathfM.Pow(1.6f) * (1.2f + (speed * 0.5f))))));
            var local_18 = (0.05f * Rng.Range(0.22f));
            var local_19 = MathfM.Sqrt(elong);
            if (local_18 < 0.003f) goto IL_0380;
            // goto IL_0381
            local_14 = (local_14 + 1);
            MathfM.Clamp(4.5f);
            ((elong - 1.15f) * 0.7f);
            V2(((local_0.r0 * 0.15f) * (elong - 1.0f)));
            (local_0.r0 * 0.14f);
            new (local_0);
            MathfM.RoundToInt((local_0.r0 * 1600.0f));
            MathfM.Clamp(30);
            SplatMesh.Blob(local_2);
            ((speed - 1.2f) * 1.6f);
            MathfM.FloorToInt((0.4f * Rng.Range(1.2f)));
            MathfM.Cos(local_8);
            V2(MathfM.Sin(local_8));
            (local_11 * 0.5f);
            (Rng.get_value() ^ 0.75f);
            V2.op_Addition(V2.op_Multiply(((local_10 + local_11) + (local_12 * 1.4f))));
            (((1.0f * Rng.Range(1.8f)) * MathfM.Sqrt(elong)) * 0.8f);
            (0.9f * Rng.Range(1.5f));
            SplatMesh.Ellipse2((local_2 * 0.6f));
            MathfM.FloorToInt((Rng.get_value() * (2.0f + (speed * 2.4f))));
            MathfM.Cos(local_15);
            V2(MathfM.Sin(local_15));
            V2.op_Addition(V2.op_Multiply(local_17));
            (local_18 * local_19);
            (local_2 * 0.5f);
            SplatMesh.Ellipse2(MathfM.Min((local_18 * 0.5f)));
            return;
        }

        public void Speck(float r, float elong)
        {
            MathfM.Clamp(3.0f);
            (r * MathfM.Sqrt(elong));
            (r / MathfM.Sqrt(elong));
            (r * 0.25f);
            SplatMesh.Ellipse2(MathfM.Clamp(0.001f));
            return;
        }

        public void Pool(float depth)
        {
            var local_0 = new <>c__DisplayClass21_0();
            Rng.Range(12).h = Harmonics.Make(0.015f);
            1.lobes = Rng.Range(4);
            local_0.la = new Single[local_0.lobes];
            local_0.lw = new Single[local_0.lobes];
            local_0.lh = new Single[local_0.lobes];
            var local_1 = 0;
            // goto IL_00B4
            local_1 = (local_1 + 1);
            if (local_1 < local_0.lobes) goto IL_0069;
            // IL_00C4: ext_0x06
            ((Rng.get_value() * 3.1415927f) * 2.0f);
            Rng.Range(0.8f);
            Rng.Range(0.22f);
            new (local_0);
            SplatMesh.Blob(depth);
            return;
        }

        public void Drip(float length, float width, float seed)
        {
            var local_0 = MathfM.Max((MathfM.CeilToInt((length / 0.008f)) + 1));
            var local_1 = get_Count();
            var local_2 = V2.zero;
            var local_4 = 0;
            // goto IL_027B
            var local_5 = MathfM.Min(length);
            var local_6 = ((seed + 7.0f) + ((MathfM.PerlinNoise((local_5 * 25.0f)) - 0.5f) * 0.002f));
            if (!local_4) goto IL_00A0;
            var local_14 = V2.op_Subtraction(local_2);
            // goto IL_00A5
            var local_8 = V2.down;
            var local_10 = (((1.0f * MathfM.Lerp(MathfM.Clamp01((local_5 / 0.015f)))) * 0.5f) / 0.62f);
            var local_11 = ((1.0f * MathfM.Lerp(MathfM.Clamp01((local_5 / 0.015f)))) * 0.22f);
            var local_15 = new V3(((local_10 / local_11) * 0.25f));
            var local_12 = V3.get_normalized();
            local_15 = new V3(((local_10 / local_11) * 0.25f));
            var local_13 = V3.get_normalized();
            var local_16 = SplatMesh.Line;
            local_16 = SplatMesh.Line;
            local_16 = SplatMesh.Line;
            local_16 = SplatMesh.Line;
            local_16 = SplatMesh.Line;
            local_16 = SplatMesh.Line;
            if (local_4 <= 0) goto IL_0272;
            var local_17 = (local_1 + ((local_4 - 1) * 3));
            var local_18 = (local_1 + (local_4 * 3));
            local_2 = local_7;
            local_4 = (local_4 + 1);
            var local_3 = (width * 0.78f);
            (local_4 * 0.008f);
            ((MathfM.PerlinNoise((local_5 * 6.0f)) - 0.5f) * 0.012f);
            V2(local_5);
            V2.get_normalized();
            V2(local_8.x);
            (0.8f * (0.35f + ((seed + 3.0f) * MathfM.PerlinNoise((local_5 * 9.0f)))));
            V2.op_Subtraction(V2.op_Multiply(local_10));
            RectM.get_xMin();
            new V2(RectM.get_center().y);
            SplatMesh.AddV(SplatMesh.FlipZ(local_12));
            RectM.get_center().x;
            new V2(RectM.get_center().y);
            SplatMesh.AddV(V3.back);
            V2.op_Addition(V2.op_Multiply(local_10));
            RectM.get_xMax();
            new V2(RectM.get_center().y);
            SplatMesh.AddV(SplatMesh.FlipZ(local_13));
            (local_17 + 1);
            SplatMesh.Quad((local_18 + 1));
            (local_17 + 1);
            (local_17 + 2);
            (local_18 + 1);
            SplatMesh.Quad((local_18 + 2));
            V2.op_Addition(new V2((local_3 * 0.25f)));
            (local_3 * 1.15f);
            SplatMesh.Ellipse2((local_3 * 0.45f));
            return;
        }

        private void Ellipse2(V2 c, float rot, float along, float across, float noise, int segs, float height)
        {
            var local_0 = new <>c__DisplayClass23_0();
            local_0.rot = rot;
            local_0.along = along;
            local_0.across = across;
            0.h = Harmonics.Make(0.0f);
            // IL_0034: ext_0x06
            new (local_0);
            SplatMesh.Blob(height);
            return;
        }

        private void Blob(V2 c, Func`2<float, float> radius, int segs, float featherScale, float height)
        {
            var local_0 = get_Count();
            var local_4 = SplatMesh.Disc;
            var local_1 = RectM.get_center();
            var local_2 = (/*stack*/.width * 0.5f);
            var local_3 = (/*stack*/.height * 0.5f);
            var local_5 = 0;
            // goto IL_01D5
            var local_6 = (((local_5 * 3.1415927f) * 2.0f) / segs);
            var local_8 = MathfM.Max(5.0E-4f);
            var local_9 = MathfM.Clamp((local_8 * 0.45f));
            var local_11 = MathfM.Min((local_8 * 0.3f));
            var local_14 = new V3(-1.0f);
            var local_12 = SplatMesh.FlipZ(V3.get_normalized());
            local_14 = new V3(-1.0f);
            var local_13 = SplatMesh.FlipZ(V3.get_normalized());
            local_5 = (local_5 + 1);
            // IL_01DA: ext_0xFF
            var local_15 = 0;
            // goto IL_0229
            var local_16 = ((local_15 + 1) % segs);
            var local_17 = ((local_0 + 1) + (local_15 * 2));
            var local_18 = (local_17 + 1);
            var local_19 = ((local_0 + 1) + (local_16 * 2));
            var local_20 = (local_19 + 1);
            local_15 = (local_15 + 1);
            if (local_15 < segs) goto IL_01E2;
            SplatMesh.AddV(V3.back);
            MathfM.Cos(local_6);
            V2(MathfM.Sin(local_6));
            Invoke(local_6);
            (0.002f + (local_8 * featherScale));
            (local_7.x * local_2);
            V2((local_7.y * local_3));
            (height * 0.85f);
            (local_7.x * local_11);
            (((local_8 - local_9) / MathfM.Max(1.0E-4f)) * 2.5f);
            (local_7.y * local_11);
            (((local_8 - local_9) / MathfM.Max(1.0E-4f)) * 2.5f);
            (local_7.x * 0.85f);
            (local_7.y * 0.85f);
            V2.op_Addition(V2.op_Multiply((local_8 - (local_9 * 0.6f))));
            V2.op_Addition(V2.op_Multiply(0.8f));
            SplatMesh.AddV(local_12);
            V2.op_Addition(V2.op_Multiply((local_8 + (local_9 * 0.4f))));
            V2.op_Addition(local_10);
            SplatMesh.AddV(local_13);
            SplatMesh.Tri(local_19);
            SplatMesh.Quad(local_20);
            return;
        }

        private void AddV(V2 p, V2 uv, float up, V3 normal)
        {
            Add(new V3(up));
            Add(uv);
            Add(normal);
            return;
        }

        private static V3 FlipZ(V3 n)
        {
            return new V3(MathfM.Abs(n.z));
        }

        private void Tri(int a, int b, int c)
        {
            var local_0 = get_Item();
            var local_1 = get_Item();
            var local_2 = get_Item();
            var local_3 = (((local_1.x - local_0.x) * (local_2.y - local_0.y)) - ((local_1.y - local_0.y) * (local_2.x - local_0.x)));
            if (this._singleSided) goto IL_00BC;
            if (!get_Value()) goto IL_00BC;
            Add(a);
            Add(b);
            Add(c);
            Add(a);
            Add(c);
            Add(b);
            return;
            Add(a);
            Add(b);
            Add(c);
            return;
            Add(a);
            Add(c);
            Add(b);
            return;
        }

        private void Quad(int a0, int a1, int b0, int b1)
        {
            SplatMesh.Tri(b1);
            SplatMesh.Tri(b0);
            return;
        }

        public void Apply(Mesh m, Col col)
        {
            var local_0 = get_Count();
            local_0 = local_0;
            var local_1 = /*stack*/;
            local_0 = local_0;
            var local_2 = /*stack*/;
            local_0 = local_0;
            var local_3 = /*stack*/;
            local_0 = local_0;
            var local_4 = /*stack*/;
            var local_6 = 0;
            // goto IL_0095
            local_6 = (local_6 + 1);
            if (local_6 < local_0) goto IL_0032;
            local_0 = get_Count();
            var local_5 = set_Item();
            var local_7 = 0;
            // goto IL_00CE
            local_7 = (local_7 + 1);
            if (local_7 < get_Count()) goto IL_00B2;
            set_Item();
            set_Item();
            set_Item();
            set_Item();
            Mesh.Clear(m);
            Mesh.set_vertices();
            Mesh.set_normals();
            Mesh.set_uv();
            Mesh.set_colors();
            Mesh.set_triangles();
            Mesh.RecalculateBounds(m);
            return;
        }

        private static float Ellipse(float th, float rot, float along, float across)
        {
            var local_0 = MathfM.Cos((th - rot));
            var local_1 = MathfM.Sin((th - rot));
            return ((along * across) / MathfM.Sqrt((SplatMesh.Sq((across * local_0)) + SplatMesh.Sq((along * local_1)))));
        }

        private static float AngleDiff(float a, float b)
        {
            return (MathfM.Repeat(6.2831855f) - 3.1415927f);
        }

        private static float Sq(float x)
        {
            return (x * x);
        }

        private static float Gauss()
        {
            var local_0 = MathfM.Max(Rng.get_value());
            var local_1 = Rng.get_value();
            return (MathfM.Sqrt((-2.0f * MathfM.Log(local_0))) * MathfM.Cos((6.2831855f * local_1)));
        }

        public SplatMesh()
        {
            this._v = new (512);
            this._uv = new (512);
            this._n = new (512);
            this._t = new (2048);
            Object(this);
            return;
        }

        private static SplatMesh()
        {
            SplatMesh.Disc = BloodTextures.CellRect(2);
            SplatMesh.Line = BloodTextures.CellRect(3);
            return;
        }

    }
}
