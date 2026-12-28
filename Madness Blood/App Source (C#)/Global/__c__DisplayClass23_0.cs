// ByteLab .NET CIL -> C# Decompiler
// Assembly   : MadnessBlood (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

private sealed class <>c__DisplayClass23_0
{
    public float rot;
    public float along;
    public float across;
    public Harmonics h;

    public <>c__DisplayClass23_0()
    {
        Object(this);
        return;
    }

    internal float <Ellipse2>b__0(float th)
    {
        return (this * Harmonics.Eval(th));
    }

}
