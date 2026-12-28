// ByteLab .NET CIL -> C# Decompiler
// Assembly   : BloodRedux (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BloodRedux
{
    internal sealed class Def
    {
        public P Id;
        public string Key;
        public string Label;
        public K Kind;
        public float Min;
        public float Max;
        public float Step;
        public float Default;
        public float Perf;
        public float Redux;
        public float Fun;
        public bool InPreset;
        public Type EnumType;

        public float Preset(int i)
        {
            if (!i) goto IL_0015;
            if (i == 1) goto IL_000E;
            return this.Fun;
            return this.Redux;
            return this.Perf;
        }

        public Def()
        {
            Object(this);
            return;
        }

    }
}
