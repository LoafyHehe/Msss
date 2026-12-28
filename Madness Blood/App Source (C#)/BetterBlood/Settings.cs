// ByteLab .NET CIL -> C# Decompiler
// Assembly   : MadnessBlood (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BetterBlood
{
    internal static class Settings
    {
        public static MelonPreferences_Entry`1<bool> Enabled;
        public static MelonPreferences_Entry`1<float> BloodAmount;
        public static MelonPreferences_Entry`1<float> GushStrength;
        public static MelonPreferences_Entry`1<float> ReferenceDamage;
        public static MelonPreferences_Entry`1<float> BleedDuration;
        public static MelonPreferences_Entry`1<float> DeadBleedMultiplier;
        public static MelonPreferences_Entry`1<bool> ArterialPulses;
        public static MelonPreferences_Entry`1<bool> ExitWounds;
        public static MelonPreferences_Entry`1<bool> PlayerBleeds;
        public static MelonPreferences_Entry`1<float> PlayerBloodScale;
        public static MelonPreferences_Entry`1<bool> ImpactBlood;
        public static MelonPreferences_Entry`1<float> ImpactSpeed;
        public static MelonPreferences_Entry`1<float> ImpactBloodScale;
        public static MelonPreferences_Entry`1<float> SplatSize;
        public static MelonPreferences_Entry`1<float> PoolMaxRadius;
        public static MelonPreferences_Entry`1<float> PoolGrowth;
        public static MelonPreferences_Entry`1<float> DripChance;
        public static MelonPreferences_Entry`1<float> DripMaxLength;
        public static MelonPreferences_Entry`1<bool> StainProps;
        public static MelonPreferences_Entry`1<bool> StainRopes;
        public static MelonPreferences_Entry`1<bool> ImageSplats;
        public static MelonPreferences_Entry`1<string> BloodColor;
        public static MelonPreferences_Entry`1<bool> UseBodyBloodColor;
        public static MelonPreferences_Entry`1<bool> FlatBlood;
        public static MelonPreferences_Entry`1<bool> HideVanillaBlood;
        public static MelonPreferences_Entry`1<bool> ApproximateLighting;
        public static MelonPreferences_Entry`1<float> MinBrightness;
        public static MelonPreferences_Entry`1<int> MaxDroplets;
        public static MelonPreferences_Entry`1<int> MaxStains;
        public static MelonPreferences_Entry`1<bool> DetailedSplats;
        public static MelonPreferences_Entry`1<int> MaxWounds;
        public static MelonPreferences_Entry`1<float> StainLifetime;
        public static MelonPreferences_Entry`1<bool> DoubleSidedStains;
        public static MelonPreferences_Entry`1<string> DropletMaterial;
        public static MelonPreferences_Entry`1<string> StainMaterial;
        public static MelonPreferences_Entry`1<string> ShaderOverride;
        public static MelonPreferences_Entry`1<bool> DumpMaterials;
        public static MelonPreferences_Entry`1<bool> DebugLogging;
        public static MelonPreferences_Entry`1<string> TestKey;

        public static void Init()
        {
            Settings.Enabled = tok_0x2b000015(null);
            Settings.BloodAmount = tok_0x2b000016(null);
            Settings.GushStrength = tok_0x2b000016(null);
            Settings.ReferenceDamage = tok_0x2b000016(null);
            Settings.BleedDuration = tok_0x2b000016(null);
            Settings.DeadBleedMultiplier = tok_0x2b000016(null);
            Settings.ArterialPulses = tok_0x2b000015(null);
            Settings.ExitWounds = tok_0x2b000015(null);
            Settings.PlayerBleeds = tok_0x2b000015(null);
            Settings.PlayerBloodScale = tok_0x2b000016(null);
            Settings.ImpactBlood = tok_0x2b000015(null);
            Settings.ImpactSpeed = tok_0x2b000016(null);
            Settings.ImpactBloodScale = tok_0x2b000016(null);
            Settings.SplatSize = tok_0x2b000016(null);
            Settings.PoolMaxRadius = tok_0x2b000016(null);
            Settings.PoolGrowth = tok_0x2b000016(null);
            Settings.DripChance = tok_0x2b000016(null);
            Settings.DripMaxLength = tok_0x2b000016(null);
            Settings.StainProps = tok_0x2b000015(null);
            Settings.ImageSplats = tok_0x2b000015(null);
            Settings.StainRopes = tok_0x2b000015(null);
            Settings.BloodColor = tok_0x2b000017(null);
            Settings.HideVanillaBlood = tok_0x2b000015(null);
            Settings.FlatBlood = tok_0x2b000015(null);
            Settings.UseBodyBloodColor = tok_0x2b000015(null);
            Settings.ApproximateLighting = tok_0x2b000015(null);
            Settings.MinBrightness = tok_0x2b000016(null);
            Settings.MaxDroplets = tok_0x2b000018(null);
            Settings.MaxStains = tok_0x2b000018(null);
            Settings.DetailedSplats = tok_0x2b000015(null);
            Settings.MaxWounds = tok_0x2b000018(null);
            Settings.DoubleSidedStains = tok_0x2b000015(null);
            Settings.StainLifetime = tok_0x2b000016(null);
            Settings.DropletMaterial = tok_0x2b000017(null);
            Settings.StainMaterial = tok_0x2b000017(null);
            Settings.ShaderOverride = tok_0x2b000017(null);
        }

        public static Color ParsedBloodColor()
        {
            var local_0 = Single.Parse(CultureInfo.get_InvariantCulture());
            var local_1 = Single.Parse(CultureInfo.get_InvariantCulture());
            var local_2 = Single.Parse(CultureInfo.get_InvariantCulture());
            var local_3 = new Color(1.0f);
            local_3 = new Color(1.0f);
            return local_3;
        }

    }
}
