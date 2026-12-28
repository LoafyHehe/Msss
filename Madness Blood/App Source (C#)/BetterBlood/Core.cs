// ByteLab .NET CIL -> C# Decompiler
// Assembly   : MadnessBlood (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BetterBlood
{
    public class Core : MelonMod
    {
        private KeyCode _testKey;
        private bool _inputBroken;
        private bool _menu;

        public override void OnInitializeMelon()
        {
            // IL_0016: ext_0x06
            throw this;
            var local_0 = 0;
            var local_1 = 0;
            var local_2 = Assembly.GetTypes(Type.get_Assembly());
            var local_3 = 0;
            // goto IL_00BE
            var local_4 = local_3;
            if (!MemberInfo.GetCustomAttributes(0).Length) goto IL_00BA;
            PatchClassProcessor.Patch(Harmony.CreateClassProcessor(local_4));
            local_0 = (local_0 + 1);
            var local_5 = MelonBase.get_HarmonyInstance();
            local_1 = (local_1 + 1);
            if (Exception.get_InnerException()) goto IL_009E;
            Exception.get_InnerException();
            // goto IL_00A3
            if (Exception.get_Message()) goto IL_00AE;
            Exception.get_Message();
            local_3 = (local_3 + 1);
            if (local_3 < local_2.Length) goto IL_0045;
            if (local_1 > 0) goto IL_00F4;
            // goto IL_0125
            if (this._testKey) goto IL_0143;
            // goto IL_0179
            Settings.Init();
            Core.ParseKey(this);
            new (local_0);
            Type.GetTypeFromHandle(local_4);
            MemberInfo.get_Name();
            MelonLogger.Warning(String.Concat(Exception.get_Message()));
            DefaultInterpolatedStringHandler(1);
            DefaultInterpolatedStringHandler.AppendLiteral("Hooks installed: ");
            tok_0x2b00000b(local_0);
            DefaultInterpolatedStringHandler.ToStringAndClear(ref local_6);
            DefaultInterpolatedStringHandler(1);
            DefaultInterpolatedStringHandler.AppendLiteral(", ");
            tok_0x2b00000b(local_1);
            DefaultInterpolatedStringHandler.AppendLiteral(" failed (see above).");
            MelonLogger.Msg(String.Concat(DefaultInterpolatedStringHandler.ToStringAndClear(ref local_7)));
            DefaultInterpolatedStringHandler(1);
            DefaultInterpolatedStringHandler.AppendLiteral(" Press ");
            tok_0x2b000011(this._testKey);
            DefaultInterpolatedStringHandler.AppendLiteral(" on the desktop keyboard for a test spray.");
            MelonLogger.Msg(String.Concat(DefaultInterpolatedStringHandler.ToStringAndClear(ref local_8)));
            return;
        }

        public override void OnLateInitializeMelon()
        {
            var local_0 = 0;
            var local_1 = AppDomain.GetAssemblies(AppDomain.get_CurrentDomain());
            var local_2 = 0;
            // goto IL_0032
            if (!String.op_Equality("BoneLib")) goto IL_002E;
            local_0 = 1;
            // goto IL_0038
            local_2 = (local_2 + 1);
            if (local_2 < local_1.Length) goto IL_0011;
            if (local_0) goto IL_0046;
            AssemblyName.get_Name();
            MelonLogger.Msg("BoneLib not found - no in-game menu; edit UserData/MelonPreferences.cfg instead.");
            return;
            this._menu = 1;
            var local_3 = 2;
            Core.CreateMenu();
            MelonLogger.Warning(String.Concat(Exception.get_Message()));
            return;
        }

        private static void CreateMenu()
        {
            BloodMenu.Create();
            return;
        }

        private static void FlushMenuSave()
        {
            BloodMenu.FlushSave();
            return;
        }

        public override void OnSceneWasInitialized(int buildIndex, string sceneName)
        {
            var local_0 = 2;
            BloodTextures.Build(BloodMaterials.OnSceneChanged(BloodSystem.Clear()));
            VanillaBlood.OnSceneChanged(MelonLogger.Warning(String.Concat(Exception.get_Message())));
            return;
        }

        public override void OnUpdate()
        {
            if (!this._menu) goto IL_000D;
            if (get_Value()) goto IL_001A;
            Core.FlushMenuSave();
            return;
            if (!this._testKey) goto IL_0048;
            if (this._inputBroken) goto IL_0048;
            if (!Input.GetKeyDown(this._testKey)) goto IL_003C;
            var local_0 = BloodSystem.TestSpray();
            this._inputBroken = 1;
            BloodSystem.Tick(Time.get_deltaTime());
            return;
        }

        public override void OnDeinitializeMelon()
        {
            Harmony.UnpatchSelf(MelonBase.get_HarmonyInstance());
            return;
        }

        private void ParseKey()
        {
            if (get_Value()) goto IL_0011;
            get_Value();
            // goto IL_0016
            var local_0 = String.Trim(null);
            if (String.IsNullOrEmpty(local_0)) goto IL_002B;
            if (tok_0x2b000012(ref local_1)) goto IL_002E;
            // goto IL_002F
            0._testKey = local_1;
            return;
        }

        public Core()
        {
            MelonMod(this);
            return;
        }

        private void <OnInitializeMelon>b__2_0(string _, string __)
        {
            Core.ParseKey(this);
            return;
        }

    }
}
