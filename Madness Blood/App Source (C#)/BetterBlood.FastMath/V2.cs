// ByteLab .NET CIL -> C# Decompiler
// Assembly   : MadnessBlood (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BetterBlood.FastMath
{
    public struct V2
    {
        public float x;
        public float y;
        public static readonly V2 zero;
        public static readonly V2 one;
        public static readonly V2 up;
        public static readonly V2 down;
        public static readonly V2 left;
        public static readonly V2 right;

        public V2(float x, float y)
        {
            this.x = x;
            this.y = y;
            return;
        }

        public static Vector2 op_Implicit(V2 v)
        {
            // IL_0002: ext_0x15
            ref local_0.x = v.x;
            ref local_0.y = v.y;
            return local_0;
        }

        public static V2 op_Implicit(Vector2 v)
        {
            return new V2(v.y);
        }

        public static V2 op_Addition(V2 a, V2 b)
        {
            return new V2((a.y + b.y));
        }

        public static V2 op_Subtraction(V2 a, V2 b)
        {
            return new V2((a.y - b.y));
        }

        public static V2 op_UnaryNegation(V2 a)
        {
            return new V2(a.y);
        }

        public static V2 op_Multiply(V2 a, float d)
        {
            return new V2((a.y * d));
        }

        public static V2 op_Multiply(float d, V2 a)
        {
            return new V2((a.y * d));
        }

        public static V2 op_Division(V2 a, float d)
        {
            return new V2((a.y / d));
        }

        public float get_sqrMagnitude()
        {
            return ((this.x * this.x) + (this.y * this.y));
        }

        public float get_magnitude()
        {
            return MathF.Sqrt(((this.x * this.x) + (this.y * this.y)));
        }

        public V2 get_normalized()
        {
            var local_0 = MathF.Sqrt(((this.x * this.x) + (this.y * this.y)));
            if (local_0 > 1.0E-5f) goto IL_002F;
            return V2.zero;
            return new V2((this.y / local_0));
        }

        public static float Dot(V2 a, V2 b)
        {
            return ((a.x * b.x) + (a.y * b.y));
        }

        public static float Distance(V2 a, V2 b)
        {
            var local_0 = V2.op_Subtraction(b);
            return V2.get_magnitude();
        }

        public static V2 Lerp(V2 a, V2 b, float t)
        {
            return V2.op_Addition(V2.op_Multiply(t));
        }

        public static V2 Scale(V2 a, V2 b)
        {
            return new V2((a.y * b.y));
        }

        private static V2()
        {
            V2.zero = new V2(0.0f);
            V2.one = new V2(1.0f);
            V2.up = new V2(1.0f);
            V2.down = new V2(-1.0f);
            V2.left = new V2(0.0f);
            V2.right = new V2(0.0f);
            return;
        }

    }
}
