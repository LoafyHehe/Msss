// ByteLab .NET CIL -> C# Decompiler
// Assembly   : BloodRedux (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BloodRedux
{
    public class BloodHitData
    {
        public float Px;
        public float Py;
        public float Pz;
        public float Nx;
        public float Ny;
        public float Nz;
        public float Dx;
        public float Dy;
        public float Dz;
        public float Dmg;
        public float Tf;
        public byte Player;

        public virtual Nullable`1<int> GetSize()
        {
            return new (48);
        }

        public virtual void Serialize(INetSerializer serializer)
        {
            INetSerializer.SerializeValue(this);
            INetSerializer.SerializeValue(this);
            INetSerializer.SerializeValue(this);
            INetSerializer.SerializeValue(this);
            INetSerializer.SerializeValue(this);
            INetSerializer.SerializeValue(this);
            INetSerializer.SerializeValue(this);
            INetSerializer.SerializeValue(this);
            INetSerializer.SerializeValue(this);
            INetSerializer.SerializeValue(this);
            INetSerializer.SerializeValue(this);
            INetSerializer.SerializeValue(this);
            return;
        }

        public BloodHitData()
        {
            Object(this);
            return;
        }

    }
}
