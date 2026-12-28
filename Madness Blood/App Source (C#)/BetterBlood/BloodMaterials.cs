// ByteLab .NET CIL -> C# Decompiler
// Assembly   : MadnessBlood (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BetterBlood
{
    internal static class BloodMaterials
    {
        public static Material DropletMat;
        public static Material StainMat;
        public static bool DropletIsLit;
        public static bool StainIsLit;
        public static bool Ready;
        public static bool Failed;
        private static readonly string[] StainShaders;
        private static readonly string[] DropletShaders;
        private static readonly string[] BannedShaderWords;
        private static readonly string[] BadKeywords;
        private static readonly string[] FlatShaders;
        private static bool <IsFlat>k__BackingField;
        private static int _stainRank;
        private static int _dropletRank;
        private static bool _dumpedThisScene;
        private static readonly Material> _stainByColor;
        private static Texture2D _wetMas;

        public static bool get_IsFlat()
        {
            return BloodMaterials.<IsFlat>k__BackingField;
        }

        private static void set_IsFlat(bool value)
        {
            BloodMaterials.<IsFlat>k__BackingField = value;
            return;
        }

        public static bool EnsureReady()
        {
            if (!BloodMaterials.Ready) goto IL_0009;
            return 1;
            if (!BloodMaterials.Failed) goto IL_0012;
            return 0;
            var local_0 = BloodMaterials.Init();
            if (local_0) goto IL_0028;
            // goto IL_002D
            BloodMaterials.Failed = 1;
            return BloodMaterials.Ready;
        }

        public static void OnSceneChanged()
        {
            BloodMaterials._dumpedThisScene = 0;
            BloodMaterials.Invalidate();
            return;
        }

        public static void Invalidate()
        {
            BloodMaterials.Ready = 0;
            BloodMaterials.Failed = 0;
            Clear(BloodMaterials._stainByColor);
            return;
        }

        public static bool Healthy()
        {
            if (!BloodMaterials.Ok(BloodMaterials.DropletMat)) goto IL_0017;
            return BloodMaterials.Ok(BloodMaterials.StainMat);
            return 0;
        }

        private static bool Ok(Material m)
        {
            if (!Object.op_Equality(null)) goto IL_000D;
            var local_2 = 0;
            var local_0 = Material.get_shader();
            if (Object.op_Equality(null)) goto IL_0025;
            if (Shader.get_isSupported()) goto IL_0029;
            local_2 = 0;
            local_0 = tok_0x256f06(local_0);
            var local_1 = m;
            if (String.IsNullOrEmpty(local_1)) goto IL_0048;
            // goto IL_0049
            local_2 = 0;
            local_2 = 0;
            return local_2;
        }

        public static void DumpIfNeeded()
        {
            if (BloodMaterials._dumpedThisScene) goto IL_0013;
            if (get_Value()) goto IL_0014;
            return;
            BloodMaterials.Dump();
            return;
        }

        private static void Init()
        {
            var local_0 = BloodMaterials.IndexMaterialsByShader(Clear(BloodMaterials._stainByColor));
            var local_1 = get_Value();
            if (local_1) goto IL_003A;
            // goto IL_003F
            if (local_1) goto IL_0049;
            // goto IL_004E
            if (local_1) goto IL_0059;
            // goto IL_005E
            var local_2 = BloodMaterials.Build(local_1);
            if (local_1) goto IL_0082;
            // goto IL_0087
            if (local_1) goto IL_0091;
            // goto IL_0096
            var local_5 = BloodMaterials.Build(local_1);
            if (Object.op_Equality(null)) goto IL_00CB;
            if (!Object.op_Equality(null)) goto IL_00DC;
            BloodMaterials.Failed = 1;
            BloodTextures.Build();
            BloodMaterials.set_IsFlat();
            get_Value();
            get_Value();
            Col.op_Implicit(Settings.ParsedBloodColor(local_0));
            BloodTextures.StainAtlas(local_1);
            MelonLogger.Error("MadnessBlood: no usable shader found - blood effects disabled. Check UserData/MadnessBlood/materials.txt and set ShaderOverride.");
            return;
            BloodMaterials.DropletMat = local_2;
            BloodMaterials.DropletIsLit = local_3;
            BloodMaterials._dropletRank = local_4;
            BloodMaterials.StainMat = local_5;
            BloodMaterials.StainIsLit = local_6;
            BloodMaterials._stainRank = local_7;
            if (local_1) goto IL_0191;
            // goto IL_0196
            BloodMaterials.Ready = 1;
            if (!get_Value()) goto IL_01BC;
            DefaultInterpolatedStringHandler(4);
            DefaultInterpolatedStringHandler.AppendLiteral("MadnessBlood: droplets -> '");
            DefaultInterpolatedStringHandler.AppendFormatted(Object.get_name());
            DefaultInterpolatedStringHandler.AppendLiteral("' (lit=");
            tok_0x2b000004(local_3);
            DefaultInterpolatedStringHandler.AppendLiteral("), stains -> '");
            DefaultInterpolatedStringHandler.AppendFormatted(Object.get_name());
            DefaultInterpolatedStringHandler.AppendLiteral("' (lit=");
            tok_0x2b000004(local_6);
            DefaultInterpolatedStringHandler.AppendLiteral(")");
            DefaultInterpolatedStringHandler.ToStringAndClear(ref local_8);
            BloodMaterials.Dump(MelonLogger.Msg(String.Concat(".")));
            return;
        }

        private static Material Build(string name, string forcedName, string[] ranked, Material> byShader, Texture2D tex, int queue, ref bool lit, ref int rank, bool flat)
        {
            if (flat) goto IL_005C;
            if (String.IsNullOrWhiteSpace(get_Value())) goto IL_005C;
            var local_0 = String.Trim(get_Value());
            var local_1 = BloodMaterials.FromShader(lit);
            if (!Object.op_Inequality(null)) goto IL_0047;
            return local_1;
            if (String.IsNullOrWhiteSpace(forcedName)) goto IL_00B6;
            var local_2 = BloodMaterials.FindByName(String.Trim(forcedName));
            if (!Object.op_Inequality(null)) goto IL_00A1;
            var local_3 = Object.set_name();
            return local_3;
            var local_4 = 0;
            // goto IL_00E6
            var local_5 = BloodMaterials.FromShader(lit);
            if (Object.op_Equality(null)) goto IL_00E0;
            return local_5;
            local_4 = (local_4 + 1);
            if (local_4 < ranked.Length) goto IL_00BB;
            var local_6 = GetEnumerator(byShader);
            // goto IL_01B4
            var local_7 = get_Current();
            if (BloodMaterials.Banned(get_Key())) goto IL_01B4;
            var local_9 = new DefaultInterpolatedStringHandler(2);
            var local_8 = Object.set_name();
            var local_10 = local_8;
            if (MoveNext(ref local_6)) goto IL_00FA;
            // IL_01C4: ext_0x16
            return null;
            return local_10;
        }

        private static Material FromShader(string name, string shaderName, Material> byShader, Texture2D tex, int queue, ref bool lit)
        {
            if (!TryGetValue(ref local_1)) goto IL_0027;
            if (!BloodMaterials.Ok(local_1)) goto IL_0027;
            var local_0 = Object.set_name();
            // goto IL_0047
            var local_2 = Shader.Find(shaderName);
            if (!Object.op_Equality(null)) goto IL_0039;
            return null;
            local_0 = Object.set_name();
            return local_0;
        }

        private static void Configure(Material mat, Texture2D tex, int queue)
        {
            var local_3 = BloodMaterials.BadKeywords;
            var local_4 = 0;
            // goto IL_0024
            var local_5 = local_4;
            local_4 = (local_4 + 1);
            if (local_4 < local_3.Length) goto IL_000B;
            var local_0 = Material.get_shader();
            var local_1 = 0;
            local_1 = Shader.GetPropertyCount(local_0);
            var local_2 = 0;
            var local_6 = 0;
            // goto IL_02CD
            var local_7 = Shader.GetPropertyName(local_6);
            var local_8 = Shader.GetPropertyType(local_6);
            var local_9 = String.ToLowerInvariant(local_7);
            if (!BloodMaterials.IsMainTex(local_9)) goto IL_0168;
            local_2 = 1;
            // goto IL_02C7
            // goto IL_02C7
            if (local_8) goto IL_01E7;
            if (!String.Contains("emiss")) goto IL_019A;
            // goto IL_02C7
            if (String.op_Equality("_basecolor")) goto IL_01D5;
            if (String.op_Equality("_color")) goto IL_01D5;
            if (String.op_Equality("_tintcolor")) goto IL_01D5;
            if (!(String.op_Equality("_maincolor"))) goto IL_02C7;
            // goto IL_02C7
            if (local_8 == 2) goto IL_01F4;
            if (String.Contains("parallax")) goto IL_0264;
            if (String.Contains("height")) goto IL_0264;
            if (String.Contains("distort")) goto IL_0264;
            if (String.Contains("soft")) goto IL_0264;
            if (String.Contains("fade")) goto IL_0264;
            if (String.Contains("emiss")) goto IL_0264;
            if (String.Contains("flipbook")) goto IL_0264;
            if (!String.Contains("metal")) goto IL_0273;
            // goto IL_02C7
            if (String.Contains("smooth")) goto IL_028F;
            if (!String.Contains("gloss")) goto IL_029E;
            // goto IL_02C7
            if (String.Contains("bumpscale")) goto IL_02BA;
            if (!String.Contains("normalstrength")) goto IL_02C7;
            local_6 = (local_6 + 1);
            // IL_02D2: ext_0xFF
            local_3 = "_MAS";
            local_4 = 0;
            // goto IL_0324
            var local_10 = local_4;
            if (!Material.HasProperty(local_10)) goto IL_031E;
            local_4 = (local_4 + 1);
            if (local_4 < local_3.Length) goto IL_0301;
            if (local_2) goto IL_038C;
            local_3 = "_MainTex";
            local_4 = 0;
            // goto IL_037B
            var local_11 = local_4;
            if (!Material.HasProperty(local_11)) goto IL_0375;
            local_2 = 1;
            local_4 = (local_4 + 1);
            if (local_4 < local_3.Length) goto IL_035A;
            if (local_2) goto IL_038C;
            Material.DisableKeyword(local_5);
            Material.EnableKeyword("_SURFACE_TYPE_TRANSPARENT");
            Material.SetOverrideTag("Transparent");
            BloodMaterials.SetF(1.0f);
            BloodMaterials.SetF(0.0f);
            BloodMaterials.SetF(0.0f);
            BloodMaterials.SetF(5.0f);
            BloodMaterials.SetF(10.0f);
            BloodMaterials.SetF(1.0f);
            BloodMaterials.SetF(10.0f);
            BloodMaterials.SetF(0.0f);
            BloodMaterials.SetF(0.0f);
            BloodMaterials.SetF(0.0f);
            Material.SetTexture(tex);
            Material.SetTextureScale(Vector2.get_one());
            Material.SetTextureOffset(Vector2.get_zero());
            Material.SetTexture(null);
            Material.SetColor(Color.get_black());
            Material.SetColor(Color.get_white());
            Material.SetFloat(0.0f);
            Material.SetFloat(0.82f);
            Material.SetFloat(0.0f);
            Material.SetTexture(BloodMaterials.WetMas(local_10));
            BloodMaterials.SetF(0.35f);
            Material.SetTexture(tex);
            Material.set_mainTexture();
            Material.set_renderQueue();
            Material.set_enableInstancing();
            Object.set_hideFlags();
            return;
        }

        public static Material StainFor(Color blood)
        {
            if (!Object.op_Equality(null)) goto IL_000F;
            return null;
            var local_0 = BloodTextures.Key(Col.op_Implicit(blood));
            if (!TryGetValue(ref local_1)) goto IL_0035;
            if (!Object.op_Inequality(null)) goto IL_0035;
            return local_1;
            if (get_Count() < 24) goto IL_0084;
            var local_2 = GetEnumerator(get_Values());
            // goto IL_006B
            var local_3 = get_Current();
            if (!Object.op_Inequality(null)) goto IL_006B;
            var local_4 = local_3;
            if (MoveNext(ref local_2)) goto IL_0055;
            // IL_0078: ext_0x16
            local_0 = blood;
            var local_1 = Object.set_name();
            return local_1;
            return local_4;
        }

        private static void SetMainTexture(Material mat, Texture2D tex)
        {
            var local_0 = 0;
            var local_1 = 0;
            local_1 = Shader.GetPropertyCount(Material.get_shader());
            var local_2 = 0;
            // goto IL_005A
            if (Shader.GetPropertyType(local_2) == 4) goto IL_002B;
            // goto IL_002E
            var local_3 = Shader.GetPropertyName(local_2);
            if (BloodMaterials.IsMainTex(String.ToLowerInvariant(local_3))) goto IL_0047;
            local_0 = 1;
            local_2 = (local_2 + 1);
            if (local_2 < local_1) goto IL_0019;
            if (local_0) goto IL_0068;
            Material.get_shader();
            Material.SetTexture(tex);
            Material.set_mainTexture();
            return;
        }

        private static Texture2D WetMas()
        {
            if (!Object.op_Inequality(null)) goto IL_0013;
            return BloodMaterials._wetMas;
            BloodMaterials._wetMas = Object.set_name();
            var local_0 = 16;
            local_0 = new Texture2D(1);
            var local_1 = 0;
            // goto IL_005A
            local_1 = (local_1 + 1);
            if (local_1 < 16) goto IL_003A;
            return BloodMaterials._wetMas;
        }

        private static bool IsMainTex(string l)
        {
            if (String.op_Equality("_basemap")) goto IL_0067;
            if (String.op_Equality("_maintex")) goto IL_0067;
            if (String.op_Equality("_albedo")) goto IL_0067;
            if (String.op_Equality("_albedomap")) goto IL_0067;
            if (String.op_Equality("_basecolormap")) goto IL_0067;
            if (String.op_Equality("_decaltex")) goto IL_0067;
            if (String.op_Equality("_decalmap")) goto IL_0067;
            return String.op_Equality("_basetex");
            return 1;
        }

        private static Material> IndexMaterialsByShader()
        {
            var local_0 = new ();
            var local_1 = GetEnumerator(tok_0x2b000005());
            // goto IL_0056
            var local_2 = get_Current();
            if (Object.op_Equality(null)) goto IL_0056;
            var local_3 = Material.get_shader();
            if (!Object.op_Equality(null)) goto IL_0036;
            local_0 = 628033798;
            if (ContainsKey(local_3)) goto IL_0051;
            if (IEnumerator.MoveNext(local_1)) goto IL_0013;
            local_0 = set_Item();
            if (!local_1) goto IL_0069;
            return local_0;
        }

        private static bool Banned(string shaderName)
        {
            var local_0 = String.ToLowerInvariant(shaderName);
            var local_1 = BloodMaterials.BannedShaderWords;
            var local_2 = 0;
            // goto IL_0024
            var local_3 = local_2;
            if (!String.Contains(local_3)) goto IL_0020;
            return 1;
            local_2 = (local_2 + 1);
            if (local_2 < local_1.Length) goto IL_0011;
            return 0;
        }

        private static Material FindByName(string name)
        {
            var local_0 = GetEnumerator(tok_0x2b000005());
            // goto IL_002F
            var local_1 = get_Current();
            if (!Object.op_Inequality(null)) goto IL_002F;
            if (!String.op_Equality(name)) goto IL_002F;
            var local_2 = local_1;
            if (IEnumerator.MoveNext(local_0)) goto IL_000D;
            local_0 = 0;
            if (!local_0) goto IL_0042;
            return null;
            return local_2;
        }

        private static bool IsLit(Shader s)
        {
            var local_0 = String.ToLowerInvariant(Object.get_name());
            if (!String.Contains("lit")) goto IL_0028;
            return (String.Contains("unlit") == 0);
            return 0;
        }

        private static void SetF(Material m, string p, float v)
        {
            if (!Material.HasProperty(p)) goto IL_0011;
            Material.SetFloat(v);
            return;
        }

        private static void Dump()
        {
            BloodMaterials._dumpedThisScene = 1;
            var local_0 = Path.Combine("MadnessBlood");
            Directory.CreateDirectory(local_0);
            var local_1 = new StringBuilder(MelonEnvironment.get_UserDataDirectory());
            var local_2 = SceneManager.GetActiveScene("MadnessBlood material dump - scene: ");
            StringBuilder.AppendLine(String.Concat(Scene.get_name()));
            StringBuilder.AppendLine("Put a shader name below into ShaderOverride, or a material name into DropletMaterialName / StainMaterialName.");
            StringBuilder.AppendLine(local_1);
            if (!BloodMaterials.Ready) goto IL_008E;
            StringBuilder.AppendLine("[chosen]");
            StringBuilder.AppendLine(local_1);
            StringBuilder.AppendLine("[one material per shader]  shader | example material | queue | banned");
            var local_3 = GetEnumerator(BloodMaterials.IndexMaterialsByShader(local_1));
            // goto IL_015B
            var local_4 = get_Current();
            if (String.StartsWith("Hidden/")) goto IL_015B;
            var local_5 = local_1;
            var local_6 = new AppendInterpolatedStringHandler(local_5);
            if (BloodMaterials.Banned(get_Key())) goto IL_0149;
            // goto IL_014E
            StringBuilder.AppendLine(ref local_6);
            if (MoveNext(ref local_3)) goto IL_00AA;
            // IL_016B: ext_0x16
            StringBuilder.AppendLine(local_1);
            StringBuilder.AppendLine("[materials with blood/gore/decal/splat in the name]");
            var local_7 = GetEnumerator(tok_0x2b000005(local_1));
            // goto IL_0272
            var local_8 = get_Current();
            if (Object.op_Equality(null)) goto IL_0272;
            var local_9 = String.ToLowerInvariant(Object.get_name());
            if (String.Contains("blood")) goto IL_01F8;
            if (String.Contains("gore")) goto IL_01F8;
            if (String.Contains("decal")) goto IL_01F8;
            if (!String.Contains("splat")) goto IL_026D;
            local_5 = local_1;
            local_6 = new AppendInterpolatedStringHandler(local_5);
            if (Object.op_Inequality(null)) goto IL_023A;
            // goto IL_0246
            StringBuilder.AppendLine(ref local_6);
            if (IEnumerator.MoveNext(local_7)) goto IL_019B;
            local_2 = tok_0x2b000006(Material.get_renderQueue());
            if (!local_7) goto IL_028B;
            var local_10 = 4;
            BloodMaterials.Describe(BloodMaterials.DropletMat);
            BloodMaterials.Describe(BloodMaterials.StainMat);
            get_Key();
            AppendInterpolatedStringHandler.AppendFormatted(get_Key());
            AppendInterpolatedStringHandler.AppendLiteral(" | ");
            AppendInterpolatedStringHandler.AppendFormatted(Object.get_name());
            AppendInterpolatedStringHandler.AppendLiteral(" | ");
            tok_0x2b000006(Material.get_renderQueue());
            AppendInterpolatedStringHandler.AppendLiteral(" | ");
            AppendInterpolatedStringHandler.AppendFormatted("banned");
            IDisposable.Dispose(5);
            AppendInterpolatedStringHandler.AppendFormatted(Object.get_name());
            AppendInterpolatedStringHandler.AppendLiteral(" | ");
            Material.get_shader();
            AppendInterpolatedStringHandler.AppendFormatted(Object.get_name());
            AppendInterpolatedStringHandler.AppendLiteral(" | ");
            IDisposable.Dispose(local_7);
            Path.Combine("materials.txt");
            File.WriteAllText(Object.ToString(local_1));
            MelonLogger.Warning(String.Concat(Exception.get_Message()));
            return;
        }

        private static void Describe(StringBuilder sb, string label, Material m)
        {
            var local_1 = sb;
            StringBuilder.AppendLine(ref local_2);
            var local_0 = 0;
            local_0 = Shader.GetPropertyCount(Material.get_shader());
            var local_3 = 0;
            // goto IL_01B4
            var local_4 = Shader.GetPropertyName(local_3);
            var local_5 = Shader.GetPropertyType(local_3);
            AppendInterpolatedStringHandler(local_1);
            AppendInterpolatedStringHandler.AppendFormatted(label);
            AppendInterpolatedStringHandler.AppendLiteral(": shader '");
            AppendInterpolatedStringHandler.AppendFormatted(Object.get_name());
            AppendInterpolatedStringHandler.AppendLiteral("', queue ");
            tok_0x2b000006(Material.get_renderQueue());
            AppendInterpolatedStringHandler.AppendLiteral(", keywords [");
            AppendInterpolatedStringHandler.AppendFormatted(String.Join(op_Implicit(Material.get_shaderKeywords())));
            AppendInterpolatedStringHandler.AppendLiteral("]");
            Material.get_shader();
            Material.get_shader();
            return;
            // goto IL_013B
            if (Object.op_Inequality(null)) goto IL_00F4;
            // goto IL_0101
            var local_7 = Object.get_name();
            // goto IL_0153
            var local_8 = Material.GetColor(local_4);
            // IL_0111: ext_0x16
            local_0 = ref local_8;
            local_7 = Object.ToString(m);
            // goto IL_0153
            var local_9 = Material.GetVector(local_4);
            // IL_012C: ext_0x16
            // goto IL_0130
            local_7 = Object.ToString(ref local_9);
            // goto IL_0153
            var local_10 = Material.GetFloat(local_4);
            local_7 = Single.ToString("0.###");
            var local_6 = local_7;
            local_1 = sb;
            var local_2 = new AppendInterpolatedStringHandler(local_1);
            StringBuilder.AppendLine(ref local_2);
            local_3 = (local_3 + 1);
            // IL_01B8: ext_0xFF
            (/*stack*/ | (/*stack*/ | /*stack*/));
            Material.GetTexture(local_4);
            AppendInterpolatedStringHandler.AppendLiteral("    ");
            AppendInterpolatedStringHandler.AppendFormatted(local_4);
            AppendInterpolatedStringHandler.AppendLiteral(" (");
            tok_0x2b000007(local_5);
            AppendInterpolatedStringHandler.AppendLiteral(") = ");
            AppendInterpolatedStringHandler.AppendFormatted(local_6);
            return;
        }

        private static BloodMaterials()
        {
            BloodMaterials.StainShaders = "Sprites/Default";
            BloodMaterials.DropletShaders = "SLZ/Lit MAS Transparent";
            BloodMaterials.BannedShaderWords = "hidden/";
            BloodMaterials.BadKeywords = "_ALPHATEST_ON";
            BloodMaterials.FlatShaders = "Unlit/Transparent";
            BloodMaterials._stainRank = 2147483647;
            BloodMaterials._dropletRank = 2147483647;
            BloodMaterials._stainByColor = new (3);
            "Universal Render Pipeline/Particles/Unlit (Particles)";
            "Universal Render Pipeline/Particles/Unlit (Particles)";
            "Universal Render Pipeline/Particles/Unlit (Particles)";
            "Universal Render Pipeline/Particles/Unlit (Particles)";
            "Universal Render Pipeline/Particles/Unlit (Particles)";
            "Universal Render Pipeline/Particles/Unlit (Particles)";
            return;
        }

    }
}
