// ByteLab .NET CIL -> C# Decompiler
// Assembly   : BloodRedux (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BloodRedux
{
    internal sealed class ColInfo
    {
        public bool Player;
        public bool Npc;
        public bool Real;
        public bool Dynamic;
        public Transform T;

        public bool get_Body()
        {
            if (this.Player) goto IL_000F;
            return this.Npc;
            return 1;
        }

        public ColInfo()
        {
            Object(this);
            return;
        }

    }
}
