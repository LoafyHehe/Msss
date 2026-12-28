// ByteLab .NET CIL -> C# Decompiler
// Assembly   : BloodRedux (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

private sealed class <>c__DisplayClass10_0
{
    public P id;

    public <>c__DisplayClass10_0()
    {
        Object(this);
        return;
    }

    internal void <AddParam>b__0(bool v)
    {
        if (!Menu._suppress) goto IL_0008;
        return;
        if (v) goto IL_0018;
        // goto IL_001D
        Cfg.Set(1.0f);
        return;
    }

    internal void <AddParam>b__2(float v)
    {
        if (!Menu._suppress) goto IL_0008;
        return;
        Cfg.Set(v);
        return;
    }

    internal void <AddParam>b__4(Enum v)
    {
        if (!Menu._suppress) goto IL_0008;
        return;
        Cfg.Set(Convert.ToInt32(v));
        return;
    }

}
