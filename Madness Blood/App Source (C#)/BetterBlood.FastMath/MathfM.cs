// ByteLab .NET CIL -> C# Decompiler
// Assembly   : MadnessBlood (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BetterBlood.FastMath
{
    public static class MathfM
    {
        public const float PI;
        public const float Deg2Rad;
        public const float Rad2Deg;
        public const float Epsilon;
        public const float Infinity;

        public static float Clamp(float v, float lo, float hi)
        {
            if (v < lo) goto IL_000C;
            if (v > hi) goto IL_000A;
            return v;
            return hi;
            return lo;
        }

        public static int Clamp(int v, int lo, int hi)
        {
            if (v < lo) goto IL_000C;
            if (v > hi) goto IL_000A;
            return v;
            return hi;
            return lo;
        }

        public static float Clamp01(float v)
        {
            if (v < 0.0f) goto IL_0018;
            if (v > 1.0f) goto IL_0012;
            return v;
            return 1.0f;
            return 0.0f;
        }

        public static float Min(float a, float b)
        {
            if (a < b) goto IL_0006;
            return b;
            return a;
        }

        public static float Max(float a, float b)
        {
            if (a > b) goto IL_0006;
            return b;
            return a;
        }

        public static int Min(int a, int b)
        {
            if (a < b) goto IL_0006;
            return b;
            return a;
        }

        public static int Max(int a, int b)
        {
            if (a > b) goto IL_0006;
            return b;
            return a;
        }

        public static float Min(float a, float b, float c)
        {
            return MathfM.Min(c);
        }

        public static float Max(float a, float b, float c)
        {
            return MathfM.Max(c);
        }

        public static float Abs(float v)
        {
            if (v < 0.0f) goto IL_000A;
            return v;
            return v;
        }

        public static int Abs(int v)
        {
            if (v < 0) goto IL_0006;
            return v;
            return v;
        }

        public static float Sqrt(float v)
        {
            return MathF.Sqrt(v);
        }

        public static float Sin(float v)
        {
            return MathF.Sin(v);
        }

        public static float Cos(float v)
        {
            return MathF.Cos(v);
        }

        public static float Tan(float v)
        {
            return MathF.Tan(v);
        }

        public static float Asin(float v)
        {
            return MathF.Asin(v);
        }

        public static float Acos(float v)
        {
            return MathF.Acos(v);
        }

        public static float Atan(float v)
        {
            return MathF.Atan(v);
        }

        public static float Atan2(float y, float x)
        {
            return MathF.Atan2(x);
        }

        public static float Pow(float a, float b)
        {
            return MathF.Pow(b);
        }

        public static float Exp(float v)
        {
            return MathF.Exp(v);
        }

        public static float Log(float v)
        {
            return MathF.Log(v);
        }

        public static float Log10(float v)
        {
            return MathF.Log10(v);
        }

        public static float Sign(float v)
        {
            if (v >= 0.0f) goto IL_000E;
            return -1.0f;
            return 1.0f;
        }

        public static float Floor(float v)
        {
            return MathF.Floor(v);
        }

        public static float Ceil(float v)
        {
            return MathF.Ceiling(v);
        }

        public static float Round(float v)
        {
            return MathF.Round(v);
        }

        public static int FloorToInt(float v)
        {
            return MathF.Floor(v);
        }

        public static int CeilToInt(float v)
        {
            return MathF.Ceiling(v);
        }

        public static int RoundToInt(float v)
        {
            return MathF.Round(v);
        }

        public static float Lerp(float a, float b, float t)
        {
            return (a + ((b - a) * MathfM.Clamp01(t)));
        }

        public static float LerpUnclamped(float a, float b, float t)
        {
            return (a + ((b - a) * t));
        }

        public static float InverseLerp(float a, float b, float v)
        {
            return 0.0f;
            return MathfM.Clamp01(((v - a) / (b - a)));
        }

        public static float Repeat(float t, float len)
        {
            return MathfM.Clamp(len);
        }

        public static float PingPong(float t, float len)
        {
            return (len - MathfM.Abs((t - len)));
        }

        public static bool Approximately(float a, float b)
        {
            return ((MathfM.Abs(a) * MathfM.Max(MathfM.Abs(b))) < MathfM.Max(1.1E-44f));
        }

        public static float SmoothStep(float from, float to, float t)
        {
            return ((to * t) + (from * (1.0f - t)));
        }

        public static float MoveTowards(float cur, float target, float maxDelta)
        {
            if (MathfM.Abs((target - cur)) <= maxDelta) goto IL_0018;
            return (cur + (MathfM.Sign((target - cur)) * maxDelta));
            return target;
        }

        public static float PerlinNoise(float x, float y)
        {
            return Mathf.PerlinNoise(y);
        }

    }
}
