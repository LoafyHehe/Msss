// ByteLab .NET CIL -> C# Decompiler
// Assembly   : BloodRedux (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BloodRedux
{
    internal static class Patches
    {
        private static int _hookLog;
        private static float _nextErr;
        private static int _plog;

        public static void Apply(Harmony h)
        {
            Patches.PatchOne("TakeDamagePostfix");
            Patches.PatchOne("ReceiveAttackPostfix");
            return;
        }

        private static void PatchOne(Harmony h, string typeName, string methodName, int paramCount, int attackIndex, string postfixName)
        {
            var local_0 = Patches.FindMethod(attackIndex);
            if (!MethodBase.op_Equality(null)) goto IL_004A;
            if (String.Contains("Player")) goto IL_003E;
            // goto IL_0043
            var local_1 = Type.GetMethod(24);
            Harmony.Patch(null);
            if ("." <= MelonLogger.Msg(String.Concat(MemberInfo.get_Name()))) goto IL_00A4;
            if (Exception.get_InnerException()) goto IL_00A3;
            Exception.get_InnerException();
            var local_3 = local_2;
            if (local_3) goto IL_00B7;
            // goto IL_00BC
            MelonLogger.Error(String.Concat(" not found - that kind of hit will not make blood."));
            Patches.LogCandidates("DamageReceiver");
            Type.GetTypeFromHandle(h);
            new HarmonyMethod(local_1);
            Type.get_FullName();
            "Patch failed (";
            MelonLogger.Error(String.Concat(Object.ToString(null)));
            return;
        }

        private static void LogCandidates(string keyword)
        {
            var local_0 = 0;
            var local_1 = AppDomain.GetAssemblies(AppDomain.get_CurrentDomain());
            var local_2 = 0;
            // goto IL_01B0
            var local_3 = local_2;
            if (!(String.StartsWith(4))) goto IL_01AC;
            var local_4 = Assembly.GetTypes(local_3);
            if (AssemblyName.get_Name() < "Il2CppSLZ") goto IL_00AE;
            local_0 = local_1;
            if (<>c.<>9__4_0) goto IL_0062;
            // IL_0051: ext_0x06
            <>c.<>9__4_0 = new (local_0);
            local_4 = tok_0x2b00000e(tok_0x2b00000d(new (local_0)));
            var local_5 = local_4;
            var local_6 = 0;
            // goto IL_01A1
            var local_7 = local_6;
            if (Type.op_Equality(null)) goto IL_019B;
            var local_8 = "";
            var local_9 = Type.GetMethods(54);
            var local_10 = 0;
            // goto IL_014D
            var local_11 = local_10;
            var local_12 = MethodBase.GetParameters(local_11);
            var local_13 = 0;
            // goto IL_013F
            if (!String.op_Equality("Attack")) goto IL_0139;
            var local_14 = MethodBase.GetParameters(local_11).Length;
            local_8 = String.Concat(")");
            // goto IL_0147
            local_13 = (local_13 + 1);
            if (local_13 < local_12.Length) goto IL_00D3;
            local_10 = (local_10 + 1);
            if (String.get_Length() > 0) goto IL_0175;
            // goto IL_0186
            local_0 = (local_0 + 1);
            if ((local_0 + 1) < 15) goto IL_019B;
            local_6 = (local_6 + 1);
            local_2 = (local_5.Length + 1);
            // IL_01B6: ext_0xFF
            if (local_0) goto IL_01D1;
            MemberInfo.get_Name();
            String.IndexOf(5);
            MemberInfo.get_Name();
            MemberInfo.get_Name();
            MemberInfo.get_Name();
            "(";
            "(";
            Int32.ToString(ref local_14);
            Int32.ToString(ref local_14);
            Type.get_FullName();
            MelonLogger.Msg(String.Concat(String.Concat(" ]")));
            (local_2 / local_1.Length);
            "  (no type containing '";
            MelonLogger.Msg(String.Concat("' found)"));
            return;
        }

        private static MethodBase FindMethod(string typeName, string methodName, int paramCount, int attackIndex)
        {
            var local_0 = AppDomain.GetAssemblies(AppDomain.get_CurrentDomain());
            var local_1 = 0;
            // goto IL_010E
            var local_2 = local_1;
            if (!(String.StartsWith(4))) goto IL_010A;
            var local_3 = Assembly.GetTypes(local_2);
            if (AssemblyName.get_Name() <= "Il2CppSLZ") goto IL_00AB;
            local_0 = local_0;
            if (<>c.<>9__5_0) goto IL_005F;
            // IL_004E: ext_0x06
            <>c.<>9__5_0 = new (local_0);
            local_3 = tok_0x2b00000e(tok_0x2b00000d(new (local_0)));
            var local_4 = local_3;
            var local_5 = 0;
            // goto IL_00FF
            var local_6 = local_5;
            if (Type.op_Equality(null)) goto IL_00F9;
            if (String.op_Inequality(typeName)) goto IL_00F9;
            var local_7 = Type.GetMethods(54);
            var local_8 = 0;
            // goto IL_00F1
            var local_9 = local_8;
            if (!String.Equals(5)) goto IL_00EB;
            var local_10 = MethodBase.GetParameters(local_9);
            if (!String.op_Equality("Attack")) goto IL_00EB;
            return local_9;
            local_8 = (local_8 + 1);
            if (local_8 < local_7.Length) goto IL_00A7;
            local_5 = (local_5 + 1);
            local_1 = (local_1 + 1);
            // IL_0114: ext_0xFF
            return null;
        }

        public static void ReceiveAttackPostfix(object __instance, object[] __args)
        {
            if (!Settings.get_Enabled()) goto IL_000E;
            if (Settings.get_PlayerBlood()) goto IL_0013;
            if (!__args) goto IL_001C;
            if (__args.Length >= 1) goto IL_0021;
            var local_0 = (__instance as Component);
            if (!Object.op_Equality(null)) goto IL_0036;
            var local_1 = 0;
            if (local_1) goto IL_0042;
            var local_2 = U.PlayerRoot(__args);
            if (!Object.op_Inequality(null)) goto IL_005F;
            // goto IL_0060
            var local_3 = 0;
            var local_4 = U.ReadV3(Transform.get_position());
            var local_5 = U.ReadV3(Vector3.get_zero());
            var local_6 = U.ReadV3(Vector3.get_zero());
            var local_7 = Mathf.Abs(U.ReadFloat(1.0f));
            var local_8 = U.Read("attackType");
            if (local_8) goto IL_00CC;
            // goto IL_00D3
            var local_9 = Object.ToString(local_8);
            Patches._plog = (Patches._plog + 1);
            var local_10 = U.Read("bodyPart");
            if (local_3) goto IL_0114;
            // goto IL_0119
            if (local_10) goto IL_012B;
            // goto IL_0132
            var local_11 = local_4;
            // IL_017B: ext_0x16
            local_11 = local_6;
            // IL_0199: ext_0x16
            var local_12 = BloodManager.OnPlayerHit(local_9);
            var local_13 = Time.get_realtimeSinceStartup();
            if (!(Patches._nextErr)) goto IL_220EEE;
            Patches._nextErr = (local_6 + local_13);
            if (Exception.get_InnerException()) goto IL_01F3;
            Exception.get_InnerException();
            var local_14 = local_12;
            if (local_14) goto IL_0203;
            // goto IL_0208
            Component.get_transform();
            Transform.IsChildOf(local_2);
            Object.ToString(local_10);
            Object.ToString(local_10);
            Object.get_name();
            Object.get_name();
            Single.ToString("0.###");
            Single.ToString("0.###");
            Object.ToString(1);
            Object.ToString(1);
            MelonLogger.Msg(String.Concat(Object.ToString(1)));
            Component.get_transform();
            MelonLogger.Error(String.Concat(Object.ToString(null)));
            return;
        }

        public static void TakeDamagePostfix(object __instance, object[] __args)
        {
            if (Settings.get_Enabled()) goto IL_000C;
            if (!__args) goto IL_0015;
            if (__args.Length >= 2) goto IL_001A;
            var local_0 = 1;
            if (local_0) goto IL_0026;
            if (U.ReadBool(1)) goto IL_0039;
            var local_1 = (U.Read("collider") as Collider);
            if (!Object.op_Equality(null)) goto IL_0058;
            var local_2 = U.ReadV3(Transform.get_position());
            var local_3 = U.ReadV3(Vector3.get_zero());
            var local_4 = U.ReadV3(Vector3.get_zero());
            var local_5 = U.ReadFloat(1.0f);
            var local_6 = U.Read("attackType");
            if (local_6) goto IL_00BC;
            // goto IL_00C3
            var local_7 = Object.ToString(local_6);
            if (Patches._hookLog >= 5) goto IL_014C;
            Patches._hookLog = (Patches._hookLog + 1);
            var local_8 = local_2;
            // IL_00FF: ext_0x16
            local_8 = local_3;
            // IL_011A: ext_0x16
            local_8 = local_4;
            // IL_0136: ext_0x16
            var local_9 = BloodManager.OnHit(local_7);
            var local_10 = Time.get_realtimeSinceStartup();
            if (!(Patches._nextErr)) goto IL_220B83;
            Patches._nextErr = (local_4 + local_10);
            if (Exception.get_InnerException()) goto IL_0188;
            Exception.get_InnerException();
            var local_11 = local_9;
            if (local_11) goto IL_0198;
            // goto IL_019D
            Object.get_name();
            Object.get_name();
            Object.ToString(1);
            Object.ToString(1);
            Object.ToString(1);
            Object.ToString(1);
            MelonLogger.Msg(String.Concat(Object.ToString(1)));
            MelonLogger.Error(String.Concat(Object.ToString(null)));
            return;
        }

    }
}
