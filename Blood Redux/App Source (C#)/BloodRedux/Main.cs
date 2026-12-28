// ByteLab .NET CIL -> C# Decompiler
// Assembly   : BloodRedux (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BloodRedux
{
    public class Main : MelonMod
    {
        private float _nextErrorLog;

        public override void OnInitializeMelon()
        {
            if (<>c.<>9__1_0) goto IL_002F;
            // IL_001E: ext_0x06
            <>c.<>9__1_0 = new (local_0);
            if (<>O.<0>__OnLevelUnloaded) goto IL_004F;
            // IL_003E: ext_0x06
            <>O.<0>__OnLevelUnloaded = new Action(local_0);
            Settings.Init();
            Patches.Apply(MelonBase.get_HarmonyInstance());
            Hooking.add_OnLevelLoaded(new (local_0));
            Settings.BuildMenu(Hooking.add_OnLevelUnloaded(new Action(local_0)));
            MelonLogger.Msg("BloodRedux 1.0.0 loaded.");
            return;
        }

        public override void OnLateInitializeMelon()
        {
            if (!MelonBase.FindMelon("Lakatrazz")) goto IL_0018;
            // goto IL_002C
            Settings.FusionStatus = "Fusion not installed";
            Main.LoadFusion("LabFusion");
            MelonLogger.Msg("Fusion not found - multiplayer sync is off.");
            MelonLogger.Warning(String.Concat(Exception.get_Message()));
            return;
        }

        private static void LoadFusion()
        {
            var local_0 = (/*stack*/ + Net.Load());
            if (Exception.get_InnerException()) goto IL_0013;
            Exception.get_InnerException();
            var local_1 = local_0;
            Settings.FusionStatus = "failed to load (see log)";
            "Fusion support could not be loaded (";
            "Fusion support could not be loaded (";
            MemberInfo.get_Name();
            MemberInfo.get_Name();
            Exception.get_Message();
            Exception.get_Message();
            MelonLogger.Warning(String.Concat("). Continuing without multiplayer sync."));
            return;
        }

        public override void OnLateUpdate()
        {
            var local_0 = Settings.Tick(BloodManager.Tick());
            if (this._nextErrorLog) goto IL_001D;
            /*stack*/._nextErrorLog = (Time.get_realtimeSinceStartup() + 5.0f);
            if (local_0) goto IL_0038;
            // goto IL_003D
            MelonLogger.Error(String.Concat(Object.ToString(null)));
            return;
        }

        public Main()
        {
            MelonMod(this);
            return;
        }

    }
}
