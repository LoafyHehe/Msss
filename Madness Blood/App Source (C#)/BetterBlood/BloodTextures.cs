// ByteLab .NET CIL -> C# Decompiler
// Assembly   : MadnessBlood (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BetterBlood
{
    internal static class BloodTextures
    {
        public const int CellSplatA;
        public const int CellSplatB;
        public const int CellDisc;
        public const int CellLine;
        public const float DiscInner;
        public static Texture2D Droplet;
        public static Texture2D DropletFlat;
        private const int Cell;
        private const int BaseSize;
        private const int AtlasSize;
        private const int LibCell;
        private const int LibGrid;
        private static readonly float[] LibElong;
        private static readonly float[] LibSpeed;
        private const int LibPerBucket;
        private const float LibR0;
        private static Shape[] _shapes;
        private static byte[] _art;
        private static int _artCell;
        private static Shape[] _artShapes;
        private static int _bigArt;
        private static int _lastArt;
        private static float[] _alpha;
        private static float[] _shade;
        private static readonly Texture2D> _atlases;

        public static int get_ShapeCount()
        {
            if (BloodTextures._shapes) goto IL_000B;
            return 0;
            return /*stack*/.Length;
        }

        public static Shape GetShape(int i)
        {
            return i;
        }

        public static int PickShape(float elong, float speed)
        {
            var local_0 = 0;
            var local_1 = 0;
            var local_2 = 1;
            // goto IL_002C
            local_0 = local_2;
            local_2 = (local_2 + 1);
            if (local_2 < BloodTextures.LibElong.Length) goto IL_0008;
            var local_3 = 1;
            // goto IL_005E
            local_1 = local_3;
            local_3 = (local_3 + 1);
            if (local_3 < BloodTextures.LibSpeed.Length) goto IL_003A;
            return (0 + Rng.Range(4));
        }

        public static int get_ArtCount()
        {
            return BloodTextures._artShapes.Length;
        }

        public static int get_BigArt()
        {
            return BloodTextures._bigArt;
        }

        public static int get_SmallArt()
        {
            return (BloodTextures._artShapes.Length - BloodTextures._bigArt);
        }

        public static Shape PickArt(bool small)
        {
            if (small) goto IL_0006;
            // goto IL_000B
            var local_0 = BloodTextures._bigArt;
            if (small) goto IL_0016;
            // goto IL_001B
            var local_1 = BloodTextures.get_SmallArt();
            var local_2 = (0 + Rng.Range(local_1));
            if (arg7 <= 1) goto IL_003C;
            local_2 = (local_0 + (((local_2 - local_0) + 1) % local_1));
            BloodTextures._lastArt = local_2;
            return small;
        }

        private static void ArtOrigin(int i, ref int ox, ref int oy)
        {
            if (i < 4) goto IL_000B;
            // goto IL_0016
            var local_0 = ((((i / 2) * 4) + 2) + (i % 2));
            (8 + (i - 4));
            ((local_0 % 4) * 512);
            ((local_0 / 4) * 512);
            return;
        }

        private static void LoadArt()
        {
            if (!BloodTextures._art) goto IL_0008;
            return;
            BloodTextures._art = new Byte[0];
            var local_0 = Assembly.GetManifestResourceStream("splats.bin");
            if (local_0) goto IL_0035;
            var local_1 = new DeflateStream(0);
            var local_2 = new BinaryReader(local_1);
            var local_3 = BinaryReader.ReadInt32(local_2);
            var local_4 = (local_3 + BinaryReader.ReadInt32(local_2));
            var local_5 = BinaryReader.ReadInt32(local_2);
            if (local_3 < 1) goto IL_0075;
            if (local_4 < local_3) goto IL_0075;
            if (local_4 > 12) goto IL_0075;
            if (local_5 == 512) goto IL_0080;
            throw new Exception("unexpected format");
            var local_6 = new Shape[local_4];
            var local_8 = 0;
            // goto IL_0104
            var local_11 = 4.8828125E-4f;
            // IL_00A6: ext_0x15
            (local_5 * local_11).Uv = new RectM((local_5 * local_11));
            ref local_12.Cx = BinaryReader.ReadSingle(local_2);
            ref local_12.Cy = BinaryReader.ReadSingle(local_2);
            ref local_12.Half = BinaryReader.ReadSingle(local_2);
            local_8 = (local_8 + 1);
            if (local_8 < local_4) goto IL_008E;
            var local_7 = (((local_4 * local_5) * local_5) * 2);
            if (BinaryReader.ReadBytes(local_7).Length == local_7) goto IL_0130;
            throw new Exception("truncated");
            BloodTextures._art = BinaryReader.ReadBytes(local_7);
            BloodTextures._artCell = local_5;
            BloodTextures._bigArt = local_3;
            BloodTextures._artShapes = local_6;
            local_0 = local_2;
            if (!local_2) goto IL_0154;
            local_0 = IDisposable.Dispose(local_2);
            if (!local_1) goto IL_0160;
            local_0 = IDisposable.Dispose(local_1);
            if (!local_0) goto IL_016C;
            var local_13 = 4;
            Type.get_Assembly();
            BloodTextures.ArtOrigin(ref local_10);
            (local_9 * local_11);
            (local_10 * local_11);
            IDisposable.Dispose(local_0);
            MelonLogger.Warning(String.Concat(Exception.get_Message()));
            return;
        }

        public static int Key(Col c)
        {
            return ((MathfM.RoundToInt((c.g * 63.0f)) | 6) | MathfM.RoundToInt((c.b * 63.0f)));
        }

        public static Texture2D StainAtlas(Col blood, bool flat)
        {
            if (flat) goto IL_0011;
            // goto IL_0016
            var local_0 = (0 | 1048576);
            if (!TryGetValue(ref local_1)) goto IL_0032;
            if (!Object.op_Inequality(null)) goto IL_0032;
            return local_1;
            var local_2 = new Color32[4194304];
            var local_5 = 0;
            // goto IL_00CA
            var local_6 = 0;
            // goto IL_00BB
            var local_7 = ((local_5 * 1024) + local_6);
            if (flat) goto IL_0091;
            // goto IL_00B0
            BloodTextures.ToC32(MathfM.Clamp01(((local_7 - 0.35f) * 8.0f)));
            local_6 = (local_6 + 1);
            if (local_6 < 1024) goto IL_0058;
            local_5 = (local_5 + 1);
            if (local_5 < 1024) goto IL_0053;
            var local_3 = new Color32[256];
            var local_4 = new Byte[256];
            var local_8 = 0;
            // goto IL_0153
            if (flat) goto IL_0106;
            // goto IL_0107
            BloodTextures.ToC32(0.0f);
            var local_9 = (local_8 / 255.0f);
            if (flat) goto IL_0132;
            // goto IL_0145
            local_8 = (local_8 + 1);
            if (local_8 < 256) goto IL_00EF;
            var local_10 = 0;
            // goto IL_0208
            var local_13 = (BloodTextures._artCell * BloodTextures._artCell);
            var local_14 = ((local_10 * local_13) * 2);
            var local_15 = 0;
            // goto IL_01F9
            var local_16 = (((local_12 + local_15) * 2048) + local_11);
            var local_17 = (local_14 + (local_15 * BloodTextures._artCell));
            var local_18 = 0;
            // goto IL_01EA
            ((local_17 + local_13) + local_18);
            var local_19 = BloodTextures._art;
            BloodTextures._art.a = (local_17 + local_18);
            local_18 = (local_18 + 1);
            if (local_18 < BloodTextures._artCell) goto IL_01AC;
            local_15 = (local_15 + 1);
            if (local_15 < BloodTextures._artCell) goto IL_018A;
            local_10 = (local_10 + 1);
            var local_1 = BloodTextures.Make(String.Concat(Int32.ToString(ref local_0)));
            return local_1;
        }

        public static void Build()
        {
            if (!BloodTextures._alpha) goto IL_0022;
            if (!Object.op_Inequality(null)) goto IL_0022;
            if (!Object.op_Inequality(null)) goto IL_0022;
            return;
            var local_0 = 1024;
            BloodTextures._alpha = new Single[(local_0 * local_0)];
            BloodTextures._shade = new Single[(local_0 * local_0)];
            if (<>c.<>9__41_0) goto IL_0069;
            // IL_0058: ext_0x06
            <>c.<>9__41_0 = new Painter(local_0);
            if (<>c.<>9__41_1) goto IL_0090;
            // IL_007F: ext_0x06
            <>c.<>9__41_1 = new Painter(local_0);
            if (<>c.<>9__41_2) goto IL_00B7;
            // IL_00A6: ext_0x06
            <>c.<>9__41_2 = new Painter(local_0);
            if (<>c.<>9__41_3) goto IL_00DE;
            // IL_00CD: ext_0x06
            <>c.<>9__41_3 = new Painter(local_0);
            if (!get_Value()) goto IL_00FB;
            var local_1 = Col.white;
            var local_2 = 64;
            var local_3 = new Color32[(local_2 * local_2)];
            var local_5 = 0;
            // goto IL_01F6
            var local_6 = 0;
            // goto IL_01E8
            var local_7 = ((((local_6 + 0.5f) / local_2) * 2.0f) - 1.0f);
            var local_8 = ((((local_5 + 0.5f) / local_2) * 2.0f) - 1.0f);
            var local_9 = MathfM.Sqrt(((local_7 * local_7) + (local_8 * local_8)));
            var local_10 = (1.0f - BloodTextures.Smooth(local_9));
            var local_11 = MathfM.Clamp01((-0.3f - (V2.Distance(new V2(0.35f)) * 2.2f)));
            var local_12 = Col.op_Multiply(MathfM.Min((0.72f + (0.28f * local_11))));
            BloodTextures.ToC32(local_10);
            local_6 = (local_6 + 1);
            if (local_2) goto IL_01ED;
            local_5 = (local_5 + 1);
            BloodTextures.Droplet = BloodTextures.Make("MadnessBlood_Droplet");
            var local_4 = new Color32[(local_2 * local_2)];
            var local_13 = 0;
            // goto IL_02A7
            var local_14 = 0;
            // goto IL_029C
            var local_15 = ((((local_13 + 0.5f) / local_2) * 2.0f) - 1.0f);
            var local_16 = MathfM.Sqrt(((((((local_14 + 0.5f) / local_2) * 2.0f) - 1.0f) * ((((local_14 + 0.5f) / local_2) * 2.0f) - 1.0f)) + (local_15 * local_15)));
            BloodTextures.ToC32((0.95f - BloodTextures.Smooth(local_16)));
            local_14 = (local_14 + 1);
            if (local_14 < local_2) goto IL_0226;
            local_13 = (local_13 + 1);
            BloodTextures.DropletFlat = BloodTextures.Make("MadnessBlood_DropletFlat");
            BloodTextures.LoadArt();
            BloodTextures.PaintCell(new Painter(local_0));
            BloodTextures.PaintCell(new Painter(local_0));
            BloodTextures.PaintCell(new Painter(local_0));
            BloodTextures.PaintCell(new Painter(local_0));
            BloodTextures.BuildLibrary(local_0);
            BloodTextures.DumpAlpha(local_0);
            new V2(local_8);
            ((local_5 * local_2) + local_6);
            ((local_13 * local_2) + local_14);
            return;
        }

        public static RectM CellRect(int cell)
        {
            var local_0 = (cell / 2);
            var local_1 = 0.125f;
            return new RectM(local_1);
        }

        private static void BuildLibrary(int size)
        {
            BloodTextures._shapes = new Shape[((BloodTextures.LibElong.Length * BloodTextures.LibSpeed.Length) * 4)];
            var local_0 = new SplatMesh();
            var local_1 = 4;
            var local_2 = 0;
            var local_3 = 0;
            // goto IL_00CB
            var local_4 = 0;
            // goto IL_00B9
            var local_5 = 0;
            // goto IL_00AE
            var local_6 = (local_2 % 8);
            var local_7 = (local_2 / 8);
            local_2 = (local_2 + 1);
            if (local_6 >= local_1) goto IL_0051;
            if (local_7 < local_1) goto IL_0039;
            var local_8 = ((((local_3 * BloodTextures.LibSpeed.Length) + local_4) * 4) + local_5);
            local_5 = (local_5 + 1);
            if (local_5 < 4) goto IL_0039;
            local_4 = (local_4 + 1);
            local_3 = (local_3 + 1);
            SplatMesh.Clear(local_0);
            SplatMesh.Splat(0);
            (local_6 * 128);
            BloodTextures.Trace((local_7 * 128));
            return;
        }

        private static void DumpAlpha(int size)
        {
            var local_0 = Path.Combine("MadnessBlood");
            Directory.CreateDirectory(local_0);
            var local_4 = new DefaultInterpolatedStringHandler(2);
            var local_1 = Encoding.GetBytes(DefaultInterpolatedStringHandler.ToStringAndClear(ref local_4));
            var local_2 = new Byte[(size * size)];
            var local_5 = 0;
            // goto IL_00BB
            var local_6 = 0;
            // goto IL_00B0
            local_6 = (local_6 + 1);
            if (local_6 < size) goto IL_007A;
            local_5 = (local_5 + 1);
            if (local_5 < size) goto IL_0075;
            var local_3 = File.Create(Path.Combine("stain_atlas_alpha.pgm"));
            local_0 = Stream.Write(local_2.Length);
            if (!local_3) goto IL_00F2;
            var local_7 = 4;
            Encoding.get_ASCII();
            DefaultInterpolatedStringHandler.AppendLiteral("P5\n");
            tok_0x2b00000b(size);
            DefaultInterpolatedStringHandler.AppendLiteral(" ");
            tok_0x2b00000b(size);
            DefaultInterpolatedStringHandler.AppendLiteral("\n255\n");
            ((((size - 1) - local_5) * size) + local_6);
            (((local_5 * size) + local_6) * 255.0f);
            MathfM.Clamp(255.0f);
            Stream.Write(local_1.Length);
            IDisposable.Dispose(local_3);
            MelonLogger.Warning(String.Concat(Exception.get_Message()));
            return;
        }

        private static Shape Trace(SplatMesh sm, int size, int ox, int oy)
        {
            var local_0 = SplatMesh.get_Verts();
            var local_1 = SplatMesh.get_Uvs();
            var local_2 = SplatMesh.get_Tris();
            var local_3 = 3.4028235E38f;
            var local_4 = 3.4028235E38f;
            var local_5 = -3.4028235E38f;
            var local_6 = -3.4028235E38f;
            var local_12 = 0;
            // goto IL_0093
            var local_13 = get_Item();
            local_3 = local_13.x;
            local_4 = local_13.y;
            local_5 = local_13.x;
            local_6 = local_13.y;
            local_12 = (local_12 + 1);
            if (local_12 < get_Count()) goto IL_0035;
            var local_7 = ((local_3 + local_5) * 0.5f);
            var local_8 = ((local_4 + local_6) * 0.5f);
            var local_9 = (((MathfM.Max((local_6 - local_4)) * 0.5f) * 1.16f) + 1.0E-5f);
            var local_10 = (128.0f / (local_9 * 2.0f));
            var local_14 = 0;
            // goto IL_0133
            var local_15 = 0;
            // goto IL_0124
            local_15 = (local_15 + 1);
            if (local_15 < 128) goto IL_00F2;
            local_14 = (local_14 + 1);
            if (local_14 < 128) goto IL_00ED;
            var local_16 = 0;
            // goto IL_0414
            var local_17 = get_Item();
            var local_18 = get_Item();
            var local_19 = get_Item();
            var local_20 = (((get_Item().x - local_7) + local_9) * local_10);
            var local_21 = (((get_Item().y - local_8) + local_9) * local_10);
            var local_22 = (((get_Item().x - local_7) + local_9) * local_10);
            var local_23 = (((get_Item().y - local_8) + local_9) * local_10);
            var local_24 = (((get_Item().x - local_7) + local_9) * local_10);
            var local_25 = (((get_Item().y - local_8) + local_9) * local_10);
            var local_26 = (((local_22 - local_20) * (local_25 - local_21)) - ((local_23 - local_21) * (local_24 - local_20)));
            var local_27 = MathfM.Max(MathfM.FloorToInt(MathfM.Min(MathfM.Min(local_24))));
            var local_28 = MathfM.Min(MathfM.CeilToInt(MathfM.Max(MathfM.Max(local_24))));
            var local_29 = MathfM.Min(MathfM.CeilToInt(MathfM.Max(MathfM.Max(local_25))));
            var local_30 = get_Item();
            var local_31 = get_Item();
            var local_32 = get_Item();
            var local_33 = local_1;
            // goto IL_0405
            var local_34 = local_27;
            // goto IL_03F6
            var local_35 = (local_34 + 0.5f);
            var local_36 = (local_33 + 0.5f);
            var local_37 = ((((local_22 - local_35) * (local_25 - local_36)) - ((local_23 - local_36) * (local_24 - local_35))) / local_26);
            var local_38 = ((((local_24 - local_35) * (local_21 - local_36)) - ((local_25 - local_36) * (local_20 - local_35))) / local_26);
            var local_39 = ((1.0f - local_37) - local_38);
            var local_40 = (((local_30.x * local_37) + (local_31.x * local_38)) + (local_32.x * local_39));
        }

        private static void PaintCell(int size, int cx, int cy, Painter paint)
        {
            var local_0 = 0;
            // goto IL_009F
            var local_1 = 0;
            // goto IL_0090
            var local_2 = ((((local_1 + 0.5f) / 256.0f) * 2.0f) - 1.0f);
            var local_3 = ((((local_0 + 0.5f) / 256.0f) * 2.0f) - 1.0f);
            var local_4 = Painter.Invoke(local_3);
            var local_5 = ((cx * 256) + local_1);
            var local_6 = ((cy * 256) + local_0);
            local_1 = (local_1 + 1);
            local_0 = (new Method_16777215(256) + 1);
            ((local_6 * size) + local_5);
            ((local_6 * size) + local_5);
            (local_0 % 256);
            return;
        }

        private static V2 Splat(float u, float v, int seed, int satellites)
        {
            var local_0 = new Random(seed);
            var local_1 = MathfM.Sqrt(((u * u) + (v * v)));
            var local_2 = MathfM.Atan2(u);
            var local_3 = 0.42f;
            var local_4 = 0.0f;
            var local_12 = 2;
            // goto IL_0071
            local_4 = (local_4 + (((Random.NextDouble(local_0) * 0.11) / (local_12 * 0.5)) * MathfM.Sin(((local_12 * local_2) + (Random.NextDouble(local_0) * 6.283f)))));
            local_12 = (local_12 + 1);
            if (local_12 <= 9) goto IL_002E;
            var local_5 = (local_3 * (1.0f + local_4));
            var local_6 = ((local_5 + 0.01f) - BloodTextures.Smooth(local_1));
            var local_7 = MathfM.Clamp01(((local_5 - local_1) / local_5));
            var local_8 = local_6;
            var local_9 = MathfM.Lerp(MathfM.Sqrt(local_7));
            var local_10 = (BloodTextures.Smooth(MathfM.Abs((local_5 - local_1))) * local_6);
            local_9 = (local_9 * (1.0f - (0.18f * local_10)));
            var local_11 = (local_0 + Random.Next(5));
            var local_13 = 0;
            // goto IL_0210
            var local_14 = (Random.NextDouble(local_0) * 6.283f);
            var local_15 = (0.15f + (Random.NextDouble(local_0) * 0.35f));
            var local_16 = (0.025f + (Random.NextDouble(local_0) * 0.03f));
            var local_19 = MathfM.Abs(((local_17.x * v) - (local_17.y * u)));
            var local_20 = ((V2.Dot(local_17) - (local_3 * 0.8f)) / local_15);
            var local_22 = (local_16 * (1.0f - (local_20 * 0.7f)));
            local_8 = MathfM.Max((local_22 - BloodTextures.Smooth(local_19)));
            var local_21 = V2.op_Multiply((((local_3 * 0.8f) + local_15) + local_16));
            local_8 = MathfM.Max(BloodTextures.Dot((local_16 * 1.5f)));
            local_13 = (local_13 + 1);
            // IL_0216: ext_0xFF
            var local_23 = 0;
            // goto IL_02A9
            var local_24 = (Random.NextDouble(local_0) * 6.283f);
            var local_25 = (local_3 * (1.15f + (Random.NextDouble(local_0) * 0.9f)));
            var local_26 = (0.015f + (Random.NextDouble(local_0) * 0.045f));
            local_0 = 0.97f;
            local_25 = (0.97f - local_26);
            local_8 = MathfM.Max(BloodTextures.Dot(local_26));
            local_23 = (local_23 + 1);
            return new V2(local_9);
        }

        private static V2 Disc(float u, float v)
        {
            var local_0 = MathfM.Sqrt(((u * u) + (v * v)));
            var local_1 = MathfM.Clamp01((local_0 / 0.8f));
            var local_2 = MathfM.Lerp((local_1 * local_1));
            local_2 = (0.16f * (0.1f - (0.0f * BloodTextures.Smooth(MathfM.Abs((local_0 - 0.76f))))));
            return new V2(local_2);
        }

        private static V2 Line(float u, float v)
        {
            var local_0 = MathfM.Abs(u);
            var local_1 = MathfM.Lerp(local_0);
            return new V2(local_1);
        }

        private static V2 Pool(float u, float v)
        {
            var local_0 = new Random(4242);
            var local_1 = MathfM.Sqrt(((u * u) + (v * v)));
            var local_2 = MathfM.Atan2(u);
            var local_3 = 0.0f;
            var local_7 = 3;
            // goto IL_005E
            local_3 = (local_3 + ((Random.NextDouble(local_0) * 0.06) * MathfM.Sin(((local_7 * local_2) + (Random.NextDouble(local_0) * 6.283f)))));
            local_7 = (local_7 + 1);
            if (local_7 <= 7) goto IL_002B;
            var local_4 = (0.9f * (1.0f + local_3));
            local_4 = 0.97f;
            var local_5 = MathfM.Clamp01(((local_4 - local_1) / local_4));
            var local_6 = MathfM.Lerp(MathfM.Pow(0.6f));
            local_6 = (0.0f + (BloodTextures.Smooth((local_4 - local_1)) * 0.2f));
            return new V2(local_6);
        }

        private static V2 Drip(float u, float v)
        {
            var local_0 = ((1.0f - v) * 0.5f);
            var local_1 = MathfM.Lerp(local_0);
            var local_2 = (0.85f * MathfM.Lerp(local_0));
            return new V2(local_2);
        }

        private static float Dot(V2 p, V2 c, float radius)
        {
            var local_0 = V2.Distance(c);
            return (radius - BloodTextures.Smooth(local_0));
        }

        private static float Smooth(float e0, float e1, float x)
        {
            var local_0 = MathfM.Clamp01(((x - e0) / (e1 - e0)));
            return ((local_0 * local_0) * (3.0f - (2.0f * local_0)));
        }

        private static Color32 ToC32(Col c, float a)
        {
            return new Color32(MathfM.Clamp(255.0f));
        }

        private static Texture2D Make(int size, Color32[] px, string name)
        {
            var local_0 = new Texture2D(1);
            local_0 = px.Length;
            var local_1 = Texture.set_anisoLevel();
            var local_2 = 0;
            // goto IL_0046
            local_2 = (local_2 + 1);
            if (local_2 < px.Length) goto IL_0034;
            return local_0;
        }

        private static BloodTextures()
        {
            BloodTextures.LibElong = RuntimeHelpers.InitializeArray(new Single[4]);
            BloodTextures.LibSpeed = RuntimeHelpers.InitializeArray(new Single[3]);
            BloodTextures._artShapes = new Shape[0];
            BloodTextures._lastArt = -1;
            BloodTextures._atlases = new (new Single[3]);
            return;
        }

    }
}
