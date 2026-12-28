// ByteLab .NET CIL -> C# Decompiler
// Assembly   : MadnessBlood (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BetterBlood
{
    internal sealed class StainBatches
    {
        public const int MaxBatchVerts;
        private const float CellSize;
        private const MeshUpdateFlags Fast;
        private readonly StainBatch> _open;
        private readonly StainBatch> _all;
        private readonly BakedStain> _fifo;
        private readonly BakedStain> _specks;
        private float _nextAgeCheck;
        private int <Count>k__BackingField;
        private int <SpeckCount>k__BackingField;

        public int get_Count()
        {
            return this.<Count>k__BackingField;
        }

        private void set_Count(int value)
        {
            this.<Count>k__BackingField = value;
            return;
        }

        public int get_SpeckCount()
        {
            return this.<SpeckCount>k__BackingField;
        }

        private void set_SpeckCount(int value)
        {
            this.<SpeckCount>k__BackingField = value;
            return;
        }

        public int get_BatchCount()
        {
            return get_Count();
        }

        public void Clear()
        {
            var local_0 = GetEnumerator(this._all);
            // goto IL_002F
            var local_1 = get_Current();
            if (!Object.op_Inequality(null)) goto IL_002F;
            if (MoveNext(ref local_0)) goto IL_000E;
            // IL_003C: ext_0x16
            // goto IL_6F1B0043
            local_0 = arg17;
            Object.Destroy(local_1.Go);
            Clear(this._all);
            Clear(this._open);
            Clear(this._fifo);
            Clear(this._specks);
            StainBatches.set_Count();
            StainBatches.set_SpeckCount();
            return;
        }

        public BakedStain Add(V3> v, V3> n, V2> uv, List`1<int> t, Col color, int colorKey, float light, bool speck, Transform root)
        {
            var local_0 = get_Count();
            var local_1 = get_Count();
            if (!local_0) goto IL_001A;
            if (local_0 <= 24000) goto IL_001C;
            return null;
            var local_2 = get_Item();
            var local_3 = MathfM.FloorToInt((local_2.x / 8.0f));
            var local_4 = MathfM.FloorToInt((local_2.y / 8.0f));
            var local_5 = MathfM.FloorToInt((local_2.z / 8.0f));
            if (!TryGetValue(ref local_7)) goto IL_00BD;
            if (Object.op_Equality(null)) goto IL_00BD;
            if ((local_7.Verts + local_0) <= 24000) goto IL_00D8;
            var local_7 = StainBatches.NewBatch(root);
            new BakedStain(StainBatches.Ensure((local_7.Idx + local_1))).Batch = local_7;
            new BakedStain(StainBatches.Ensure((local_7.Idx + local_1))).V0 = local_7.Verts;
            new BakedStain(StainBatches.Ensure((local_7.Idx + local_1))).VN = local_0;
            new BakedStain(StainBatches.Ensure((local_7.Idx + local_1))).I0 = local_7.Idx;
            new BakedStain(StainBatches.Ensure((local_7.Idx + local_1))).IN = local_1;
            new BakedStain(StainBatches.Ensure((local_7.Idx + local_1))).Born = Time.get_time();
            (local_7.Verts + local_0).Light = light;
            (local_7.Verts + local_0).Speck = speck;
            var local_8 = (local_7.Verts + local_0);
            var local_9 = Col.op_Implicit(new Col(1.0f));
            var local_10 = local_7.Verts;
            if (!local_7.LiveVerts) goto IL_0175;
            // goto IL_0176
            var local_11 = local_2;
            if (!local_7.LiveVerts) goto IL_018A;
            // goto IL_018B
            var local_12 = local_2;
            var local_13 = 0;
            // goto IL_02C0
            var local_14 = get_Item();
            local_1 = arg17;
            local_11.x.x = local_14.x;
            local_1 = arg17;
            local_11.y.y = local_14.y;
            local_1 = arg17;
            local_11.z.z = local_14.z;
            local_2 = arg17;
            local_12.x.x = local_14.x;
            local_2 = arg17;
            local_12.y.y = local_14.y;
            local_2 = arg17;
            local_12.z.z = local_14.z;
            local_13 = (local_13 + 1);
            // IL_02C5: ext_0xFF
            var local_15 = 0;
            // goto IL_02F5
            local_15 = (local_15 + 1);
            if (local_15 < local_1) goto IL_02CD;
            local_7.Min = local_11;
            local_7.Max = local_12;
            local_7.Verts = (local_7.Verts + local_0);
            local_7.Idx = (local_7.Idx + local_1);
            local_7.LiveVerts = (local_7.LiveVerts + local_0);
            local_7.Dirty = 1;
            if (!speck) goto IL_0374;
            var local_16 = StainBatches.get_SpeckCount();
            // goto IL_0393
            local_16 = StainBatches.get_Count();
            return local_8;
        }

        public bool EvictOldest()
        {
            return StainBatches.Evict(this._fifo);
        }

        public void TrimSpecks(int max)
        {
            if (StainBatches.get_SpeckCount() <= max) goto IL_0017;
            if (StainBatches.Evict(this._specks)) goto IL_0000;
            return;
        }

        private bool Evict(BakedStain> q)
        {
            // goto IL_001A
            var local_0 = Dequeue(q);
            if (local_0.Dead) goto IL_001A;
            return 1;
            if (get_Count() > 0) goto IL_0002;
            return 0;
        }

        public void Tick(float lifetime)
        {
            var local_0 = Time.get_time();
            if (local_0 <= this._nextAgeCheck) goto IL_0012;
            /*stack*/._nextAgeCheck = (local_0 + 0.5f);
            var local_1 = 0;
            var local_2 = (get_Count() - 1);
            // goto IL_0158
            var local_3 = get_Item();
            if (!(Object.op_Equality(null))) goto IL_0122;
            var local_4 = GetEnumerator(local_3.Segs);
            // goto IL_00CB
            var local_5 = get_Current();
            if (local_5.Dead) goto IL_00CB;
            local_5.Dead = 1;
            if (!local_5.Speck) goto IL_00B9;
            var local_6 = StainBatches.get_SpeckCount();
            // goto IL_00CB
            local_6 = StainBatches.get_Count();
            if (MoveNext(ref local_4)) goto IL_0082;
            // IL_00D8: ext_0x16
            local_3.V = null;
            local_3.N = null;
            local_3.UV = null;
            local_3.C = null;
            local_3.I = null;
            local_1 = 1;
            // goto IL_0154
            if (!local_3.Dirty) goto IL_0154;
            if (local_0 < local_3.NextUpload) goto IL_0154;
            local_3.NextUpload = (local_0 + 0.1f);
            if (!local_3.NeedsCompact) goto IL_014E;
            local_2 = (local_2 - 1);
            // IL_015C: ext_0xFF
            if (!(local_1)) goto IL_0210;
            var local_7 = new (StainBatches.Purge(this._specks));
            var local_8 = GetEnumerator(this._open);
            // goto IL_01BC
            var local_9 = get_Current();
            if (!Object.op_Equality(null)) goto IL_01BC;
            if (MoveNext(ref local_8)) goto IL_0191;
            // IL_01C9: ext_0x16
            var local_10 = GetEnumerator(local_7);
            // goto IL_01F7
            var local_11 = get_Current();
            Remove(local_11);
            if (MoveNext(ref local_10)) goto IL_01E0;
            local_0 = arg17;
            // IL_0204: ext_0x16
            StainBatches.Age(lifetime);
            StainBatches.Age(lifetime);
            StainBatches.set_SpeckCount();
            StainBatches.set_Count();
            IDisposable.Dispose(5);
            Clear(local_3.Segs);
            RemoveAt(local_2);
            StainBatches.Compact(local_3);
            StainBatches.Upload(local_3);
            StainBatches.Purge(this._fifo);
            get_Value().Go;
            Add(get_Key());
            IDisposable.Dispose(5);
            IDisposable.Dispose(5);
            return;
        }

        private static void Purge(BakedStain> q)
        {
            var local_0 = get_Count();
            var local_1 = 0;
            // goto IL_0025
            var local_2 = Dequeue(q);
            if (local_2.Dead) goto IL_0021;
            local_1 = (local_1 + 1);
            if (local_1 < local_0) goto IL_000B;
            Enqueue(local_2);
            return;
        }

        private void Age(BakedStain> q, float now, float lifetime)
        {
            // goto IL_0018
            var local_0 = Dequeue(q);
            if (local_0.Dead) goto IL_0018;
            if (get_Count() <= 0) goto IL_003E;
            if (Peek(q).Dead) goto IL_0002;
            if ((now - Peek(q).Born) > lifetime) goto IL_0002;
            var local_1 = GetEnumerator(q);
            // goto IL_00FC
            var local_2 = get_Current();
            var local_3 = (lifetime - (now - local_2.Born));
            if (local_2.Dead) goto IL_00FC;
            var local_4 = MathfM.Clamp01((local_3 / 4.0f));
            if (MathfM.Abs((local_4 - local_2.Alpha)) < 0.1f) goto IL_00FC;
            local_2.Alpha = local_4;
            var local_5 = Col.op_Implicit(new Col(local_4));
            var local_6 = local_2.Batch;
            var local_7 = 0;
            // goto IL_00EA
            local_7 = (local_7 + 1);
            if (local_7 < local_2.VN) goto IL_00CD;
            local_6.Dirty = 1;
            if (MoveNext(ref local_1)) goto IL_004A;
            // IL_010C: ext_0x16
            StainBatches.Kill(local_0);
            (local_2.V0 + local_7);
            set_Item();
            IDisposable.Dispose(5);
            return;
        }

        public void RefreshMaterials()
        {
            var local_0 = GetEnumerator(this._all);
            // goto IL_0053
            var local_1 = get_Current();
            if (Object.op_Equality(null)) goto IL_0053;
            if (BloodMaterials.StainFor(Col.op_Implicit(local_1.Color))) goto IL_003D;
            BloodMaterials.StainFor(Col.op_Implicit(local_1.Color));
            var local_2 = BloodMaterials.StainMat;
            if (!Object.op_Inequality(null)) goto IL_0053;
            if (MoveNext(ref local_0)) goto IL_000E;
            // IL_0060: ext_0x16
            // goto IL_6F1B0067
            local_0 = arg17;
            Renderer.set_sharedMaterial();
            return;
        }

        public string Describe()
        {
            return DefaultInterpolatedStringHandler.ToStringAndClear(ref local_0);
        }

        private void Kill(BakedStain s)
        {
            s.Dead = 1;
            if (!s.Speck) goto IL_0021;
            var local_1 = StainBatches.get_SpeckCount();
            // goto IL_0031
            local_1 = StainBatches.get_Count();
            var local_0 = s.Batch;
            local_0.LiveVerts = (local_0.LiveVerts - s.VN);
            var local_2 = 0;
            // goto IL_006C
            local_2 = (local_2 + 1);
            if (local_2 < s.IN) goto IL_004F;
            local_0.Dirty = 1;
            if (!local_0.LiveVerts) goto IL_009B;
            if ((local_0.Verts - local_0.LiveVerts) <= (local_0.Verts / 4)) goto IL_00A2;
            local_0.NeedsCompact = 1;
            StainBatches.set_SpeckCount();
            StainBatches.set_Count();
            (s.I0 + local_2);
            set_Item();
            return;
        }

        private static void Ensure(StainBatch b, int verts, int idx)
        {
            if (!b.V) goto IL_0019;
            if (!b.V) goto IL_002E;
            // goto IL_0033
            var local_0 = 1024;
            // goto IL_003A
            local_0 = (local_0 * 2);
            if (local_0 < verts) goto IL_0036;
            local_0 = MathfM.Min(24000);
            local_0 = local_0;
            var local_1 = local_0;
            local_0 = local_0;
            var local_2 = get_Length();
            local_0 = local_0;
            var local_3 = verts;
            local_0 = local_0;
            var local_4 = get_Length();
            var local_5 = 0;
            // goto IL_00CB
            local_5 = (local_5 + 1);
            if (local_5 < b.Verts) goto IL_0070;
            b.V = local_1;
            b.N = local_2;
            b.UV = local_3;
            b.C = local_4;
            if (!b.I) goto IL_0108;
            if (get_Length() >= idx) goto IL_016E;
            if (!b.I) goto IL_011D;
            // goto IL_0122
            var local_6 = 3072;
            // goto IL_012C
            local_6 = (local_6 * 2);
            if (local_6 < idx) goto IL_0126;
            local_0 = local_6;
            var local_7 = get_Length();
            var local_8 = 0;
            // goto IL_015C
            local_8 = (local_8 + 1);
            if (local_8 < b.Idx) goto IL_0140;
            b.I = local_7;
            set_Item();
            set_Item();
            set_Item();
            set_Item();
            set_Item();
            return;
        }

        private static void Compact(StainBatch b)
        {
            b.NeedsCompact = 0;
            var local_0 = 0;
            var local_1 = 0;
            var local_2 = 1;
            var local_3 = V3.zero;
            var local_4 = V3.zero;
            var local_5 = 0;
            // goto IL_025B
            var local_6 = get_Item();
            if (local_6.Dead) goto IL_0255;
            var local_7 = (local_6.V0 - local_0);
            if (local_7) goto IL_0059;
            var local_8 = 0;
            // goto IL_00F7
            local_8 = (local_8 + 1);
            var local_9 = 0;
            // goto IL_0137
            local_9 = (local_9 + 1);
            if (local_9 < local_6.IN) goto IL_010A;
            local_6.V0 = local_0;
            local_6.I0 = local_1;
            var local_10 = 0;
            // goto IL_0233
            var local_11 = V3.op_Implicit(get_Item());
            if (!local_2) goto IL_017C;
            local_3 = local_11;
            local_4 = local_11;
            local_2 = 0;
            arg1.x = local_11.x;
            arg1.y = local_11.y;
            arg1.z = local_11.z;
            arg2.x = local_11.x;
            arg2.y = local_11.y;
            arg2.z = local_11.z;
            local_10 = (local_10 + 1);
            local_0 = (local_0 + local_6.VN);
            local_1 = (local_1 + local_6.IN);
            local_5 = (local_5 + 1);
            if (<>c.<>9__30_0) goto IL_0292;
            // IL_0281: ext_0x06
            <>c.<>9__30_0 = new (local_0);
            RemoveAll(new (local_0));
            b.Verts = local_0;
            b.Idx = local_1;
            b.LiveVerts = local_0;
            b.Min = local_3;
            b.Max = local_4;
            (local_0 + local_8);
            set_Item();
            (local_0 + local_8);
            set_Item();
            (local_0 + local_8);
            set_Item();
            (local_0 + local_8);
            set_Item();
            (local_8 / local_6.VN);
            (local_1 + local_9);
            set_Item();
            get_Count();
            return;
        }

        private static void Upload(StainBatch b)
        {
            b.Dirty = 0;
            if (!b.Idx) goto IL_0017;
            if (b.LiveVerts) goto IL_002F;
            Mesh.Clear(b.Mesh);
            Renderer.set_enabled();
            return;
            // IL_00D7: ext_0x15
            Mesh.Clear(1);
            Mesh.SetVertices(15);
            Mesh.SetNormals(15);
            Mesh.SetUVs(15);
            Mesh.SetColors(15);
            Mesh.SetTriangles(0);
            V3(0.05f);
            V3.op_Implicit(V3.op_Subtraction(local_0));
            Bounds.SetMinMax(V3.op_Implicit(V3.op_Addition(local_0)));
            Mesh.set_bounds();
            Renderer.set_enabled();
            return;
        }

        private StainBatch NewBatch(Col color, Transform root)
        {
            new StainBatch().Color = color;
            var local_0 = new StainBatch();
            local_0.Go = new GameObject("BloodStainBatch");
            new Mesh(local_0).Mesh = Object.set_name();
            local_0.Renderer = tok_0x2b000014(local_0.Go);
            if (BloodMaterials.StainFor(Col.op_Implicit(color))) goto IL_00DA;
            BloodMaterials.StainFor(Col.op_Implicit(color));
            return local_0;
        }

        public StainBatches()
        {
            /*stack*/._open = new (this);
            /*stack*/._all = new (this);
            /*stack*/._fifo = new (this);
            /*stack*/._specks = new (this);
            Object(this);
            return;
        }

    }
}
