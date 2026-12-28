// ByteLab .NET CIL -> C# Decompiler
// Assembly   : BloodRedux (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BloodRedux
{
    internal sealed class Wound
    {
        public Npc N;
        public Transform Bone;
        public Rigidbody Rb;
        public Vector3 Local;
        public Vector3 LocalN;
        public float Born;
        public float Rate;
        public float Tau;
        public float NextDrip;
        public float SpurtEnd;
        public float NextPulse;
        public float Pw;
        public float Oxy;
        public bool Head;
        public bool Chest;
        public bool DeadApplied;

        public Wound()
        {
            Object(this);
            return;
        }

    }
}
