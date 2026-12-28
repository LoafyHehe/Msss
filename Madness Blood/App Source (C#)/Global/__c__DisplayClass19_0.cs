// ByteLab .NET CIL -> C# Decompiler
// Assembly   : MadnessBlood (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

private sealed class <>c__DisplayClass19_0
{
    public float a;
    public float b;
    public Harmonics h;
    public float tail;
    public float r0;

    public <>c__DisplayClass19_0()
    {
        Object(this);
        return;
    }

    internal float <Splat>g__Main|0(float th)
    {
        var local_0 = (this * Harmonics.Eval(th));
        if (0.0f) goto IL_0039;
        local_0 = ((this.r0 * this.tail) + (th * MathfM.Exp(SplatMesh.Sq((SplatMesh.AngleDiff(1.5707964f) / 0.3f)))));
        return local_0;
    }

}
