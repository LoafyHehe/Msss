// ByteLab .NET CIL -> C# Decompiler
// Assembly   : MadnessBlood (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BetterBlood
{
    internal sealed class Stain
    {
        public GameObject Go;
        public Transform T;
        public MeshRenderer Renderer;
        public Mesh Mesh;
        public StainKind Kind;
        public bool Parented;
        public float Born;
        public float Life;
        public float Light;
        public float LastAlpha;
        public float Offset;
        public Col Color;
        public int ColorKey;
        public int VertCount;
        public float Scale;
        public float BuiltLength;
        public float Seed;
        public float DoneAt;
        public V3[] LocalV;
        public V3[] LocalN;
        public V2[] LocalUV;
        public int[] LocalT;
        public V3 Point;
        public V3 Normal;
        public float Radius;
        public float Stretch;
        public float Area;
        public float TargetRadius;
        public float CheckedRadius;
        public float MaxRadius;
        public V3 Down;
        public float Length;
        public float MaxLength;
        public float Width;
        public float Rate;
        public float NextEdgeCheck;
        public bool Done;

        public Stain()
        {
            this.LastAlpha = -1.0f;
            this.Scale = 1.0f;
            this.Stretch = 1.0f;
            Object(this);
            return;
        }

    }
}
