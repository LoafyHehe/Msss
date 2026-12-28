// ByteLab .NET CIL -> C# Decompiler
// Assembly   : BloodRedux (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BloodRedux
{
    public static class FusionBridge
    {
        private static PropertyInfo _hasServer;
        private static float _nextErr;

        public static void Init()
        {
            var local_0 = Assembly.GetType("LabFusion.Network.NetworkInfo");
            if (!Type.op_Inequality(null)) goto IL_003A;
            FusionBridge._hasServer = Type.GetProperty(24);
            if (<>O.<0>__Send) goto IL_005A;
            // IL_0049: ext_0x06
            <>O.<0>__Send = new (local_0);
            BloodManager.NetSend = new (local_0);
            Type.get_Assembly();
            MelonLogger.Msg("Fusion module registered - multiplayer sync is on.");
            return;
        }

        private static bool HasServer()
        {
            if (!PropertyInfo.op_Equality(null)) goto IL_000F;
            return 1;
            var local_0 = PropertyInfo.GetValue(null);
            local_0 = 1;
            return local_0;
        }

        private static void Send(Vector3 p, Vector3 n, Vector3 d, float dmg, float tf, bool player)
        {
            if (FusionBridge.HasServer()) goto IL_0008;
            return;
            new BloodHitData().Px = p.x;
            new BloodHitData().Py = p.y;
            new BloodHitData().Pz = p.z;
            new BloodHitData().Nx = n.x;
            new BloodHitData().Ny = n.y;
            new BloodHitData().Nz = n.z;
            new BloodHitData().Dx = d.x;
            new BloodHitData().Dy = d.y;
            new BloodHitData().Dz = d.z;
            new BloodHitData().Dmg = dmg;
            new BloodHitData().Tf = tf;
            new BloodHitData().Player = (player > 0);
            var local_0 = tok_0x2b00000a(new MessageRoute(0));
            var local_1 = Time.get_realtimeSinceStartup();
            if (FusionBridge._nextErr) goto IL_00BA;
            FusionBridge._nextErr = (local_1 + 10.0f);
            if (Exception.get_InnerException()) goto IL_00C9;
            Exception.get_InnerException();
            var local_2 = local_0;
            new BloodHitData();
            MelonLogger.Warning(String.Concat(Exception.get_Message()));
            return;
        }

    }
}
