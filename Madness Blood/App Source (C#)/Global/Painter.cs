// ByteLab .NET CIL -> C# Decompiler
// Assembly   : MadnessBlood (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

private sealed class Painter : MulticastDelegate
{
    public Painter(object object, IntPtr method);

    public virtual V2 Invoke(float u, float v);

    public virtual IAsyncResult BeginInvoke(float u, float v, AsyncCallback callback, object object);

    public virtual V2 EndInvoke(IAsyncResult result);

}
