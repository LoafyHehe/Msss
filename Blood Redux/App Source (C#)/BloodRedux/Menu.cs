// ByteLab .NET CIL -> C# Decompiler
// Assembly   : BloodRedux (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BloodRedux
{
    internal static class Menu
    {
        private static readonly Action[] _sync;
        private static bool _suppress;
        private static FunctionElement _presetInfo;
        private static FunctionElement _fusionInfo;
        private static FunctionElement _resetSettings;
        private static FunctionElement _resetAll;
        private static int _lastVer;
        private static string _lastFusion;
        private static float _confirmSettings;
        private static float _confirmAll;

        private static void AddParam(Page page, P id)
        {
            var local_0 = new <>c__DisplayClass10_0();
            local_0.id = id;
            var local_1 = Cfg.Of(local_0.id);
            var local_2 = local_0.id;
            var local_3 = local_1.Kind;
            if (!local_3) goto IL_0033;
            if (local_3 == 1) goto IL_0092;
            // goto IL_0103
            var local_4 = new <>c__DisplayClass10_1();
            local_4.CS$<>8__locals1 = local_0;
            // IL_0068: ext_0x06
            local_4.CS$<>8__locals1.e = Page.CreateBool(new (local_0));
            // IL_0085: ext_0x06
            Color.get_white();
            Cfg.B(local_4.CS$<>8__locals1.id);
            new Action(local_0);
            return;
            var local_5 = new <>c__DisplayClass10_2();
            local_5.CS$<>8__locals2 = local_0;
            // IL_00D9: ext_0x06
            local_5.CS$<>8__locals2.e = Page.CreateFloat(new (local_0));
            // IL_00F6: ext_0x06
            Color.get_white();
            Cfg.F(local_5.CS$<>8__locals2.id);
            new Action(local_0);
            return;
            var local_6 = new <>c__DisplayClass10_3();
            local_6.CS$<>8__locals3 = local_0;
            local_6.et = local_1.EnumType;
            var local_7 = (Enum)Enum.ToObject(Cfg.I(local_6.CS$<>8__locals3.id));
            // IL_015A: ext_0x06
            local_6.CS$<>8__locals3.e = Page.CreateEnum(new (local_0));
            // IL_0177: ext_0x06
            Color.get_white();
            new Action(local_0);
            return;
        }

        private static void Info(Page page, string text)
        {
            if (<>c.<>9__11_0) goto IL_0026;
            // IL_0015: ext_0x06
            <>c.<>9__11_0 = new Action(local_0);
            Page.CreateFunction(new Action(local_0));
            Color.get_gray();
            return;
        }

        public static void Build()
        {
            var local_0 = new <>c__DisplayClass12_0();
            var local_1 = Page.CreatePage(1);
            if (Cfg.B(0)) goto IL_0034;
            // goto IL_0035
            if (<>c.<>9__12_0) goto IL_0059;
            // IL_0048: ext_0x06
            <>c.<>9__12_0 = new (local_0);
            <>c.<>9.master = Page.CreateEnum(new (local_0));
            // IL_006A: ext_0x06
            if (<>c.<>9__12_2) goto IL_020A;
            // IL_01F9: ext_0x06
            <>c.<>9__12_2 = new Action(local_0);
            Menu._fusionInfo = Page.CreateFunction(new Action(local_0));
            if (<>O.<0>__OnResetSettings) goto IL_027A;
            // IL_0269: ext_0x06
            <>O.<0>__OnResetSettings = new Action(local_0);
            Menu._resetSettings = Page.CreateFunction(new Action(local_0));
            if (<>O.<1>__OnResetAll) goto IL_02AA;
            // IL_0299: ext_0x06
            <>O.<1>__OnResetAll = new Action(local_0);
            Menu._resetAll = Page.CreateFunction(new Action(local_0));
            if (<>c.<>9__12_3) goto IL_0304;
            // IL_02F3: ext_0x06
            <>c.<>9__12_3 = new Action(local_0);
            Menu._presetInfo = Page.CreateFunction(new Action(local_0));
            if (<>c.<>9__12_4) goto IL_0338;
            // IL_0327: ext_0x06
            <>c.<>9__12_4 = new Action(local_0);
            Page.CreateFunction(new Action(local_0));
            if (<>c.<>9__12_5) goto IL_0368;
            // IL_0357: ext_0x06
            <>c.<>9__12_5 = new Action(local_0);
            Page.CreateFunction(new Action(local_0));
            if (<>c.<>9__12_6) goto IL_0397;
            // IL_0386: ext_0x06
            <>c.<>9__12_6 = new Action(local_0);
            Page.CreateFunction(new Action(local_0));
            if (<>c.<>9__12_7) goto IL_03C7;
            // IL_03B6: ext_0x06
            <>c.<>9__12_7 = new Action(local_0);
            Page.CreateFunction(new Action(local_0));
            if (<>O.<2>__SyncAll) goto IL_03E8;
            // IL_03D7: ext_0x06
            local_0 = null;
            <>O.<2>__SyncAll = <>c.<>9;
            Page.get_Root();
            Color.get_red();
            Color.get_white();
            new Action(local_0);
            Color.get_yellow();
            Page.CreatePage(1);
            Page.CreatePage(1);
            Color.get_red();
            Page.CreatePage(1);
            Page.CreatePage(1);
            Menu.AddParam(1);
            Menu.AddParam(1);
            Menu.AddParam(2);
            Menu.AddParam(2);
            Menu.AddParam(3);
            Menu.AddParam(3);
            Menu.AddParam(4);
            Menu.AddParam(4);
            Menu.AddParam(5);
            Menu.AddParam(5);
            Menu.AddParam(6);
            Menu.AddParam(6);
            Menu.AddParam(7);
            Menu.AddParam(8);
            Menu.AddParam(8);
            Color.get_cyan();
            Page.CreatePage(1);
            Page.CreatePage(1);
            Menu.AddParam(9);
            Menu.AddParam(9);
            Menu.AddParam(10);
            Menu.AddParam(10);
            Menu.AddParam(11);
            Menu.AddParam(11);
            Menu.AddParam(12);
            Menu.AddParam(12);
            Menu.AddParam(13);
            Menu.AddParam(14);
            Menu.AddParam(14);
            Color.get_magenta();
            Page.CreatePage(1);
            Page.CreatePage(1);
            Menu.AddParam(15);
            Menu.AddParam(15);
            Menu.AddParam(16);
            Menu.AddParam(16);
            Menu.AddParam(17);
            Menu.AddParam(17);
            Menu.AddParam(18);
            Menu.AddParam(18);
            Menu.AddParam(20);
            Menu.AddParam(19);
            Menu.AddParam(19);
            Color.get_green();
            Page.CreatePage(1);
            Page.CreatePage(1);
            Menu.AddParam(21);
            Menu.AddParam(21);
            Menu.AddParam(22);
            Menu.AddParam(22);
            Menu.AddParam(23);
            Menu.AddParam(24);
            Menu.AddParam(24);
            Color.get_white();
            Page.CreatePage(1);
            Page.CreatePage(1);
            Menu.AddParam(25);
            Menu.AddParam(25);
            Menu.AddParam(26);
            Menu.AddParam(26);
            Menu.AddParam(27);
            Menu.AddParam(28);
            Menu.AddParam(28);
            new Color(1.0f);
            Page.CreatePage(1);
            Page.CreatePage(1);
            Color.get_gray();
            Menu.AddParam(29);
            Menu.AddParam(29);
            Menu.AddParam(30);
            Menu.AddParam(30);
            Menu.AddParam(31);
            Menu.AddParam(31);
            Menu.AddParam(32);
            Menu.AddParam(32);
            Menu.AddParam(33);
            Menu.AddParam(34);
            Color.get_red();
            Page.CreatePage(1);
            Page.CreatePage(1);
            Color.get_yellow();
            Color.get_red();
            Menu.Info("Press twice to confirm.");
            Color.get_green();
            Page.CreatePage(1);
            Page.CreatePage(1);
            Color.get_white();
            Color.get_yellow();
            Color.get_red();
            Color.get_magenta();
            Color.get_cyan();
            Cfg.add_Changed(<>c.<>9);
            return;
        }

        private static void SyncAll()
        {
            Menu._suppress = 1;
            var local_0 = 0;
            // goto IL_004E
            var local_1 = local_0;
            if (!local_1) goto IL_004A;
            if (!Action.Invoke(local_1)) goto IL_002B;
            var local_3 = local_0;
            // IL_0028: ext_0x16
            local_3 = ref local_3;
            local_0 = (local_0 + 1);
            if (local_0 < Menu._sync.Length) goto IL_000A;
            Menu._suppress = 0;
            Object.ToString(arg0);
            MelonLogger.Warning(String.Concat(Exception.get_Message()));
            return;
        }

        private static void OnResetSettings()
        {
            var local_0 = Time.get_realtimeSinceStartup();
            Menu._confirmSettings = (local_0 + 4.0f);
            Element.set_ElementName();
            return;
            Menu._confirmSettings = 0.0f;
            Cfg.ResetAll(Element.set_ElementName());
            MelonLogger.Msg("All settings reset to defaults.");
            return;
        }

        private static void OnResetAll()
        {
            var local_0 = Time.get_realtimeSinceStartup();
            Menu._confirmAll = (local_0 + 4.0f);
            Element.set_ElementName();
            return;
            Menu._confirmAll = 0.0f;
            BloodManager.ClearAll(Cfg.ResetAll(Element.set_ElementName()));
            MelonLogger.Msg("Whole mod reset: settings restored, all blood cleared.");
            return;
        }

        public static void Tick(float now)
        {
            if (Menu._presetInfo) goto IL_0008;
            return;
            if (Menu._lastVer == Cfg.Ver) goto IL_0037;
            Menu._lastVer = Cfg.Ver;
            if (!String.op_Inequality(Settings.FusionStatus)) goto IL_006B;
            Menu._lastFusion = Settings.FusionStatus;
            Menu._confirmSettings = 0.0f;
            Menu._confirmAll = 0.0f;
            Element.set_ElementName();
            Element.set_ElementName();
            Element.set_ElementName();
            Element.set_ElementName();
            return;
        }

        private static Menu()
        {
            Menu._sync = new Action[35];
            Menu._lastVer = -1;
            Menu._lastFusion = "";
            return;
        }

    }
}
