// ByteLab .NET CIL -> C# Decompiler
// Assembly   : MadnessBlood (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BetterBlood.FastMath
{
    public struct Col
    {
        public float r;
        public float g;
        public float b;
        public float a;
        public static readonly Col white;
        public static readonly Col black;
        public static readonly Col clear;

        public Col(float r, float g, float b, float a)
        {
            this.r = r;
            this.g = g;
            this.b = b;
            this.a = a;
            return;
        }

        public Col(float r, float g, float b)
        {
            this.r = r;
            this.g = g;
            this.b = b;
            this.a = 1.0f;
            return;
        }

        public static Color op_Implicit(Col c)
        {
            // IL_0002: ext_0x15
            var local_0 = ref local_0;
            ref local_0.r = c.r;
            ref local_0.g = c.g;
            ref local_0.b = c.b;
            ref local_0.a = c.a;
            return local_0;
        }

        public static Col op_Implicit(Color c)
        {
            return new Col(c.a);
        }

        public static Col op_Multiply(Col c, float d)
        {
            return new Col((c.a * d));
        }

        public static Col op_Multiply(float d, Col c)
        {
            return new Col((c.a * d));
        }

        public static Col op_Multiply(Col a, Col b)
        {
            return new Col((a.a * b.a));
        }

        public static Col op_Addition(Col a, Col b)
        {
            return new Col((a.a + b.a));
        }

        public static Col op_Subtraction(Col a, Col b)
        {
            return new Col((a.a - b.a));
        }

        public static Col op_Division(Col c, float d)
        {
            return new Col((c.a / d));
        }

        public static Col Lerp(Col a, Col b, float t)
        {
            return Col.op_Addition(Col.op_Multiply(t));
        }

        private static Col()
        {
            Col.white = new Col(1.0f);
            Col.black = new Col(1.0f);
            Col.clear = new Col(0.0f);
            return;
        }

    }
}
