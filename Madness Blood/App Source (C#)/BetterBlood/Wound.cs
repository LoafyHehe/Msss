// ByteLab .NET CIL -> C# Decompiler
// Assembly   : MadnessBlood (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BetterBlood
{
    internal sealed class Wound
    {
        public Transform Anchor;
        public Transform Body;
        public float BodyReach;
        public V3 LocalPos;
        public V3 LocalNormal;
        public V3 Pos;
        public V3 Normal;
        public float Intensity;
        public float Age;
        public float Duration;
        public float NextPulse;
        public float NextFlow;
        public float NextLight;
        public float Light;
        public Func`1<bool> Alive;
        public bool Player;
        public bool WasDead;
        public bool Anchored;
        public Col Color;
        public IntPtr Source;
        public Jet Dribble;
        public V3 Vel;
        public bool HasVel;

        public Wound()
        {
            this.Light = 1.0f;
            Object(this);
            return;
        }

    }
}
