// ByteLab .NET CIL -> C# Decompiler
// Assembly   : MadnessBlood (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

private struct Harmonics
{
    private float[] _amp;
    private float[] _phase;
    private int _k0;
    private int _scallopK;
    private float _scallopAmp;
    private float _scallopPhase;

    public static Harmonics Make(int k0, int k1, float amp, int scallopK, float scallopAmp)
    {
        // IL_0002: ext_0x15
        ref local_1._k0 = k0;
        ref local_1._amp = new Single[((k1 - k0) + 1)];
        ref local_1._phase = new Single[((k1 - k0) + 1)];
        ref local_1._scallopK = scallopK;
        ref local_1._scallopAmp = scallopAmp;
        k0._scallopPhase = (Rng.get_value() * 6.283f);
        var local_0 = local_1;
        var local_2 = 0;
        // goto IL_0095
        local_2 = (local_2 + 1);
        if (local_2 < local_0._amp.Length) goto IL_005B;
        return local_0;
    }

    public float Eval(float th)
    {
        var local_0 = 1.0f;
        var local_1 = 0;
        // goto IL_0033
        local_0 = (local_1 + (((this._k0 + local_1) * th) * MathfM.Sin((this._phase + local_1))));
        local_1 = (local_1 + 1);
        if (local_1 < this._amp.Length) goto IL_000A;
        if (this._scallopK <= 0) goto IL_0071;
        local_0 = (local_0 + (this._scallopAmp * MathfM.Abs(MathfM.Sin((((this._scallopK * th) * 0.5f) + this._scallopPhase)))));
        return local_0;
    }

}
