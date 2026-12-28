// ByteLab .NET CIL -> C# Decompiler
// Assembly   : BloodRedux (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BloodRedux
{
    internal static class Impacts
    {
        private static readonly float[] RoundR;
        private static int _wallLog;
        private static int _castLog;

        public static Vector3 RandTangent(Vector3 n)
        {
            if (Mathf.Abs(n.y) < 0.9f) goto IL_001A;
            // goto IL_001F
            var local_0 = Vector3.Cross(Vector3.get_up());
            return Quaternion.op_Multiply(local_0);
        }

        public static bool Cast(Vector3 a, Vector3 b, int mask, RaycastHit hit, ColInfo ci)
        {
            // IL_0001: ext_0x15
            var local_0 = Vector3.op_Subtraction(a);
            var local_1 = Vector3.get_magnitude();
            return 0;
            local_0 = Vector3.op_Division(local_1);
            var local_2 = 0;
            // goto IL_014B
            if (Physics.Raycast(1)) goto IL_0044;
            return 0;
            var local_4 = RaycastHit.get_collider();
            if (!Object.op_Equality(null)) goto IL_0059;
            return 0;
            var local_5 = ColCache.Get(local_4);
            if (ColInfo.get_Body()) goto IL_0087;
            if (local_5.Real) goto IL_00B8;
            if (RaycastHit.get_normal().y <= 0.7f) goto IL_009A;
            var local_6 = (RaycastHit.get_distance() + 0.003f);
            local_1 = (local_1 - local_6);
            return 0;
            if (Impacts._castLog >= 6) goto IL_0139;
            Impacts._castLog = (Impacts._castLog + 1);
            return 1;
            local_2 = (local_2 + 1);
            // IL_014F: ext_0xFF
            return 0;
        }

        public static void Land(Vector3 p, Vector3 n, ColInfo ci, Vector3 v, float size, bool drip, float vol, int gen, float oxy)
        {
            var local_0 = Time.get_realtimeSinceStartup();
            if (U.EyeOk) goto IL_0014;
            // goto IL_0028
            var local_11 = Vector3.op_Subtraction(U.EyePos);
            var local_1 = Vector3.get_magnitude();
            (Settings.get_DetailDist() * 1.6f);
            return;
            var local_2 = Vector3.get_magnitude();
            if (local_2 > 0.01f) goto IL_0050;
            // goto IL_0057
            var local_3 = Vector3.op_Division(local_2);
            var local_4 = Mathf.Abs(Vector3.Dot(n));
            var local_5 = ((0.95f * U.R(1.35f)) * Cfg.F(20));
            if (Atlas.Ready) goto IL_00A2;
            Vector3.op_UnaryNegation(n);
            (1.45f * (local_2 + (Mathf.Min(9.0f) * 0.17f)));
            return;
            var local_6 = U.R(1.1f);
            var local_7 = (0.8f.r * local_6);
            var local_8 = (0.8f.g * local_6);
            var local_9 = (0.8f.b * local_6);
            var local_10 = (0.0016f + (local_1 * 1.8E-4f));
            if (!(Decals.Ready)) goto IL_050A;
            var local_12 = Mathf.Lerp(Mathf.Clamp01(((local_5 - 0.003f) / 0.01f)));
            var local_13 = Vector3.op_Subtraction(Vector3.op_Multiply(Vector3.Dot(n)));
            if (!drip) goto IL_0146;
            if (n.y > 0.6f) goto IL_014F;
            if (!drip) goto IL_0163;
            var local_14 = (U.R((local_4 / 0.74f)) < 0.6f);
            // goto IL_0188
            if (local_5 > 0.005f) goto IL_0185;
            // goto IL_0186
            local_14 = 2;
            var local_15 = Impacts.RandTangent(n);
            var local_17 = (Impacts.RoundR / local_14);
            var local_16 = (Impacts.RoundR / local_14);
            // goto IL_026D
            var local_20 = Mathf.Clamp(4.0f);
            local_1 = 0.28f;
            // goto IL_01E3
            var local_21 = 0;
            if (local_21) goto IL_01FB;
            if (U.R((local_5 > 0.01f)) < 0.5f) goto IL_01F8;
            // goto IL_01FC
            // goto IL_01FC
            local_14 = 5;
            if (Vector3.get_sqrMagnitude() > 1.0E-6f) goto IL_0214;
            // goto IL_021B
            local_15 = Vector3.get_normalized();
            if (local_21) goto IL_022A;
            // goto IL_022F
            var local_22 = (0.8f * 1.1f);
            var local_23 = ((local_22 * local_20) * 1.4f);
            if (!local_21) goto IL_0259;
            local_17 = (local_22 / 0.56f);
            local_16 = (local_23 / 1.5f);
            // goto IL_026D
            local_17 = (local_22 / 0.38f);
            local_16 = (local_23 / 1.56f);
            local_16 = Mathf.Min(0.8f);
            local_17 = Mathf.Min(0.8f);
            var local_18 = Vector3.Cross(local_15);
            if (Impacts._wallLog >= 6) goto IL_031B;
            if (!Object.op_Inequality(null)) goto IL_031B;
            Impacts._wallLog = (Impacts._wallLog + 1);
            Decals.PutRaw(ref local_19);
            local_5.tok_0x1e000001 = 0.008f;
            if (!(Cfg.B(local_0))) goto IL_04CD;
            var local_24 = ((local_5 / 0.01f) + (1.0f * Mathf.Clamp(3.5f)));
            if (local_14 < 3) goto IL_03A3;
            // goto IL_03A4
            var local_25 = 0;
            var local_26 = 0;
            // goto IL_04C4
            var local_27 = (0.1f * U.R(0.26f));
            if (!local_25) goto IL_040D;
            var local_28 = Vector3.op_Addition(Vector3.op_Multiply((U.R(0.8f) * local_5)));
            // goto IL_045B
            var local_31 = U.R(6.2831855f);
            var local_32 = (U.R(2.0f) * local_5);
        }

        private static Impacts()
        {
            Impacts.RoundR = RuntimeHelpers.InitializeArray(new Single[3]);
            return;
        }

    }
}
