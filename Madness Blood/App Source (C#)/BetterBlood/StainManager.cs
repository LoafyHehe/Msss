// ByteLab .NET CIL -> C# Decompiler
// Assembly   : MadnessBlood (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BetterBlood
{
    internal sealed class StainManager
    {
        private readonly Stain> _active;
        private readonly V3> _wv;
        private readonly V3> _wn;
        private readonly Recent[] _recent;
        private int _recentNext;
        private int _newThisFrame;
        private const int NewPerFrame;
        private const int MaxLiveDrips;
        private readonly Stain> _free;
        private readonly Stain> _pools;
        private GameObject _root;
        private int _layer;
        private readonly SplatMesh _build;
        private readonly StainBatches _baked;
        private readonly V2> _quv;
        private readonly List`1<int> _qt;
        private readonly List`1<Cover>> _cover;
        private const float CoverCell;
        private float _nextCoverSweep;
        private int <Skipped>k__BackingField;
        private readonly V2> _cuv;
        private readonly List`1<int> _ct;
        private readonly List`1<int> _ct2;
        private readonly V3[] _edgeN;
        private readonly float[] _edgeD;
        private readonly Dictionary`2<int, int> _remap;
        private readonly V3> _cv2;
        private readonly V3> _cn2;
        private readonly V2> _cuv2;
        private const float ArtMinR;
        private const float RopeMinR;
        private const float RopeMaxR;
        private readonly List`1<long> _sweepKeys;

        public int get_Skipped()
        {
            return this.<Skipped>k__BackingField;
        }

        private void set_Skipped(int value)
        {
            this.<Skipped>k__BackingField = value;
            return;
        }

        public int get_Count()
        {
            return (get_Count() + StainBatches.get_Count());
        }

        public string Describe()
        {
            return DefaultInterpolatedStringHandler.ToStringAndClear(ref local_0);
        }

        private Transform get_Root()
        {
            if (!Object.op_Equality(null)) goto IL_001E;
            this._root = new GameObject("MadnessBlood_Stains");
            return GameObject.get_transform();
        }

        public void Clear()
        {
            var local_0 = GetEnumerator(this._active);
            // goto IL_002F
            var local_1 = get_Current();
            if (!Object.op_Inequality(null)) goto IL_002F;
            if (MoveNext(ref local_0)) goto IL_000E;
            // IL_003C: ext_0x16
            var local_2 = GetEnumerator(this._free);
            // goto IL_0077
            var local_3 = get_Current();
            if (!Object.op_Inequality(null)) goto IL_0077;
            if (MoveNext(ref local_2)) goto IL_0056;
            // IL_0084: ext_0x16
            if (!Object.op_Inequality(null)) goto IL_00E0;
            this._root = null;
            Object.Destroy(local_1.Go);
            IDisposable.Dispose(5);
            Object.Destroy(local_3.Go);
            IDisposable.Dispose(5);
            Clear(this._active);
            Clear(this._free);
            Clear(this._pools);
            StainBatches.Clear(this._baked);
            Clear(this._cover);
            Object.Destroy(this._root);
            return;
        }

        public void RefreshMaterials()
        {
            var local_0 = GetEnumerator(this._active);
            // goto IL_0053
            var local_1 = get_Current();
            if (Object.op_Equality(null)) goto IL_0053;
            if (BloodMaterials.StainFor(Col.op_Implicit(local_1.Color))) goto IL_003D;
            BloodMaterials.StainFor(Col.op_Implicit(local_1.Color));
            var local_2 = BloodMaterials.StainMat;
            if (!Object.op_Inequality(null)) goto IL_0053;
            if (MoveNext(ref local_0)) goto IL_000E;
            // IL_0060: ext_0x16
            var local_3 = GetEnumerator(this._free);
            // goto IL_00B0
            var local_4 = get_Current();
            if (!Object.op_Inequality(null)) goto IL_00B0;
            if (!Object.op_Inequality(null)) goto IL_00B0;
            if (MoveNext(ref local_3)) goto IL_007A;
            // IL_00BD: ext_0x16
            Renderer.set_sharedMaterial();
            IDisposable.Dispose(5);
            Renderer.set_sharedMaterial();
            IDisposable.Dispose(5);
            StainBatches.RefreshMaterials(this._baked);
            return;
        }

        public Stain Splat(V3 point, V3 normal, V3 tangentDir, float radius, float elong, float speed, Transform parent, float light, Col color)
        {
            var local_0 = BloodTextures.Key(color);
            if (!Object.op_Equality(null)) goto IL_0027;
            return StainManager.StoreSplat(local_0);
            var local_2 = (get_Count() - 1);
            // goto IL_0136
            var local_3 = get_Item();
            if (local_3.Kind) goto IL_0132;
            if (local_3.Parented) goto IL_0132;
            if (Object.op_Inequality(null)) goto IL_0132;
            var local_4 = ((local_3.Radius * local_3.Scale) * 0.5f);
            var local_5 = V3.op_Subtraction(point);
            (1.0f * ((0.25f * radius) + (local_3.Radius / MathfM.Max(0.001f)))).Scale = MathfM.Min(1.8f);
            return local_3;
            local_2 = (local_2 - 1);
            if (local_2 < 0) goto IL_014E;
            // IL_014B: ext_0xFF
            var local_1 = StainManager.Take(this);
            local_1.Kind = 0;
            local_1.Point = point;
            local_1.Normal = normal;
            local_1.Radius = radius;
            local_1.Stretch = elong;
            local_1.Scale = 1.0f;
            parent.Parented = Object.op_Inequality(null);
            // goto IL_01D9
            return local_1;
        }

        private Stain StoreSplat(V3 point, V3 normal, V3 tangentDir, float radius, float elong, float speed, float light, Col color, int key)
        {
            var local_0 = (radius < 0.008f);
            if (local_0) goto IL_0017;
            // goto IL_0019
            if (48 < 24) goto IL_001D;
            return null;
            var local_1 = Time.get_time();
            var local_13 = 0;
            // goto IL_00A6
            var local_14 = this;
            if ((local_1 - local_14.T) > 3.0f) goto IL_00A0;
            if (local_14.R < radius) goto IL_00A0;
            var local_15 = V3.op_Subtraction(point);
            if (V3.get_sqrMagnitude() > ((local_14.R * local_14.R) * 0.3f)) goto IL_00A0;
            if (V3.Dot(normal) < 0.9f) goto IL_00A0;
            return null;
            local_13 = (local_13 + 1);
            var local_2 = MathfM.Clamp(4.5f);
            if (local_0) goto IL_00D7;
            // goto IL_00DF
            if (!StainManager.Covered(key)) goto IL_00FC;
            var local_16 = StainManager.get_Skipped();
            return null;
            if (get_Value()) goto IL_011E;
            if (local_0) goto IL_0114;
            local_0 = 0.03f;
            // goto IL_011F
            var local_3 = 0;
            var local_4 = (radius < 0.018f);
            if (local_0) goto IL_0169;
            if (!get_Value()) goto IL_0169;
            if (local_4) goto IL_0150;
            // goto IL_016A
            if (BloodTextures.get_SmallArt() <= 0) goto IL_0166;
            // goto IL_016A
            // goto IL_016A
            var local_5 = 0;
            if (!local_5) goto IL_0172;
            local_3 = 1;
            if (local_3) goto IL_01A5;
            if (!local_0) goto IL_0194;
            // goto IL_01A5
            var local_6 = V3.op_UnaryNegation(normal);
            var local_7 = tangentDir;
            local_3 = 1.0E-4f;
            local_7 = V3.Cross(V3.right);
            local_15 = V3.op_Subtraction(V3.op_Multiply(V3.Dot(local_6)));
            local_7 = V3.get_normalized();
            if (V3.get_sqrMagnitude() >= 0.5f) goto IL_0200;
            if (MathfM.Abs(normal.y) < 0.9f) goto IL_0215;
            // goto IL_021A
            local_15 = V3.Cross(V3.up);
            local_7 = V3.get_normalized();
            var local_8 = V3.Cross(local_6);
            this._layer = ((this._layer + 1) % 12);
            var local_9 = V3.op_Addition(V3.op_Multiply((0.0035f + (this._layer * 1.2E-4f))));
            if (!(local_5)) goto IL_03AE;
            var local_17 = BloodTextures.PickArt(local_4);
            var local_18 = MathfM.Cos(Rng.Range(6.2831855f));
            var local_19 = MathfM.Sin(Rng.Range(6.2831855f));
            var local_20 = (MathfM.Sqrt(local_2) * radius);
            var local_21 = (radius / MathfM.Sqrt(local_2));
            var local_22 = V3.op_Addition(V3.op_Multiply((local_19 * local_20)));
            var local_23 = V3.op_Subtraction(V3.op_Multiply((local_19 * local_21)));
            var local_24 = (Rng.get_value() < 0.5f);
            var local_25 = local_17.Uv;
            if (!local_24) goto IL_033E;
            if (local_24) goto IL_0350;
            // goto IL_0358
            var local_10 = this._quv;
            var local_11 = this._qt;
            // goto IL_0561
            if (!(local_3)) goto IL_0476;
            if (!local_0) goto IL_0406;
            var local_30 = BloodTextures.CellRect(2);
            var local_31 = 1.3249999f;
            var local_26 = 0.0f;
            var local_27 = 0.0f;
            var local_28 = ((local_2 / MathfM.Sqrt(MathfM.Min(3.0f))) * local_31);
            var local_29 = ((local_2 * MathfM.Sqrt(MathfM.Min(3.0f))) * local_31);
            // goto IL_044A
            local_30 = BloodTextures.GetShape(BloodTextures.PickShape(speed)).Uv;
            var local_32 = radius;
            local_26 = (BloodTextures.GetShape(BloodTextures.PickShape(speed)).Cx * local_32);
        }

        private bool ClipToSurface(V3 p, V3 n, V3 rt, V3 up, V2> uvs, List`1<int> tris)
        {
            var local_0 = 0.0f;
            var local_5 = 0;
            // goto IL_004B
            var local_6 = V3.op_Subtraction(p);
            local_6 = V3.op_Subtraction(V3.op_Multiply(V3.Dot(n)));
            local_0 = MathfM.Max(V3.get_sqrMagnitude());
            local_5 = (local_5 + 1);
            if (local_5 < get_Count()) goto IL_000B;
            var local_1 = MathfM.Sqrt(local_0);
            return 0;
            var local_2 = (0.012f + (local_1 * 0.08f));
            var local_3 = 0;
            var local_7 = 0;
            // goto IL_026F
            var local_8 = ((local_7 * 3.1415927f) / 4.0f);
            var local_9 = V3.op_Addition(V3.op_Multiply(MathfM.Sin(local_8)));
            if (StainManager.HasSurface(local_2)) goto IL_0269;
            var local_10 = local_9;
            var local_11 = -1.0f;
            if (!(Physics.Raycast(1))) goto IL_01A4;
            if (!Object.op_Equality(null)) goto IL_01A4;
            var local_14 = V3.op_Implicit(RaycastHit.get_normal());
            local_14 = V3.op_Subtraction(V3.op_Multiply(V3.Dot(n)));
            local_14 = V3.get_normalized();
            var local_15 = V3.Dot(local_14);
            local_10 = local_14;
            local_11 = local_15;
            var local_16 = 0.0f;
            var local_17 = local_1;
            var local_18 = 0;
            // goto IL_01F1
            var local_19 = ((local_16 + local_17) * 0.5f);
            if (!StainManager.HasSurface(local_2)) goto IL_01E7;
            local_16 = local_19;
            // goto IL_01EB
            local_17 = local_19;
            local_18 = (local_18 + 1);
            if (local_18 < 5) goto IL_01BC;
            local_11 = local_16;
            var local_13 = 0;
            var local_20 = 0;
            // goto IL_0240
            local_0 = local_20;
            // goto IL_0238
            local_13 = 0;
            local_20 = (local_20 + 1);
            if (local_20 >= local_3) goto IL_0249;
            if (!local_13) goto IL_0202;
            if (local_13) goto IL_0269;
            local_3 = (local_3 + 1);
            local_7 = (local_7 + 1);
            local_2 = 8;
            // IL_0274: ext_0xFF
            if (local_3) goto IL_027C;
            return 0;
            var local_21 = 0;
            // goto IL_0343
            var local_22 = 0;
            // goto IL_0312
            local_22 = (local_22 + 3);
            if (local_22 < get_Count()) goto IL_02C4;
            local_21 = (local_21 + 1);
            var local_4 = 0;
            var local_23 = 0;
            // goto IL_0417
            var local_24 = get_Item();
            if (TryGetValue(ref local_25)) goto IL_0402;
            local_4 = (local_4 + 1);
            var local_25 = local_4;
        }

        private static bool HasSurface(V3 q, V3 n, float depth)
        {
            return Physics.Raycast(1);
        }

        private void ClipTri(int a, int b, int c, V3 p, V3 en, float ed)
        {
            var local_0 = (V3.Dot(en) - ed);
            var local_1 = (V3.Dot(en) - ed);
            var local_2 = (V3.Dot(en) - ed);
            var local_3 = (((local_0 > 0.0f) + (local_1 > 0.0f)) + (local_2 > 0.0f));
            get_Item();
            V3.op_Subtraction(p);
            get_Item();
            V3.op_Subtraction(p);
            get_Item();
            V3.op_Subtraction(p);
            return;
            if (local_3) goto IL_00A2;
            Add(a);
            Add(b);
            Add(c);
            return;
            var local_4 = (local_3 == 2);
            // goto IL_00B9
            local_0 = local_1;
            local_1 = local_2;
            local_2 = local_0;
            if ((local_0 > 0.0f) == local_4) goto IL_00AA;
            var local_5 = StainManager.Cut((local_0 / (local_0 - local_1)));
            var local_6 = StainManager.Cut((local_0 / (local_0 - local_2)));
            if (!local_4) goto IL_0126;
            (local_1 > 0.0f);
            (local_2 > 0.0f);
            Add(a);
            Add(local_5);
            Add(local_6);
            return;
            Add(local_5);
            Add(b);
            Add(c);
            Add(local_5);
            Add(c);
            Add(local_6);
            return;
        }

        private int Cut(int a, int b, float t)
        {
            var local_2 = V3.op_Addition(V3.op_Multiply(t));
            var local_0 = get_Item();
            var local_1 = get_Item();
            return (get_Count() - 1);
        }

        private void TryRopes(V3 p, V3 n, float r, int key, float light, Col color, float now)
        {
            if (r < 0.005f) goto IL_0010;
            return;
            var local_0 = 0;
            if (Rng.get_value() < 0.35f) goto IL_0022;
            // goto IL_0023
            var local_1 = 2;
            var local_2 = -1;
            var local_3 = -1;
            var local_4 = 3.4028235E38f;
            var local_5 = 3.4028235E38f;
            var local_6 = 0;
            // goto IL_0149
            var local_7 = this;
            var local_8 = V3.op_Subtraction(p);
            var local_9 = V3.Dot(n);
            if (local_9 > 0.01f) goto IL_0143;
            if (local_9 < -0.01f) goto IL_0143;
            var local_12 = V3.op_Subtraction(V3.op_Multiply(local_9));
            var local_10 = V3.get_magnitude();
            var local_11 = MathfM.Min(((local_7.R + r) * 3.5f));
            if (local_10 < ((local_7.R + r) * 0.7f)) goto IL_0143;
            if (local_10 > local_11) goto IL_0143;
            local_3 = local_2;
            local_5 = local_4;
            local_2 = local_6;
            local_4 = local_10;
            // goto IL_0143
            local_3 = local_6;
            local_5 = local_10;
            local_6 = (local_6 + 1);
            // IL_0155: ext_0xFF
            if (local_2 < 0) goto IL_0193;
            if (!StainManager.Rope(color)) goto IL_0193;
            local_0 = (local_0 + 1);
            if (local_0 >= local_1) goto IL_01CD;
            if (local_3 < 0) goto IL_01CD;
            StainManager.Rope(color);
            (now - local_7.T);
            V3.Dot(n);
            return;
        }

        private bool Rope(V3 a, float ra, V3 b, float rb, V3 n, int key, float light, Col color)
        {
            if (this._newThisFrame < 48) goto IL_000C;
            return 0;
            var local_0 = V3.op_Subtraction(a);
            local_0 = V3.op_Subtraction(V3.op_Multiply(V3.Dot(n)));
            var local_1 = V3.get_magnitude();
            return 0;
            var local_2 = V3.op_Division(local_1);
            if (!Physics.Raycast(1)) goto IL_009A;
            if (!Object.op_Inequality(null)) goto IL_009C;
            return 0;
            var local_4 = V3.op_Addition(V3.op_Multiply((ra * 0.35f)));
            var local_5 = V3.op_Subtraction(V3.op_Multiply((rb * 0.35f)));
            var local_6 = MathfM.Max(V3.Dot(local_2));
            var local_7 = V3.Cross(V3.op_UnaryNegation(n));
            var local_8 = V3.op_Multiply(0.0033f);
            var local_9 = (0.4f * Rng.Range(0.6f));
            var local_10 = (0.4f * Rng.Range(0.6f));
            var local_11 = (0.14f * Rng.Range(0.65f));
            var local_12 = (-0.08f * Rng.Range(0.08f));
            var local_13 = (Rng.get_value() * 6.283f);
            var local_14 = BloodTextures.CellRect(3);
            var local_16 = 0;
            // goto IL_02EC
            var local_17 = (local_16 / 8.0f);
            var local_18 = MathfM.Pow(0.7f);
            var local_19 = (local_9 + ((local_10 - local_9) * local_17));
            local_19 = (local_19 + ((local_11 - local_19) * local_18));
            local_19 = (local_19 * (1.0f + ((0.18f * MathfM.Sin(((local_17 * 9.0f) + local_13))) * local_18)));
            local_19 = MathfM.Max(0.0012f);
            var local_20 = V3.op_Addition(local_8);
            local_16 = (local_16 + 1);
            // IL_02F2: ext_0xFF
            var local_15 = get_Value();
            var local_21 = 0;
            // goto IL_03C7
            var local_22 = (local_21 * 2);
            var local_23 = (local_22 + 1);
            var local_24 = (local_22 + 2);
            var local_25 = (local_22 + 3);
            if (!local_15) goto IL_03C1;
            local_21 = (local_21 + 1);
            if (8) goto IL_30003CF;
            if (StainBatches.Add(StainManager.get_Root())) goto IL_0409;
            return 0;
            this._newThisFrame = (this._newThisFrame + 1);
            return 1;
        }

        private void MakeRoom()
        {
            var local_0 = MathfM.Max(get_Value());
            if ((get_Count() + StainBatches.get_Count()) < local_0) goto IL_0039;
            if (StainBatches.EvictOldest(this._baked)) goto IL_0012;
            return;
        }

        private bool BakeLive(Stain s)
        {
            if (!s.LocalV) goto IL_001F;
            if (!s.LocalV.Length) goto IL_001F;
            if (!Object.op_Equality(null)) goto IL_0021;
            return 0;
            var local_0 = Transform.get_localToWorldMatrix();
            var local_5 = V3.op_Division(MathfM.Max(1.0E-12f));
            var local_6 = V3.op_Division(MathfM.Max(1.0E-12f));
            var local_7 = V3.op_Division(MathfM.Max(1.0E-12f));
            var local_8 = new (s.LocalUV.Length);
            var local_9 = new (s.LocalT);
            var local_11 = 0;
            // goto IL_01D9
            var local_2 = local_11;
            var local_3 = local_11;
            var local_14 = V3.op_Addition(V3.op_Multiply(local_13.z));
            var local_1 = tok_0x6f020000(local_11);
            local_11 = (s.LocalUV + 1);
            if (local_11 == s.LocalV.Length) goto IL_01E5;
            var local_10 = StainBatches.Add(StainManager.get_Root());
            if (local_10) goto IL_022A;
            return 0;
            return 1;
        }

        private void AddQuad(V3 origin, V3 rt, V3 up, V3 normal, float cx, float cy, float hx, float hy, RectM uv)
        {
            var local_0 = V3.op_Addition(V3.op_Multiply(cy));
            var local_1 = V3.op_Multiply(hx);
            var local_2 = V3.op_Multiply(hy);
            var local_3 = 0;
            // goto IL_0131
            local_3 = (local_3 + 1);
            if (local_3 < 4) goto IL_0120;
            if (!get_Value()) goto IL_01D1;
            Clear(this._quv);
            Clear(this._qt);
            V3.op_Addition(V3.op_Multiply(cx));
            V3.op_Subtraction(local_1);
            Add(V3.op_Subtraction(local_2));
            RectM.get_xMin();
            Add(new V2(RectM.get_yMin()));
            V3.op_Addition(local_1);
            Add(V3.op_Subtraction(local_2));
            RectM.get_xMax();
            Add(new V2(RectM.get_yMin()));
            V3.op_Addition(local_1);
            Add(V3.op_Addition(local_2));
            RectM.get_xMax();
            Add(new V2(RectM.get_yMax()));
            V3.op_Subtraction(local_1);
            Add(V3.op_Addition(local_2));
            RectM.get_xMin();
            Add(new V2(RectM.get_yMax()));
            Add(normal);
            Add(0);
            Add(2);
            Add(1);
            Add(0);
            Add(3);
            Add(2);
            Add(0);
            Add(1);
            Add(2);
            Add(0);
            Add(2);
            Add(3);
            return;
        }

        private static long CoverKey(int x, int y, int z)
        {
            // Empty CIL body (IL bytes: 33)
        }

        private void AddCover(BakedStain s, V3 p, V3 n, float r, int key)
        {
            if (!s) goto IL_000C;
            return;
            new Cover().P = p;
            new Cover().N = n;
            new Cover().R = r;
            new Cover().Key = key;
            new Cover().S = s;
            var local_0 = new Cover();
            var local_1 = MathfM.FloorToInt(((p.x + r) / 0.25f));
            var local_2 = MathfM.FloorToInt(((p.y - r) / 0.25f));
            var local_3 = MathfM.FloorToInt(((p.y + r) / 0.25f));
            var local_4 = MathfM.FloorToInt(((p.z - r) / 0.25f));
            var local_5 = MathfM.FloorToInt(((p.z + r) / 0.25f));
            var local_6 = MathfM.FloorToInt(((p.x - r) / 0.25f));
            // goto IL_011F
            var local_7 = local_2;
            // goto IL_0114
            var local_8 = local_4;
            // goto IL_0108
            var local_9 = StainManager.CoverKey(local_8);
            if (TryGetValue(ref local_10)) goto IL_00FA;
            var local_10 = new (4);
            local_8 = (local_8 + 1);
            if (local_8 <= local_5) goto IL_00C6;
            local_7 = (local_7 + 1);
            if (local_7 <= local_3) goto IL_00C0;
            local_6 = (local_6 + 1);
            if (local_6 <= local_1) goto IL_00BB;
            set_Item();
            Add(local_0);
            return;
        }

        private bool Covered(V3 p, V3 n, float r, int key)
        {
            var local_0 = StainManager.CoverKey(MathfM.FloorToInt((p.z / 0.25f)));
            if (TryGetValue(ref local_1)) goto IL_004B;
            return 0;
            var local_2 = (get_Count() - 1);
            // goto IL_0115
            var local_3 = get_Item();
            if (!local_3.S.Dead) goto IL_0093;
            // goto IL_0111
            if (n < r) goto IL_0111;
            if (V3.Dot(n) < 0.85f) goto IL_0111;
            var local_4 = V3.op_Subtraction(local_3.P);
            var local_5 = V3.Dot(local_3.N);
            if (local_5 > 0.015f) goto IL_0111;
            if (local_5 < -0.015f) goto IL_0111;
            var local_6 = V3.op_Subtraction(V3.op_Multiply(local_5));
            return 1;
            local_2 = (local_2 - 1);
            return 0;
        }

        private void SweepCover(float now)
        {
            return;
            this._nextCoverSweep = (now + 15.0f);
            var local_0 = GetEnumerator(this._cover);
            // goto IL_0084
            var local_1 = get_Current();
            if (<>c.<>9__58_0) goto IL_005E;
            // IL_004D: ext_0x06
            <>c.<>9__58_0 = new (local_0);
            RemoveAll(new (local_0));
            if (get_Count()) goto IL_0084;
            if (MoveNext(ref local_0)) goto IL_0030;
            // IL_0091: ext_0x16
            var local_2 = GetEnumerator(this._sweepKeys);
            // goto IL_00C0
            var local_3 = get_Current();
            Remove(local_3);
            if (MoveNext(ref local_2)) goto IL_00AB;
            // IL_00CD: ext_0x16
            Clear(this._sweepKeys);
            get_Value();
            Add(get_Key());
            IDisposable.Dispose(5);
            IDisposable.Dispose(5);
            return;
        }

        public void Feed(V3 point, V3 normal, float units, float light, Col color)
        {
            var local_0 = BloodTextures.Key(color);
            var local_1 = ((0.0022f * units) * get_Value());
            var local_2 = null;
            var local_3 = 3.4028235E38f;
            var local_6 = GetEnumerator(this._pools);
            // goto IL_00B8
            var local_7 = get_Current();
            if (V3.Dot(normal) < 0.85f) goto IL_00B8;
            var local_8 = V3.op_Subtraction(local_7.Point);
            if (MathfM.Abs(V3.Dot(local_7.Normal)) > 0.06f) goto IL_00B8;
            var local_9 = V3.get_magnitude();
            var local_10 = (MathfM.Max(0.035f) + 0.015f);
            local_1 = local_10;
            local_2 = local_7;
            local_3 = local_9;
            if (MoveNext(ref local_6)) goto IL_0035;
            // IL_00C8: ext_0x16
            if (!local_2) goto IL_0113;
            local_2.Area = (local_2.Area + local_1);
            MathfM.Sqrt((local_2.Area / 3.1415927f)).TargetRadius = MathfM.Min(local_2.MaxRadius);
            local_2.Born = Time.get_time();
            (local_7.ColorKey / local_0);
            IDisposable.Dispose(5);
            return;
            if (8 < MathfM.Clamp(150)) goto IL_013D;
            var local_4 = StainManager.Take(this);
            local_4.Kind = 1;
            local_4.Point = point;
            local_4.Normal = normal;
            local_4.Parented = 0;
            local_4.Area = local_1;
            local_4.Radius = 0.01f;
            local_4.TargetRadius = MathfM.Sqrt((local_1 / 3.1415927f));
            local_4.CheckedRadius = 0.0f;
            get_Value().MaxRadius = (0.75f * Rng.Range(1.1f));
            var local_5 = V3.ProjectOnPlane(normal);
            get_Count();
            (get_Value() / 4);
            StainManager.RecycleOldestPool(this);
            Rng.get_onUnitSphere();
            StainManager.Place(color);
            SplatMesh.Clear(this._build);
            SplatMesh.Pool(0.0028f);
            StainManager.Finish(local_4);
            Transform.set_localScale();
            Add(local_4);
            return;
        }

        public void Drip(V3 top, V3 normal, float width, float maxLength, float light, Col color)
        {
            var local_0 = V3.ProjectOnPlane(normal);
            V3.get_sqrMagnitude();
            return;
            var local_1 = 0;
            var local_3 = 0;
            // goto IL_0050
            if (get_Item().Done) goto IL_004C;
            local_1 = (local_1 + 1);
            local_3 = (local_3 + 1);
            if (local_3 < get_Count()) goto IL_0021;
            if (local_1 < 60) goto IL_0064;
            get_Item().Kind;
            return;
            var local_2 = StainManager.Take(this);
            local_2.Kind = 2;
            local_2.Point = top;
            local_2.Normal = normal;
            local_2.Down = local_0;
            local_2.Width = width;
            local_2.Length = 0.005f;
            local_2.MaxLength = maxLength;
            0.6f.Rate = Rng.Range(1.3f);
            local_2.Done = 0;
            local_2.NextEdgeCheck = 0.0f;
            local_2.Parented = 0;
            local_2.Seed = (Rng.get_value() * 1000.0f);
            V3.Normalize(ref local_0);
            V3.op_UnaryNegation(local_0);
            StainManager.Place(color);
            Transform.set_localScale();
            StainManager.BuildDrip(local_2);
            return;
        }

        public void Tick(float dt, Col> dropFromEdge, Col> reachedFloor)
        {
            var local_0 = Time.get_time();
            var local_1 = get_Value();
            this._newThisFrame = 0;
            var local_2 = (get_Count() - 1);
            // goto IL_00F4
            var local_3 = get_Item();
            if (!Object.op_Equality(null)) goto IL_0064;
            Remove(local_3);
            // goto IL_00F0
            if (local_1 < 0.0f) goto IL_0073;
            var local_4 = (this._pools - local_3.Born);
            local_0 = local_1;
            // goto IL_00F0
            var local_5 = MathfM.Clamp01(((local_1 - local_4) / 4.0f));
            local_0 = 1;
            // goto IL_00CD
            var local_9 = 2;
            if (local_3.Kind.Done) goto IL_00CD;
            if (local_3.Parented) goto IL_00F0;
            if (!StainManager.Settled(local_0)) goto IL_00F0;
            if (!StainManager.BakeLive(local_3)) goto IL_00F0;
            local_2 = (local_2 - 1);
            if (local_2 > 0) goto IL_00F8;
            RemoveAt(local_2);
            StainManager.Release(local_2);
            StainManager.SetAlpha(local_5);
            StainManager.TickPool(dt);
            StainManager.TickDrip(reachedFloor);
            StainManager.Release(local_2);
            StainBatches.Tick(local_1);
            StainManager.SweepCover(Time.get_time());
            return;
        }

        private bool Settled(Stain s, float now)
        {
            var local_0 = s.Kind;
            // goto IL_009E
            return ((now - s.Born) > 2.0f);
            if (s.Done) goto IL_0038;
            return 0;
            s.DoneAt = now;
            return 0;
            return ((now - s.DoneAt) > 0.5f);
            return (MathfM.Abs((s.Radius - s.TargetRadius)) < 0.001f);
            return 0;
            return 0;
        }

        private void TickPool(Stain s, float dt)
        {
            var local_0 = StainManager.EdgeLimit(s.TargetRadius);
            local_0.TargetRadius = MathfM.Max(s.Radius);
            s.MaxRadius = s.TargetRadius;
            s.CheckedRadius = s.TargetRadius;
            0.02f.Radius = MathfM.MoveTowards((0.12f * MathfM.Lerp(((s.TargetRadius - s.Radius) * 8.0f))));
            (s.CheckedRadius + 0.025f);
            (MathfM.Abs((s.Radius - s.TargetRadius)) ^ 5.0E-4f);
            Transform.set_localScale();
            return;
        }

        private static float EdgeLimit(V3 c, V3 n, float r)
        {
            if (MathfM.Abs(n.y) < 0.9f) goto IL_001A;
            // goto IL_001F
            var local_3 = V3.Cross(V3.up);
            var local_0 = V3.get_normalized();
            var local_1 = V3.Cross(local_0);
            var local_2 = r;
            var local_4 = 0;
            // goto IL_0109
            var local_5 = ((local_4 * 3.1415927f) / 4.0f);
            var local_6 = V3.op_Addition(V3.op_Multiply(MathfM.Sin(local_5)));
            var local_7 = (r * 0.5f);
            // goto IL_00F5
            if (!Physics.Raycast(1)) goto IL_00D8;
            if (!Object.op_Inequality(null)) goto IL_00E9;
            local_2 = MathfM.Min((local_7 * 0.8f));
            // goto IL_0103
            local_7 = (local_7 + (r * 0.25f));
            local_4 = (r + 1);
            if (local_4 == 8) goto IL_010E;
            return MathfM.Max(0.01f);
        }

        private void TickDrip(Stain s, float dt, float now, Col> dropFromEdge, Col> reachedFloor)
        {
            var local_0 = (((s.x * 13.0f) + (now * 1.7f)) + MathfM.PerlinNoise((s.z * 13.0f)));
            var local_1 = ((s.MaxLength - s.Length) * (1.0f - MathfM.Exp(((dt * s.Rate) * local_0))));
            s.Length = (s.Length + local_1);
            s.NextEdgeCheck = (now + 0.08f);
            var local_2 = V3.op_Addition(V3.op_Multiply(s.Length));
            if (!Physics.Raycast(1)) goto IL_0134;
            if (0.6f) goto IL_010B;
            RaycastHit.get_normal().y.Done = 1;
            (s.Length - s.BuiltLength);
            StainManager.BuildDrip(s);
            V3.op_Implicit(V3.op_Addition(V3.op_Multiply(0.01f)));
            V3.op_Implicit(s.Down);
            Surfaces.get_Mask();
            V3.op_Implicit(RaycastHit.get_point());
            V3.op_Implicit(RaycastHit.get_normal());
            Invoke(s.Color);
            return;
            if (Physics.Raycast(1)) goto IL_01AA;
            s.Done = 1;
            V3.op_Implicit(V3.op_Addition(V3.op_Multiply(0.03f)));
            V3.op_Implicit(V3.op_UnaryNegation(s.Normal));
            Surfaces.get_Mask();
            V3.op_Addition(V3.op_Multiply(0.005f));
            (s.Width * 0.35f);
            Invoke(s.Color);
            return;
            s.Done = 1;
            (s.MaxLength - s.Length);
            return;
        }

        private Stain Take()
        {
            var local_0 = MathfM.Max(get_Value());
            if ((get_Count() + StainBatches.get_Count()) < local_0) goto IL_0039;
            if (StainBatches.EvictOldest(this._baked)) goto IL_0012;
            if ((get_Count() + StainBatches.get_Count()) < local_0) goto IL_00C9;
            if (get_Count() <= 0) goto IL_00C9;
            var local_2 = 0;
            var local_3 = 0;
            // goto IL_0083
            if (get_Item().Kind == 1) goto IL_007F;
            local_2 = local_3;
            // goto IL_0098
            local_3 = (local_3 + 1);
            if (get_Count() < MathfM.Min(60)) goto IL_0067;
            var local_1 = get_Item();
            if (local_1.Kind <= 1) goto IL_00BD;
            Remove(local_1);
            // goto IL_00EB
            if (get_Count() <= 0) goto IL_00E5;
            local_1 = Pop(this._free);
            // goto IL_00EB
            local_1 = new Stain(RemoveAt(local_2)._pools);
            if (!Object.op_Equality(null)) goto IL_0100;
            GameObject.SetActive(1).Born = Time.get_time();
            local_1.LastAlpha = -1.0f;
            local_1.DoneAt = 0.0f;
            local_1.BuiltLength = 0.0f;
            local_1.LocalV = null;
            return local_1;
        }

        private void Release(Stain s, int index)
        {
            var local_3 = 1;
            Remove(s);
            if (!Object.op_Equality(null)) goto IL_0031;
            RemoveAt(index);
            return;
            if (!s.Parented) goto IL_0057;
            GameObject.SetActive(0);
            StainManager.get_Root();
            Transform.SetParent(0);
            Push(s);
            return;
        }

        private void RecycleOldestPool()
        {
            if (get_Count()) goto IL_000E;
            return;
            var local_0 = get_Item();
            var local_2 = GetEnumerator(this._pools);
            // goto IL_0041
            var local_3 = get_Current();
            local_0 = local_3;
            if (MoveNext(ref local_2)) goto IL_0029;
            // IL_004E: ext_0x16
            var local_1 = IndexOf(local_0);
            if (local_1 < 0) goto IL_007C;
            StainManager.BakeLive(local_0);
            IDisposable.Dispose(5);
            StainManager.Release(local_1);
            return;
            Remove(local_0);
            return;
        }

        private void Create(Stain s)
        {
            s.Go = new GameObject("BloodStain");
            s.T = GameObject.get_transform();
            new Mesh(s).Mesh = Object.set_name();
            s.Renderer = tok_0x2b000014(s.Go);
            StainManager.get_Root();
            Transform.SetParent(0);
            new Mesh(s);
            tok_0x2b000013(s.Go);
            MeshFilter.set_sharedMesh();
            Renderer.set_sharedMaterial();
            Renderer.set_shadowCastingMode();
            Renderer.set_receiveShadows();
            return;
        }

        private void Place(Stain s, Transform parent, V3 point, V3 normal, V3 up, float light, Col color)
        {
            s.Light = light;
            s.Color = color;
            s.ColorKey = BloodTextures.Key(color);
            if (BloodMaterials.StainFor(Col.op_Implicit(color))) goto IL_0032;
            BloodMaterials.StainFor(Col.op_Implicit(color));
            var local_0 = BloodMaterials.StainMat;
            if (!Object.op_Inequality(local_0)) goto IL_0052;
            s.Life = get_Value();
            var local_1 = Quaternion.LookRotation(V3.op_Implicit(up));
            if (Object.op_Inequality(null)) goto IL_00AE;
            // goto IL_00AF
            this.Offset = StainManager.OffsetFor(s);
            Renderer.get_sharedMaterial();
            Renderer.set_sharedMaterial();
            V3.get_sqrMagnitude();
            V3.Cross(V3.right);
            V3.op_Implicit(V3.op_UnaryNegation(normal));
            StainManager.get_Root();
            Transform.SetParent(1);
            V3.op_Implicit(V3.op_Addition(V3.op_Multiply(s.Offset)));
            Transform.SetPositionAndRotation(local_1);
            return;
        }

        private void Finish(Stain s)
        {
            s.VertCount = SplatMesh.get_VertexCount();
            s.LocalV = ToArray(SplatMesh.get_Verts());
            s.LocalN = ToArray(SplatMesh.get_Normals());
            s.LocalUV = ToArray(SplatMesh.get_Uvs());
            s.LocalT = ToArray(SplatMesh.get_Tris());
            s.LastAlpha = 1.0f;
            SplatMesh.Apply(new Col(1.0f));
            return;
        }

        private void BuildDrip(Stain s)
        {
            s.BuiltLength = s.Length;
            SplatMesh.Clear(this._build);
            SplatMesh.Drip(s.Seed);
            StainManager.Finish(s);
            return;
        }

        private float OffsetFor(Stain s)
        {
            this._layer = ((this._layer + 1) % 12);
            if (s.Kind == 1) goto IL_0030;
            if (!s.Kind) goto IL_0029;
            // goto IL_0035
            // goto IL_0035
            return (0.0025f + (this._layer * 1.2E-4f));
        }

        private static void SetAlpha(Stain s, float a)
        {
            MathfM.Abs((a - s.LastAlpha));
            return;
            s.LastAlpha = a;
            if (s.VertCount > 0) goto IL_0026;
            return;
            var local_0 = s.VertCount;
            local_0 = /*stack*/;
            var local_2 = 0;
            // goto IL_0062
            local_2 = (local_2 + 1);
            if (local_2 < s.VertCount) goto IL_0051;
            Col(a);
            set_Item();
            Mesh.set_colors();
            return;
        }

        public StainManager()
        {
            /*stack*/._active = new (this);
            this._wv = new (256);
            this._wn = new (256);
            this._recent = new Recent[96];
            /*stack*/._free = new (this);
            /*stack*/._pools = new (this);
            /*stack*/._build = new SplatMesh(this);
            /*stack*/._baked = new StainBatches(this);
            this._quv = new (4);
            this._qt = new (12);
            /*stack*/._cover = new (this);
            this._cuv = new (512);
            this._ct = new (2048);
            this._ct2 = new (2048);
            this._edgeN = new V3[8];
            this._edgeD = new Single[8];
            /*stack*/._remap = new (this);
            this._cv2 = new (512);
            this._cn2 = new (512);
            this._cuv2 = new (512);
            /*stack*/._sweepKeys = new (this);
            Object(this);
            return;
        }

    }
}
