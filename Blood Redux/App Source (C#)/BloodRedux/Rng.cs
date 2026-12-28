// ByteLab .NET CIL -> C# Decompiler
// Assembly   : BloodRedux (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BloodRedux
{
    internal sealed class Rng
    {
        private uint _s;

        public Rng(int seed)
        {
            this._s = ((seed * -1640531535) + 12345);
            if (this._s) goto IL_0028;
            this._s = 1;
            Rng.F(this);
            Rng.F(this);
            Object(this);
            return;
        }

        public float F()
        {
            this._s._s = (this._s ^ 13);
            this._s._s = (this._s ^ 17);
            this._s._s = (this._s ^ 5);
            return ((this._s & 16777215) / 1.6777216E7f);
        }

        public float F(float a, float b)
        {
            return (a + ((b - a) * Rng.F(this)));
        }

    }
}
