// ByteLab .NET CIL -> C# Decompiler
// Assembly   : BloodRedux (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BloodRedux
{
    internal sealed class Npc
    {
        public long Key;
        public int Mode;
        public Transform Root;
        public PuppetMaster Pm;
        public bool Dead;
        public float DeadAt;
        public float NextPoll;
        public float LastHit;

        public bool get_Gone()
        {
            if (Object.op_Equality(null)) goto IL_0025;
            if (this.Mode) goto IL_0023;
            return Object.op_Equality(null);
            return 0;
            return 1;
        }

        public bool CheckDead()
        {
            return U.PlayerDead(local_0);
            if (this.Mode) goto IL_0029;
            return U.ReadBool(0);
            return 0;
        }

        public Npc()
        {
            Object(this);
            return;
        }

    }
}
