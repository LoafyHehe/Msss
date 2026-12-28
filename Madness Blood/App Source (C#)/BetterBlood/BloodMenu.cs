// ByteLab .NET CIL -> C# Decompiler
// Assembly   : MadnessBlood (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BetterBlood
{
    internal static class BloodMenu
    {
        private static readonly Color Red;
        private static readonly Color Pale;
        private static float _saveAt;

        public static void Create()
        {
            if (<>c.<>9__2_0) goto IL_004A;
            // IL_0039: ext_0x06
            tok_0x73060001 = <>c.<>9;
            var local_0 = get_Value();
            <>c.<>9__2_0 = BloodMenu.Red;
            Page.CreateBool(BloodMenu.Red);
            if (<>c.<>9__2_1) goto IL_0093;
            // IL_0082: ext_0x06
            local_0 = <>c.<>9;
            <>c.<>9__2_1 = 5.0f;
            Page.CreateFloat(5.0f);
            if (<>c.<>9__2_2) goto IL_00DC;
            // IL_00CB: ext_0x06
            <>c.<>9__2_2 = new (local_0);
            Page.CreateFloat(new (local_0));
            if (<>c.<>9__2_3) goto IL_0125;
            // IL_0114: ext_0x06
            <>c.<>9__2_3 = new (local_0);
            Page.CreateFloat(new (local_0));
            if (<>c.<>9__2_4) goto IL_015F;
            // IL_014E: ext_0x06
            <>c.<>9__2_4 = new (local_0);
            Page.CreateBool(new (local_0));
            if (<>c.<>9__2_5) goto IL_01A8;
            // IL_0197: ext_0x06
            <>c.<>9__2_5 = new (local_0);
            Page.CreateBool(new (local_0));
            if (<>c.<>9__2_6) goto IL_01F1;
            // IL_01E0: ext_0x06
            <>c.<>9__2_6 = new (local_0);
            Page.CreateFloat(new (local_0));
            if (<>c.<>9__2_7) goto IL_023D;
            // IL_022C: ext_0x06
            <>c.<>9__2_7 = new (local_0);
            Page.CreateBool(new (local_0));
            if (<>c.<>9__2_8) goto IL_0285;
            // IL_0274: ext_0x06
            <>c.<>9__2_8 = new (local_0);
            Page.CreateFloat(new (local_0));
            if (<>c.<>9__2_9) goto IL_02E0;
            // IL_02CF: ext_0x06
            <>c.<>9__2_9 = new (local_0);
            Page.CreateFloat(new (local_0));
            if (<>c.<>9__2_10) goto IL_0329;
            // IL_0318: ext_0x06
            <>c.<>9__2_10 = new (local_0);
            Page.CreateFloat(new (local_0));
            if (<>c.<>9__2_11) goto IL_0372;
            // IL_0361: ext_0x06
            <>c.<>9__2_11 = new (local_0);
            Page.CreateFloat(new (local_0));
            if (<>c.<>9__2_12) goto IL_03BB;
            // IL_03AA: ext_0x06
            local_0 = <>c.<>9;
            <>c.<>9__2_12 = 1.0f;
            Page.CreateFloat(1.0f);
            if (<>c.<>9__2_13) goto IL_0404;
            // IL_03F3: ext_0x06
            local_0 = new tok_0x73060001[<>c.<>9];
            <>c.<>9__2_13 = 2.0f;
            Page.CreateFloat(2.0f);
            if (<>c.<>9__2_14) goto IL_043E;
            // IL_042D: ext_0x06
            <>c.<>9__2_14 = new (local_0);
            Page.CreateBool(new (local_0));
            if (<>c.<>9__2_15) goto IL_0478;
            // IL_0467: ext_0x06
            <>c.<>9__2_15 = new (local_0);
            Page.CreateBool(new (local_0));
            if (<>c.<>9__2_16) goto IL_04B1;
            // IL_04A0: ext_0x06
            <>c.<>9__2_16 = new (local_0);
            Page.CreateBool(new (local_0));
        }

        private static void Set(MelonPreferences_Entry`1<TM0> entry, TM0 value)
        {
            BloodMenu.Save(set_Value());
            return;
        }

        private static void SetChannel(int ch, float v)
        {
            var local_0 = Settings.ParsedBloodColor();
            Color.set_Item();
            CultureInfo.get_InvariantCulture();
            BloodColors.ClearCache(BloodMenu.Save(set_Value()));
            return;
        }

        private static float Round(float v)
        {
            return (Mathf.Round((v * 50.0f)) / 50.0f);
        }

        private static void Save()
        {
            BloodMenu._saveAt = (Time.get_realtimeSinceStartup() + 1.0f);
            return;
        }

        public static void FlushSave()
        {
            if (BloodMenu._saveAt < 0.0f) goto IL_0018;
            Time.get_realtimeSinceStartup();
            return;
            BloodMenu._saveAt = -1.0f;
            MelonPreferences.Save();
            return;
        }

        private static BloodMenu()
        {
            BloodMenu.Red = new Color(0.12f);
            BloodMenu.Pale = new Color(0.75f);
            BloodMenu._saveAt = -1.0f;
            return;
        }

    }
}
