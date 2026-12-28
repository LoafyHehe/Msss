// ByteLab .NET CIL -> C# Decompiler
// Assembly   : MadnessBlood (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

private sealed class <>c__DisplayClass21_0
{
    public Harmonics h;
    public float[] lh;
    public float[] la;
    public float[] lw;
    public int lobes;

    public <>c__DisplayClass21_0()
    {
        Object(this);
        return;
    }

    internal float <Pool>g__R|0(float th)
    {
        var local_0 = (this * Harmonics.Eval(th));
        var local_1 = 0;
        // goto IL_0049
        local_0 = (this.la + (SplatMesh.AngleDiff(local_1) * MathfM.Exp(SplatMesh.Sq((this.lw / local_1)))));
        local_1 = (local_1 + 1);
        if (local_1 < this.lobes) goto IL_0017;
        return local_0;
    }

}
