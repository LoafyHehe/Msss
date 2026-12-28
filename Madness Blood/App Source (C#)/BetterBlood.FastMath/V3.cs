// ByteLab .NET CIL -> C# Decompiler
// Assembly   : MadnessBlood (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BetterBlood.FastMath
{
    public struct V3
    {
        public float x;
        public float y;
        public float z;
        public static readonly V3 zero;
        public static readonly V3 one;
        public static readonly V3 up;
        public static readonly V3 down;
        public static readonly V3 right;
        public static readonly V3 left;
        public static readonly V3 forward;
        public static readonly V3 back;

        public V3(float x, float y, float z)
        {
            this.x = x;
            this.y = y;
            this.z = z;
            return;
        }

        public V3(float x, float y)
        {
            this.x = x;
            this.y = y;
            this.z = 0.0f;
            return;
        }

        public static Vector3 op_Implicit(V3 v)
        {
            // IL_0002: ext_0x15
            ref local_0.x = v.x;
            ref local_0.y = v.y;
            ref local_0.z = v.z;
            return local_0;
        }

        public static V3 op_Implicit(Vector3 v)
        {
            return new V3(v.z);
        }

        public static V3 op_Implicit(V2 v)
        {
            return new V3(0.0f);
        }

        public static V2 op_Implicit(V3 v)
        {
            return new V2(v.y);
        }

        public static V3 op_Addition(V3 a, V3 b)
        {
            return new V3((a.z + b.z));
        }

        public static V3 op_Subtraction(V3 a, V3 b)
        {
            return new V3((a.z - b.z));
        }

        public static V3 op_UnaryNegation(V3 a)
        {
            return new V3(a.z);
        }

        public static V3 op_Multiply(V3 a, float d)
        {
            return new V3((a.z * d));
        }

        public static V3 op_Multiply(float d, V3 a)
        {
            return new V3((a.z * d));
        }

        public static V3 op_Division(V3 a, float d)
        {
            var local_0 = (1.0f / d);
            return new V3((a.z * local_0));
        }

        public float get_Item(int i)
        {
            if (!i) goto IL_0015;
            if (i == 1) goto IL_000E;
            return this.z;
            return this.y;
            return this.x;
        }

        public void set_Item(int i, float value)
        {
            if (i) goto IL_000B;
            this.x = value;
            return;
            this.y = value;
            return;
            this.z = value;
            return;
        }

        public float get_sqrMagnitude()
        {
            return (((this.x * this.x) + (this.y * this.y)) + (this.z * this.z));
        }

        public float get_magnitude()
        {
            return MathF.Sqrt((((this.x * this.x) + (this.y * this.y)) + (this.z * this.z)));
        }

        public V3 get_normalized()
        {
            var local_0 = MathF.Sqrt((((this.x * this.x) + (this.y * this.y)) + (this.z * this.z)));
            if (local_0 > 1.0E-5f) goto IL_003D;
            return V3.zero;
            return new V3((this.z / local_0));
        }

        public void Normalize()
        {
            V3.get_normalized();
            return;
        }

        public static float Dot(V3 a, V3 b)
        {
            return (((a.x * b.x) + (a.y * b.y)) + (a.z * b.z));
        }

        public static V3 Cross(V3 a, V3 b)
        {
            return new V3(((a.x * b.y) - (a.y * b.x)));
        }

        public static float Distance(V3 a, V3 b)
        {
            var local_0 = V3.op_Subtraction(b);
            return V3.get_magnitude();
        }

        public static V3 Lerp(V3 a, V3 b, float t)
        {
            return V3.op_Addition(V3.op_Multiply(t));
        }

        public static V3 LerpUnclamped(V3 a, V3 b, float t)
        {
            return V3.op_Addition(V3.op_Multiply(t));
        }

        public static V3 Scale(V3 a, V3 b)
        {
            return new V3((a.z * b.z));
        }

        public static V3 Min(V3 a, V3 b)
        {
            return new V3(MathF.Min(b.z));
        }

        public static V3 Max(V3 a, V3 b)
        {
            return new V3(MathF.Max(b.z));
        }

        public static V3 Project(V3 v, V3 n)
        {
            var local_0 = V3.Dot(n);
            if (local_0 < 1.0E-12f) goto IL_0020;
            return V3.op_Multiply((V3.Dot(n) / local_0));
            return V3.zero;
        }

        public static V3 ProjectOnPlane(V3 v, V3 n)
        {
            var local_0 = V3.Dot(n);
            if (local_0 < 1.0E-12f) goto IL_0026;
            return V3.op_Subtraction(V3.op_Multiply((V3.Dot(n) / local_0)));
            return v;
        }

        public static V3 Reflect(V3 d, V3 n)
        {
            return V3.op_Subtraction(V3.op_Multiply(n));
        }

        public static V3 ClampMagnitude(V3 v, float max)
        {
            var local_0 = V3.get_sqrMagnitude();
            if (local_0 > (max * max)) goto IL_0010;
            return v;
            return V3.op_Multiply((max / MathF.Sqrt(local_0)));
        }

        public static float Angle(V3 a, V3 b)
        {
            var local_0 = MathF.Sqrt((/*stack*/ * V3.get_sqrMagnitude()));
            return 0.0f;
            return (MathF.Acos(MathfM.Clamp(1.0f)) * 57.295776f);
        }

        public static V3 MoveTowards(V3 a, V3 b, float maxDelta)
        {
            var local_0 = V3.op_Subtraction(a);
            var local_1 = V3.get_magnitude();
            if (local_1 <= maxDelta) goto IL_0030;
            if (local_1 < 1.0E-6f) goto IL_0030;
            return V3.op_Addition(V3.op_Multiply(maxDelta));
            return b;
        }

        public override string ToString()
        {
            return DefaultInterpolatedStringHandler.ToStringAndClear(ref local_0);
        }

        private static V3()
        {
            V3.zero = new V3(0.0f);
            V3.one = new V3(1.0f);
            V3.up = new V3(0.0f);
            V3.down = new V3(0.0f);
            V3.right = new V3(0.0f);
            V3.left = new V3(0.0f);
            V3.forward = new V3(1.0f);
            V3.back = new V3(-1.0f);
            return;
        }

    }
}
