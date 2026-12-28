// ByteLab .NET CIL -> C# Decompiler
// Assembly   : BloodRedux (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BloodRedux
{
    internal sealed class CellGen
    {
        private readonly int _var;
        private readonly int _res;
        private readonly int _ox;
        private readonly int _oy;
        private readonly int _side;
        private readonly int _seed;
        private readonly Color32> _px;
        public int Y;
        private float _edge;
        private float _grain;
        private float _gloss;
        private float _wick;
        private float _amul;
        private float _tone;
        private float _rim;
        private float _film;
        private float _eNoise;
        private float _rag;
        private float _warp;
        private float _dots;
        private float _dxs;
        private float _dcx;
        private float _streak;
        private float _ragMul;
        private int _shape;
        private int _nSat;
        private int _nSp;
        private readonly float[] _sx;
        private readonly float[] _sy;
        private readonly float[] _sr;
        private readonly float[] _sa;
        private readonly float[] _sl;
        private readonly float[] _sw;
        private readonly float[] _hA;
        private readonly float[] _hP;
        private float _R;
        private float _bx;
        private float _rx;
        private float _ry;
        private float _tx;
        private float _tw;
        private float _ph1;
        private float _ph2;
        private float _hlx;
        private float _hly;
        private float _hr;

        public bool get_Done()
        {
            return ((this.Y < this._res) == 0);
        }

        public CellGen(int variant, int res, int ox, int oy, int side, Color32> px)
        {
            this._warp = 0.14f;
            this._dxs = 1.0f;
            this._ragMul = 1.0f;
            this._sx = new Single[16];
            this._sy = new Single[16];
            this._sr = new Single[16];
            this._sa = new Single[16];
            this._sl = new Single[16];
            this._sw = new Single[16];
            this._hA = new Single[5];
            this._hP = new Single[5];
            this._var = variant;
            this._res = res;
            this._ox = ox;
            this._oy = oy;
            this._side = side;
            this._px = px;
            this._seed = ((variant * 17) + 3);
            var local_0 = new Rng(this._seed);
            0.0f._ph1 = Rng.F(6.28f);
            0.0f._ph2 = Rng.F(6.28f);
            var local_1 = 0;
            // goto IL_0181
            local_1 = (local_1 + 1);
            if (local_1 < 5) goto IL_013A;
            this._hr = 0.012f;
            // goto IL_06C8
            this._shape = 0;
            this._R = 0.5f;
            this._dots = 0.55f;
            this._ragMul = 1.0f;
            // goto IL_06E5
            this._shape = 0;
            this._R = 0.66f;
            this._dots = 0.28f;
            this._ragMul = 0.8f;
            // goto IL_06E5
            this._shape = 0;
            this._R = 0.34f;
            this._dots = 0.75f;
            this._ragMul = 1.2f;
            this._nSp = (11 + (Rng.F(local_0) * 5.0f));
            var local_2 = 0;
            // goto IL_0368
            var local_3 = ((this._sl + local_2) + 0.03f);
            local_2 = (local_2 + 1);
            // goto IL_06E5
            this._shape = 1;
            this._bx = -0.42f;
            this._rx = 0.34f;
            this._ry = 0.19f;
            this._tx = 0.8f;
            this._tw = 0.085f;
            this._dots = 0.55f;
            this._dxs = 0.6f;
            this._dcx = 0.2f;
            this._ragMul = 1.2f;
            this._hlx = (this._bx - 0.05f);
            this._hly = 0.05f;
        }

        private void Surf(float edge, float grain, float gloss, float wick, float amul, float tone, float rim, float film, float eNoise, float rag)
        {
            this._edge = edge;
            this._grain = grain;
            this._gloss = gloss;
            this._wick = wick;
            this._amul = amul;
            this._tone = tone;
            this._rim = rim;
            this._film = film;
            this._eNoise = eNoise;
            this._rag = rag;
            return;
        }

        private void SetHl()
        {
            this._hlx = (-0.3f * this._R);
            this._hly = (0.32f * this._R);
            this._hr = (0.012f + ((0.02f * this._R) * this._R));
            return;
        }

        private void AddSat(float x, float y, float r)
        {
            if (this._nSat < 16) goto IL_000B;
            return;
            this._nSat = (this._nSat + 1);
            return;
        }

        private void RingSats(Rng r, int n, float rmin, float rmax, float szmin, float szmax)
        {
            var local_0 = 0;
            // goto IL_0043
            var local_1 = Rng.F(6.2831855f);
            var local_2 = Rng.F(rmax);
            local_0 = (local_0 + 1);
            if (local_0 < n) goto IL_0004;
            (Mathf.Cos(local_1) * local_2);
            (Mathf.Sin(local_1) * local_2);
            CellGen.AddSat(Rng.F(szmax));
            return;
        }

        private void RightSats(Rng r, int n, float xmin, float xmax, float ymax, float szmin, float szmax)
        {
            var local_0 = 0;
            // goto IL_002C
            local_0 = (local_0 + 1);
            if (local_0 < n) goto IL_0004;
            Rng.F(xmax);
            Rng.F(ymax);
            CellGen.AddSat(Rng.F(szmax));
            return;
        }

        public void Rows(int n)
        {
            var local_0 = Math.Min((this.Y + n));
            // goto IL_0042
            var local_1 = 0;
            // goto IL_002B
            local_1 = (local_1 + 1);
            if (local_1 < this._res) goto IL_001A;
            this.Y = (this.Y + 1);
            if (this.Y < local_0) goto IL_0016;
            CellGen.Px(this.Y);
            return;
        }

        private void Sats(float u, float v, ref float a, ref float thick)
        {
            var local_0 = 0;
            // goto IL_0077
            var local_1 = (this._sy - local_0);
            var local_2 = ((v * v) + (local_1 * local_1));
            var local_3 = local_0;
            if (local_2 > ((local_3 * local_3) * 2.4f)) goto IL_0073;
            var local_4 = Mathf.Sqrt(local_2);
            var local_5 = U.Sm(local_4);
            local_0 = (local_0 + 1);
            if (local_0 < this._nSat) goto IL_0004;
            (this._sx - local_0);
            (local_3 * 0.5f);
            Mathf.Max((0.5f * (1.0f - (local_4 / local_3))));
            return;
        }

        private float Dots(float u, float v)
        {
            var local_0 = (((u + 1.0f) * 0.5f) * 22.0f);
            var local_1 = Mathf.FloorToInt(local_0);
            var local_2 = Mathf.FloorToInt((((v + 1.0f) * 0.5f) * 22.0f));
            var local_3 = 0.0f;
            var local_4 = -1;
            // goto IL_0180
            var local_5 = -1;
            // goto IL_0172
            var local_6 = (local_1 + local_5);
            var local_7 = (local_2 + local_4);
            var local_8 = ((((local_7 + U.Hash((this._seed + 102))) / 22.0f) * 2.0f) - 1.0f);
            var local_9 = ((((local_7 + U.Hash((this._seed + 103))) / 22.0f) * 2.0f) - 1.0f);
            var local_10 = Mathf.Sqrt((((local_8 - this._dcx) * (local_8 - this._dcx)) + (local_9 * local_9)));
            var local_11 = (0.1f * (0.95f - U.Sm(local_10)));
            if (1.0f > local_11) goto IL_016C;
            var local_12 = U.Hash((this._seed + 104));
            var local_13 = (0.013f + (((0.038f * local_12) * local_12) * local_12));
            var local_14 = (v - local_9);
            var local_15 = ((((u - local_8) * this._dxs) * ((u - local_8) * this._dxs)) + (local_14 * local_14));
            if (local_15 > ((local_13 * local_13) * 2.2f)) goto IL_016C;
            var local_16 = U.Sm(Mathf.Sqrt(local_15));
            local_3 = local_16;
            local_5 = (local_5 + 1);
            local_4 = (v + 1);
            // IL_0185: ext_0xFF
            return local_3;
        }

        private void Round(float u, float v, ref float a, ref float thick)
        {
            var local_0 = Mathf.Sqrt(((u * u) + (v * v)));
            var local_1 = Mathf.Atan2(u);
            var local_2 = 1.0f;
            var local_7 = 0;
            // goto IL_0049
            local_2 = (local_7 + (((local_7 + 2) * local_1) * Mathf.Cos((this._hP + local_7))));
            local_7 = (local_7 + 1);
            if (local_7 < 5) goto IL_0020;
            var local_3 = (this._R * local_2);
            local_3 = (local_3 * (1.0f + (((this._wick * 0.5f) * local_8) * local_8)));
            var local_4 = ((((U.Fbm(3) - 0.5f) * 2.0f) * this._rag) * 0.6f);
            var local_5 = ((local_3 - local_0) + local_4);
            var local_6 = Mathf.Max((this._edge * local_3));
            var local_9 = 0;
            // goto IL_0212
            var local_10 = (this._sa - local_9);
            local_10 = (Mathf.Repeat(6.2831855f) - 3.1415927f);
            var local_11 = (local_0 * Mathf.Cos(local_10));
            var local_12 = ((local_0 * Mathf.Abs(Mathf.Sin(local_10))) - (local_4 * 0.5f));
            var local_13 = (local_3 * 0.6f);
            var local_14 = (this._sl + local_9);
            if (local_11 < local_13) goto IL_020C;
            if (local_11 > local_14) goto IL_020C;
            var local_15 = ((local_11 - local_13) / (local_14 - local_13));
            var local_16 = (0.7f * (1.0f - U.Sm(local_15)));
            local_9 = (local_9 + 1);
            ((u * 12.0f) + this._ph1);
            (v * 12.0f);
            (this._seed + 7);
            U.Sm(local_5);
            Mathf.Clamp01((local_5 / (local_3 * 0.7f)));
            (local_3 * 0.55f);
            (local_10 + 3.1415927f);
            Mathf.Abs(local_10);
            (local_9 * (1.0f - local_15));
            ((local_9 * (1.0f - local_15)) * 0.4f);
            U.Sm(local_12);
            Mathf.Max((0.25f * (1.0f - local_15)));
            CellGen.Sats(thick);
            return;
        }

        private void Elong(float u, float v, ref float a, ref float thick)
        {
            var local_0 = (v / this._ry);
            var local_1 = Mathf.Sqrt(((((u - this._bx) / this._rx) * ((u - this._bx) / this._rx)) + (local_0 * local_0)));
            local_1 = ((v * 6.0f) * (this._seed + (((U.Fbm(3) - 0.5f) * 2.0f) * (this._eNoise + 0.05f))));
            var local_2 = ((((U.Fbm(3) - 0.5f) * 2.0f) * this._rag) * 0.6f);
            var local_3 = (((1.0f - local_1) * this._ry) + local_2);
            var local_4 = Mathf.Max(((this._edge * this._ry) * 1.6f));
            var local_5 = (this._bx + (this._rx * 0.55f));
            var local_6 = ((u - local_5) / (this._tx - local_5));
            var local_7 = (0.05f * Mathf.Sin(((u * 5.0f) + this._ph1)));
            var local_8 = U.Sm((Mathf.Abs((v - local_7)) - local_2));
            var local_9 = (this._bx + (this._rx * 0.3f));
            var local_10 = 0;
            // goto IL_02CF
            var local_11 = (this._sl / (local_10 - local_9));
            var local_12 = (local_10 + (0.03f * Mathf.Sin(((u * 6.0f) + local_10))));
            var local_13 = ((0.6f * (1.0f - U.Sm(local_11))) * 0.95f);
            local_10 = (local_10 + 1);
            ((u * 6.0f) + this._ph1);
            ((u * 12.0f) + this._ph1);
            (v * 12.0f);
            (this._seed + 7);
            U.Sm(local_3);
            Mathf.Clamp01((local_3 / (this._ry * 0.8f)));
            (((1.0f - local_6) * Mathf.Pow(1.25f)) * (1.0f + (0.15f * Mathf.Sin(((u * 17.0f) + this._ph2)))));
            ((((1.0f - local_6) * Mathf.Pow(1.25f)) * (1.0f + (0.15f * Mathf.Sin(((u * 17.0f) + this._ph2))))) * 0.35f);
            Mathf.Max((0.35f * (1.0f - local_6)));
            (u - local_9);
            ((local_10 * (1.0f - (0.8f * local_11))) * (1.0f + (0.2f * Mathf.Sin(((u * 14.0f) + local_10)))));
            (this._sa * 0.3f);
            U.Sm((Mathf.Abs((v - local_12)) - local_2));
            Mathf.Max(0.25f);
            CellGen.Sats(thick);
            return;
        }

        private void RunShape(float u, float v, ref float a, ref float thick)
        {
            var local_0 = U.VNoise(this._seed);
            var local_1 = U.Sm(v);
            var local_2 = (-0.8f * (0.55f + (0.45f * local_1)));
            var local_3 = (0.03f * Mathf.Sin(((v * 6.0f) + this._ph2)));
            var local_4 = Mathf.Abs((u - local_3));
            ((v * 3.2f) + this._ph1);
            (0.19f * (0.75f + (0.5f * local_0)));
            (0.6f * (0.55f - (1.0f * U.Sm(v))));
            (local_2 * 0.4f);
            U.Sm(local_4);
            (-0.93f * U.Sm(v));
            (0.86f * (1.0f - U.Sm(v)));
            Mathf.Clamp01((local_4 - (0.01f / Mathf.Max(local_2))));
            return;
        }

        private void Px(int x, int y)
        {
            var local_0 = ((((x + 0.5f) / this._res) * 2.0f) - 1.0f);
            var local_1 = ((((y + 0.5f) / this._res) * 2.0f) - 1.0f);
            var local_2 = ((this._seed + 11) + ((U.Fbm(2) - 0.5f) * this._warp));
            var local_3 = ((this._seed + 13) + ((U.Fbm(2) - 0.5f) * this._warp));
            var local_10 = this._shape;
            if (local_10 == 3) goto IL_00C6;
            // goto IL_00D4
            // goto IL_00E0
            // goto IL_00E0
            var local_11 = local_0;
            local_1 = ref local_17;
            var local_4 = local_4;
            var local_5 = Mathf.Max(0.4f);
            var local_6 = (local_4 * this._amul);
            var local_12 = U.Fbm(3);
            local_6 = (local_6 * (1.0f - (this._grain * (1.0f - local_12))));
            var local_13 = U.Fbm(3);
            local_6 = ((0.25f * (0.7f - U.Sm(local_13))) * (1.0f - (0.3f * (0.7f - U.Sm(local_5)))));
            local_6 = ((0.45f + (0.55f * (1.0f - local_5))) * Mathf.Lerp(this._film));
            local_6 = (0.3f * Mathf.Lerp(U.Sm(local_5)));
            local_6 = (Mathf.Abs(local_0) * U.Sm(Mathf.Max(Mathf.Abs(local_1))));
            var local_7 = (0.74f + this._tone);
            local_7 = Mathf.Lerp(local_5);
            local_7 = (0.35f - ((0.02f * U.Sm(local_5)) * local_4));
            var local_14 = U.Fbm(3);
            var local_15 = U.Sm(U.Fbm(2));
            local_7 = (local_7 + (((local_14 - 0.5f) * 0.2f) * local_5));
            local_7 = (local_7 - ((0.12f * local_15) * local_5));
            var local_16 = (local_1 - this._hly);
            var local_17 = Mathf.Exp(((((local_0 - this._hlx) * (local_0 - this._hlx)) + (local_16 * local_16)) / this._hr));
            var local_18 = U.Sm(U.Fbm(3));
        }

    }
}
