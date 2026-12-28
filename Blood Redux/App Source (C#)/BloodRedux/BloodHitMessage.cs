// ByteLab .NET CIL -> C# Decompiler
// Assembly   : BloodRedux (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BloodRedux
{
    public class BloodHitMessage : ModuleMessageHandler
    {
        protected override void OnHandleMessage(ReceivedMessage received)
        {
            var local_0 = tok_0x2b00000c();
            var local_1 = -2;
            var local_2 = ReceivedMessage.get_Sender();
            if (!local_2) goto IL_0022;
            local_1 = Convert.ToInt32(local_2);
            var local_3 = 2;
            new Vector3(local_0.Pz);
            new Vector3(local_0.Nz);
            new Vector3(local_0.Dz);
            (local_0.Player > 0);
            BloodManager.OnRemoteHit(local_1);
            MelonLogger.Warning(String.Concat(Exception.get_Message()));
            return;
        }

        public BloodHitMessage()
        {
            ModuleMessageHandler(this);
            return;
        }

    }
}
