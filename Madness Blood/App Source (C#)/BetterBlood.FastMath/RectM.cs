// ByteLab .NET CIL -> C# Decompiler
// Assembly   : MadnessBlood (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BetterBlood.FastMath
{
    public struct RectM
    {
        public float x;
        public float y;
        public float width;
        public float height;

        public RectM(float x, float y, float w, float h)
        {
            this.x = x;
            this.y = y;
            this.width = w;
            this.height = h;
            return;
        }

        public float get_xMin()
        {
            return this.x;
        }

        public float get_yMin()
        {
            return this.y;
        }

        public float get_xMax()
        {
            return (this.x + this.width);
        }

        public float get_yMax()
        {
            return (this.y + this.height);
        }

        public V2 get_center()
        {
            return new V2((this.y + (this.height * 0.5f)));
        }

    }
}
