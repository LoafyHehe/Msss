// ByteLab .NET CIL -> C# Decompiler
// Assembly   : MadnessBlood (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BetterBlood
{
    internal struct BloodHit
    {
        public Transform Anchor;
        public V3 Point;
        public V3 Normal;
        public V3 Direction;
        public float Damage;
        public AttackType Type;
        public Collider Collider;
        public Func`1<bool> Alive;
        public bool Player;
        public bool Head;
        public Col Color;
    }
}
