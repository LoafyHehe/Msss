// ByteLab .NET CIL -> C# Decompiler
// Assembly   : BloodRedux (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BloodRedux
{
    internal sealed class Run
    {
        public Vector3 Top;
        public Vector3 Down;
        public Vector3 N;
        public Vector3 Right;
        public float Len;
        public float Max;
        public float Speed0;
        public float Width;
        public float Alpha;
        public float Wr;
        public float Wg;
        public float Wb;
        public int LineSlot;
        public int LineVer;
        public int BeadSlot;
        public int BeadVer;
        public ColInfo Ci;

        public Run()
        {
            this.LineSlot = -1;
            this.BeadSlot = -1;
            Object(this);
            return;
        }

    }
}
