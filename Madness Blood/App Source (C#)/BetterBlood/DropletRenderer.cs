// ByteLab .NET CIL -> C# Decompiler
// Assembly   : MadnessBlood (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BetterBlood
{
    internal sealed class DropletRenderer
    {
        private const int VertsPer;
        private const int IdxPer;
        private const MeshUpdateFlags Fast;
        private readonly int _max;
        private readonly GameObject _go;
        private readonly GameObject _ribbonGo;
        private readonly MeshRenderer _renderer;
        private readonly MeshRenderer _ribbonRenderer;
        private readonly Mesh _mesh;
        private readonly Mesh _ribbon;
        private readonly Vector3> _verts;
        private readonly Vector3> _rVerts;
        private readonly Color> _colors;
        private readonly Color> _rColors;
        private readonly Il2CppStructArray`1<int> _rIdx;
        private readonly Il2CppStructArray`1<int> _idx;
        private readonly Vector2> _uv;
        private readonly Vector2> _rUv;
        private int _lastCount;
        private int _lastRibbonIdx;
        private const int Sub;
        private const float Thick;
        private byte[] _role;
        private float[] _capW;
        private V3[] _capAxis;
        private V3[] _np;
        private float[] _nw;
        private float[] _ns;
        private float _time;
        private Col[] _nc;

        public DropletRenderer(int max, Material mat)
        {
            this._role = new Byte[0];
            this._capW = new Single[0];
            this._capAxis = new V3[0];
            this._np = new V3[0];
            this._nw = new Single[0];
            this._ns = new Single[0];
            this._nc = new Col[0];
            this._max = max;
            this._go = new GameObject("MadnessBlood_Droplets");
            new Mesh(this)._mesh = Object.set_name();
            var local_0 = (max * 4);
            local_0 = local_0;
            Mesh.MarkDynamic(this._mesh)._verts = this;
            local_0 = local_0;
            new Mesh(this)._colors = this;
            local_0 = local_0;
            Object.set_hideFlags()._uv = this;
            local_0 = (max * 6);
            this._go._idx = this;
            var local_2 = 0;
            // goto IL_01E4
            var local_3 = (local_2 * 4);
            var local_4 = (local_2 * 6);
            local_2 = (local_2 + 1);
            this._go._renderer = DropletRenderer.Setup(mat);
            this._ribbonGo = new GameObject("MadnessBlood_Strands");
            new Mesh(this)._ribbon = Object.set_name();
            var local_1 = ((max * 3) + 2);
            local_0 = (local_1 * 2);
            Mesh.MarkDynamic(this._ribbon)._rVerts = this;
            local_0 = (local_1 * 2);
            new Mesh(this)._rColors = this;
            local_0 = (local_1 * 6);
            Object.set_hideFlags()._rIdx = this;
            local_0 = (local_1 * 2);
            this._ribbonGo._rUv = this;
            var local_5 = 0;
            // goto IL_02F1
            local_5 = (local_5 + 1);
            if (local_5 < local_1) goto IL_02A3;
            this._ribbonGo._ribbonRenderer = DropletRenderer.Setup(mat);
            Object(this);
            Object.DontDestroyOnLoad(this._go);
            set_Item();
            (local_3 + 1);
            set_Item();
            (local_3 + 2);
            set_Item();
            (local_3 + 3);
            set_Item();
            set_Item();
            (local_4 + 1);
            set_Item();
            (local_4 + 2);
            set_Item();
            (local_4 + 3);
            set_Item();
            (local_4 + 4);
            set_Item();
            (local_4 + 5);
            set_Item();
            tok_0x2b000013(this._go);
            MeshFilter.set_sharedMesh();
            Object.DontDestroyOnLoad(this._ribbonGo);
            (local_5 * 2);
            set_Item();
            ((local_5 * 2) + 1);
            set_Item();
            tok_0x2b000013(this._ribbonGo);
            MeshFilter.set_sharedMesh();
            return;
        }

        private static MeshRenderer Setup(GameObject go, Material mat)
        {
            return Renderer.set_enabled();
        }

        public bool get_Alive()
        {
            if (!Object.op_Inequality(null)) goto IL_001B;
            return Object.op_Inequality(null);
            return 0;
        }

        public void SetMaterial(Material mat)
        {
            if (!Object.op_Inequality(mat)) goto IL_001F;
            if (!Object.op_Inequality(mat)) goto IL_003E;
            Renderer.get_sharedMaterial();
            Renderer.set_sharedMaterial();
            Renderer.get_sharedMaterial();
            Renderer.set_sharedMaterial();
            return;
        }

        public void Draw(Droplet[] drops, int count, int[] order, bool[] linkNext, int orderCount, V3 eye)
        {
            if (count) goto IL_002D;
            if (this._lastCount) goto IL_0013;
            if (!this._lastRibbonIdx) goto IL_002C;
            this._lastCount = 0;
            Renderer.set_enabled();
            DropletRenderer.ClearRibbon(this);
            return;
            var local_0 = MathfM.Min(this._max);
            if (this._role.Length >= local_0) goto IL_00BC;
            this._role = new Byte[this._max];
            this._capW = new Single[this._max];
            this._capAxis = new V3[this._max];
            this._np = new V3[this._max];
            this._nw = new Single[this._max];
            this._nc = new Col[this._max];
            this._ns = new Single[this._max];
            var local_2 = V3.op_UnaryNegation(local_1);
            V3(3.4028235E38f)._time = Time.get_time();
            var local_5 = 0;
            var local_7 = 0;
            // goto IL_03A5
            var local_8 = local_7;
            var local_9 = this;
            var local_15 = local_7;
            var local_12 = V3.Cross(V3.op_Subtraction(local_9.Pos));
            var local_17 = V3.get_sqrMagnitude();
            if (local_17 > 1.0E-10f) goto IL_01A4;
            var local_18 = V3.Cross(V3.up);
            // goto IL_01B5
            local_12 = V3.op_Multiply((local_15 / MathfM.Sqrt(local_17)));
            var local_10 = V3.op_Addition(V3.op_Multiply(local_15));
            var local_11 = V3.op_Subtraction(V3.op_Multiply(local_15));
            // goto IL_02D1
            var local_19 = local_9.Vel;
            var local_20 = V3.get_magnitude();
            if (local_20 > 0.05f) goto IL_020C;
            // goto IL_0215
            var local_21 = V3.op_Division(local_20);
            var local_22 = local_9.Radius;
            var local_23 = ((local_20 * 0.004f) + MathfM.Min((local_9.Radius * 2.5f)));
            local_12 = V3.Cross(V3.op_Subtraction(local_9.Pos));
            var local_24 = V3.get_sqrMagnitude();
            if (local_24 > 1.0E-10f) goto IL_028B;
            local_18 = V3.Cross(V3.up);
            // goto IL_029C
            local_12 = V3.op_Multiply((local_22 / MathfM.Sqrt(local_24)));
            local_10 = V3.op_Addition(V3.op_Multiply(local_9.Radius));
            local_11 = V3.op_Subtraction(V3.op_Multiply(local_23));
            var local_13 = (local_5 * 4);
            var local_14 = DropletRenderer.Tint(local_9);
            var local_25 = 0;
            // goto IL_0374
            local_25 = (local_25 + 1);
            if (local_25 < 4) goto IL_0357;
            var local_1 = V3.Min(V3.Min(local_11));
            local_2 = V3.Max(V3.Max(local_11));
            local_5 = (local_5 + 1);
            local_7 = (local_7 + 1);
            // IL_03AF: ext_0x15
            this._lastCount = local_5;
            var local_26 = (local_5 * 4);
        }

        private void BuildRibbons(Droplet[] drops, int dropCount, int[] order, bool[] link, int n, V3 eye, V3 min, V3 max, ref int v, ref int t)
        {
            var local_0 = 0;
            // goto IL_0750
            var local_1 = local_0;
            // goto IL_0017
            local_0 = (local_0 + 1);
            if (local_0 >= (n - 1)) goto IL_0024;
            if (local_0) goto IL_0013;
            var local_2 = local_0;
            local_0 = (local_0 + 1);
            local_1 = dropCount;
            var local_5 = local_1;
            // goto IL_0084
            var local_6 = this;
            local_5 = (local_5 + 1);
            if (local_5 <= local_2) goto IL_004A;
            var local_7 = local_1;
            // goto IL_01E9
            var local_8 = this;
            if (local_7 > local_1) goto IL_00A6;
            // goto IL_00AA
            var local_9 = (local_7 - 1);
            if (local_7 < local_2) goto IL_00B5;
            // goto IL_00B9
            var local_10 = (local_7 + 1);
            var local_11 = ((local_1 + this.Radius) * 0.25f);
            var local_17 = local_0;
            local_17 = local_0;
            if (local_9 == local_7) goto IL_014D;
            // goto IL_0159
            var local_12 = (1.0f / 2.0f);
            var local_13 = (local_11 * 9.0f);
            var local_14 = MathfM.Clamp(1.6f);
            var local_15 = MathfM.Min((local_2 - local_7));
            if (!local_15) goto IL_01B4;
            if (local_15 == 1) goto IL_01AD;
            // goto IL_01B9
            // goto IL_01B9
            var local_16 = 0.75f;
            local_7 = (local_7 + 1);
            // IL_01EE: ext_0xFF
            var local_18 = local_1;
            // goto IL_021A
            var local_19 = local_18;
            if (local_18 == local_1) goto IL_0211;
            if (local_18 == local_2) goto IL_0211;
            // goto IL_0212
            local_18 = (local_18 + 1);
            if (local_18 <= local_2) goto IL_01F6;
            var local_3 = this.Strand;
            local_17 = local_0;
            local_17 = local_0;
            var local_4 = local_3;
            var local_20 = local_1;
            // goto IL_0675
        }

        private float Lump(float seq, float strand)
        {
            var local_0 = MathfM.Sin((((seq * 0.55f) + (strand * 1.7f)) - (this._time * 6.0f)));
            var local_1 = MathfM.Sin((((seq * 1.35f) + (strand * 0.9f)) + (this._time * 4.0f)));
            return MathfM.Max(((1.0f + (0.45f * local_0)) + (0.22f * local_1)));
        }

        private void UploadRibbon(int v, int t, Bounds bounds)
        {
            if (t) goto IL_001E;
            if (!this._lastRibbonIdx) goto IL_0011;
            DropletRenderer.ClearRibbon(this);
            Renderer.set_enabled();
            return;
            this._lastRibbonIdx = t;
            Mesh.Clear(1);
            Mesh.SetVertices(11);
            Mesh.SetUVs(11);
            Mesh.SetColors(11);
            Mesh.SetTriangles(0);
            Mesh.set_bounds();
            Renderer.set_enabled();
            return;
        }

        private void ClearRibbon()
        {
            this._lastRibbonIdx = 0;
            Mesh.Clear(1);
            Renderer.set_enabled();
            return;
        }

        private static Col Tint(Droplet d)
        {
            if (d.Age < 0.03f) goto IL_0014;
            // goto IL_0020
            var local_0 = (d.Age / 0.03f);
            local_0 = (local_0 * MathfM.Clamp01(((d.Life - d.Age) / 0.25f)));
            return new Col(local_0);
        }

        public void Destroy()
        {
            if (!Object.op_Inequality(null)) goto IL_0019;
            if (!Object.op_Inequality(null)) goto IL_0032;
            Object.Destroy(this._go);
            Object.Destroy(this._ribbonGo);
            return;
        }

    }
}
