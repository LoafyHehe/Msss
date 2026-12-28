// ByteLab .NET CIL -> C# Decompiler
// Assembly   : MadnessBlood (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BetterBlood
{
    internal sealed class StainBatch
    {
        public GameObject Go;
        public Mesh Mesh;
        public MeshRenderer Renderer;
        public Col Color;
        public Vector3> V;
        public Vector3> N;
        public Vector2> UV;
        public Color> C;
        public Il2CppStructArray`1<int> I;
        public int Verts;
        public int Idx;
        public int LiveVerts;
        public V3 Min;
        public V3 Max;
        public bool Dirty;
        public bool NeedsCompact;
        public float NextUpload;
        public readonly BakedStain> Segs;

        public StainBatch()
        {
            /*stack*/.Segs = new (this);
            Object(this);
            return;
        }

    }
}
