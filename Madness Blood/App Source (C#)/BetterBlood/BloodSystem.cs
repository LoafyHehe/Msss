// ByteLab .NET CIL -> C# Decompiler
// Assembly   : MadnessBlood (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BetterBlood
{
    internal static class BloodSystem
    {
        private static Droplet[] _drops;
        private static int _count;
        private static readonly Wound> _wounds;
        private static readonly StainManager _stains;
        private static DropletRenderer _renderer;
        private static Col _spawnColor;
        private static IntPtr _spawnSource;
        private static readonly Dictionary`2<IntPtr, IntPtr> _bodyOf;
        private static readonly Dictionary`2<IntPtr, bool> _isRig;
        private static readonly Jet> _jets;
        private static int _strandIds;
        private static int _spawnStrand;
        private static int _spawnSeq;
        private static V3 _spawnInherit;
        private static long[] _sKeys;
        private static int[] _sOrder;
        private static bool[] _sLink;
        private static int _sCount;
        private static Camera _eyeCam;
        private static float _eyeCheck;
        private static readonly V3>> _recent;
        private static readonly Col> _edgeDrop;
        private static readonly Col> _floorReached;
        private static float _nextMatCheck;
        private static V3 _eyePos;
        private static int _raycasts;
        private static readonly Stopwatch _sw;
        private static double _msSum;
        private static double _msMax;
        private static int _frames;
        private static int _raySum;
        private static float _nextStatLog;
        private static float _lastWarn;
        private static readonly Dictionary`2<IntPtr, float> _impactCool;
        private static float _impactWindow;
        private static int _impactsInWindow;
        private static readonly Col>> _ceiling;

        private static bool IsRig(Collider c)
        {
            if (!Object.op_Equality(null)) goto IL_000B;
            return 0;
            var local_0 = Il2CppObjectBase.get_Pointer();
            if (!TryGetValue(ref local_1)) goto IL_0023;
            return local_1;
            var local_1 = 0;
            local_1 = Object.op_Inequality(null);
            if (get_Count() <= 8192) goto IL_0052;
            return local_1;
        }

        internal static IntPtr BodyId(Collider c)
        {
            if (!Object.op_Equality(null)) goto IL_000F;
            return IntPtr.Zero;
            var local_0 = Il2CppObjectBase.get_Pointer();
            if (!TryGetValue(ref local_1)) goto IL_0027;
            return local_1;
            var local_1 = IntPtr.Zero;
            var local_2 = tok_0x2b000008(c);
            if (!Object.op_Inequality(null)) goto IL_0046;
            local_1 = Il2CppObjectBase.get_Pointer();
            // goto IL_0079
            var local_3 = tok_0x2b000009(c);
            if (!Object.op_Inequality(null)) goto IL_005F;
            local_1 = Il2CppObjectBase.get_Pointer();
            // goto IL_0079
            if (!Object.op_Inequality(null)) goto IL_0079;
            local_1 = Il2CppObjectBase.get_Pointer();
            if (get_Count() <= 8192) goto IL_0099;
            return local_1;
        }

        private static void SpawnColored(Col c, V3 p, V3 v, float r, float life, bool mist, bool flow, float light)
        {
            BloodSystem._spawnColor = c;
            BloodSystem._spawnSource = IntPtr.Zero;
            BloodSystem.Spawn(light);
            return;
        }

        public static void Clear()
        {
            BloodSystem._count = 0;
            BloodSystem._sCount = 0;
            Surfaces.Clear();
            Clear(BloodSystem._wounds);
            Clear(BloodSystem._jets);
            Clear(BloodSystem._recent);
            Clear(BloodSystem._bodyOf);
            Clear(BloodSystem._ceiling);
            StainManager.Clear(BloodSystem._stains);
            return;
        }

        public static void Tick(float dt)
        {
            if (BloodMaterials.Ready) goto IL_0008;
            return;
            return;
            if (BloodMaterials.Ready) goto IL_003B;
            BloodSystem.CheckMaterials(MathfM.Min(0.05f));
            BloodSystem.Warn(local_1);
            return;
            BloodSystem._raycasts = 0;
            BloodSystem._eyePos = BloodSystem.Eye(Stopwatch.Restart(BloodSystem._sw));
            var local_4 = BloodSystem.TickDroplets(dt);
            var local_5 = 0;
            BloodSystem._sCount = 0;
            var local_6 = BloodSystem.TickCeiling(BloodSystem.Warn(local_5));
            var local_7 = StainManager.Tick(BloodSystem._floorReached);
            var local_8 = DropletRenderer.Draw(BloodSystem._eyePos);
            var local_9 = Stopwatch.get_Elapsed();
            var local_0 = TimeSpan.get_TotalMilliseconds();
            BloodSystem._msSum = (BloodSystem._msSum + local_0);
            BloodSystem._msMax = local_0;
            BloodSystem._frames = (BloodSystem._frames + 1);
            BloodSystem._raySum = (BloodSystem._raySum + BloodSystem._raycasts);
            if (!get_Value()) goto IL_01C5;
            BloodSystem.TickWounds(dt);
            BloodSystem.Warn(local_2);
            BloodSystem.TickJets(dt);
            BloodSystem.Warn(local_3);
            BloodSystem.Warn(local_4);
            BloodSystem.StrandPass(dt);
            BloodSystem.Warn(local_6);
            BloodSystem.EnsureRenderer(BloodSystem.Warn(local_7));
            BloodSystem.Warn(local_8);
            Stopwatch.Stop(BloodSystem._sw);
            Time.get_realtimeSinceStartup();
            BloodSystem.ResetStats(MelonLogger.Msg(BloodSystem.Stats(arg2)));
            return;
        }

        public static string Stats()
        {
            var local_0 = MathfM.Max(BloodSystem._frames);
            return DefaultInterpolatedStringHandler.ToStringAndClear(ref local_1);
        }

        public static void LogStats()
        {
            BloodSystem.ResetStats(MelonLogger.Msg(BloodSystem.Stats()));
            return;
        }

        private static void ResetStats()
        {
            BloodSystem._msMax = 0.0;
            BloodSystem._msSum = 0.0;
            BloodSystem._frames = 0;
            BloodSystem._raySum = 0;
            return;
        }

        private static void CheckMaterials()
        {
            Time.get_realtimeSinceStartup();
            return;
            BloodSystem._nextMatCheck = (Time.get_realtimeSinceStartup() + 1.0f);
            if (!BloodMaterials.Healthy()) goto IL_0025;
            return;
            BloodSystem.RebuildMaterials(MelonLogger.Warning("MadnessBlood: a blood material lost its shader (level unloaded?) - rebuilding."));
            return;
        }

        public static void RebuildMaterials()
        {
            if (BloodMaterials.EnsureReady(BloodMaterials.Invalidate())) goto IL_000D;
            return;
            if (BloodSystem._renderer) goto IL_0018;
            // goto IL_0022
            DropletRenderer.SetMaterial(BloodMaterials.DropletMat);
            StainManager.RefreshMaterials(BloodSystem._stains);
            return;
        }

        private static void Warn(string what, Exception e)
        {
            (Time.get_realtimeSinceStartup() - BloodSystem._lastWarn);
            return;
            BloodSystem._lastWarn = Time.get_realtimeSinceStartup();
            MelonLogger.Warning(String.Concat(Exception.get_Message()));
            return;
        }

        private static void EnsureRenderer()
        {
            var local_0 = MathfM.Clamp(8000);
            if (BloodSystem._drops.Length == local_0) goto IL_0079;
            BloodSystem._sKeys = new Int64[local_0];
            BloodSystem._sOrder = new Int32[local_0];
            BloodSystem._sLink = new Boolean[local_0];
            BloodSystem._sCount = 0;
            BloodSystem._count = MathfM.Min(local_0);
            if (BloodSystem._renderer) goto IL_006E;
            // goto IL_0073
            BloodSystem._renderer = null;
            if (!BloodSystem._renderer) goto IL_008C;
            if (DropletRenderer.get_Alive()) goto IL_009D;
            BloodSystem._renderer = new DropletRenderer(BloodMaterials.DropletMat);
            get_Value();
            tok_0x2b00000c(local_0);
            DropletRenderer.Destroy(BloodSystem._count);
            return;
            DropletRenderer.SetMaterial(BloodMaterials.DropletMat);
            return;
        }

        public static void OnHit(BloodHit hit)
        {
            if (get_Value()) goto IL_000D;
            return;
            return;
            if (!hit.Player) goto IL_002C;
            if (get_Value()) goto IL_002C;
            return;
            if (BloodMaterials.EnsureReady()) goto IL_0034;
            return;
            var local_0 = MathfM.Max(get_Value());
            var local_2 = (local_0 * 0.03f);
            BloodSystem.EnsureRenderer(BloodMaterials.DumpIfNeeded());
            BloodSystem.Skip(hit);
            return;
            if (V3.get_sqrMagnitude() > 1.0E-4f) goto IL_008E;
            // goto IL_009A
            var local_1 = V3.get_normalized();
            if (V3.get_sqrMagnitude() > 1.0E-4f) goto IL_00B6;
            // goto IL_00C2
            local_2 = V3.get_normalized();
            local_1 = V3.forward;
            local_2 = V3.op_UnaryNegation(local_1);
            var local_3 = hit.Point;
            local_1.Point = BloodSystem.SnapToSurface(ref local_2);
            if (!Object.op_Equality(null)) goto IL_0162;
            if (!Object.op_Inequality(null)) goto IL_0162;
            var local_8 = V3.op_Implicit(Transform.get_position());
            var local_9 = V3.op_Subtraction(hit.Point);
            local_3.Point = local_8;
            if (!BloodSystem.IsDuplicate(hit.Point)) goto IL_017B;
            V3.get_sqrMagnitude();
            V3.get_sqrMagnitude();
            V3.get_sqrMagnitude();
            BloodSystem.Skip(hit);
            return;
            var local_4 = MathfM.Clamp(4.0f);
            local_0 = 2;
            local_4 = (local_4 * 0.55f);
            if (!hit.Head) goto IL_01B9;
            local_4 = (local_4 * 1.4f);
            if (!hit.Player) goto IL_01D0;
            local_4 = (local_4 * get_Value());
            local_2 = 0.01f;
            (hit.Damage / local_0);
            BloodSystem.Skip(hit);
            return;
            if (!(get_Value())) goto IL_0338;
            if (Object.op_Inequality(null)) goto IL_0296;
            // goto IL_02A1
            if (Object.op_Inequality(null)) goto IL_02C9;
            // goto IL_02D4
            local_9 = V3.op_Subtraction(local_3);
            var local_5 = get_Value();
            var local_6 = get_Value();
            var local_7 = LightSampler.Sample(BloodMaterials.DropletIsLit);
            if (hit.Color.a > 0.0f) goto IL_0381;
            // goto IL_0387
            BloodSystem._spawnColor = hit.Color;
            BloodSystem._spawnSource = BloodSystem.BodyId(hit.Collider);
            BloodSystem._spawnInherit = V3.zero;
            if (Object.op_Inequality(null)) goto IL_03B7;
            // goto IL_03C2
            var local_11 = Collider.get_attachedRigidbody();
            if (!Object.op_Inequality(null)) goto IL_03FA;
            if (Rigidbody.get_isKinematic()) goto IL_03FA;
            var local_12 = V3.op_Implicit(Rigidbody.get_velocity());
            BloodSystem._spawnInherit = local_12;
            if (!hit.Player) goto IL_0412;
            // goto IL_0413
            if (!(1)) goto IL_0563;
            local_9 = V3.op_Addition(V3.op_Multiply(0.6f));
            var local_13 = V3.get_normalized();
            if (hit.Type == 16) goto IL_044D;
            local_9 = V3.op_Addition(V3.op_Multiply(0.9f));
            local_13 = V3.get_normalized();
        }

        public static void OnImpact(Transform part, V3 point, V3 n, float speed, float threshold, V3 bodyVel, Col color, IntPtr source, Func`1<bool> alive, bool player)
        {
            if (!get_Value()) goto IL_0018;
            if (get_Value()) goto IL_0019;
            return;
            if (!player) goto IL_002A;
            if (get_Value()) goto IL_002A;
            return;
            if (BloodMaterials.EnsureReady()) goto IL_0032;
            return;
            var local_0 = Time.get_time();
            if (!IntPtr.op_Inequality(IntPtr.Zero)) goto IL_008F;
            if (!TryGetValue(ref local_22)) goto IL_0061;
            return;
            if (get_Count() <= 512) goto IL_007C;
            var local_2 = 1.0f;
            BloodSystem._impactWindow = local_0;
            BloodSystem._impactsInWindow = 0;
            BloodSystem._impactsInWindow = (BloodSystem._impactsInWindow + 1);
            if ((BloodSystem._impactsInWindow + 1) <= 12) goto IL_00BB;
            Clear(BloodSystem._impactCool);
            set_Item();
            (local_0 - BloodSystem._impactWindow);
            return;
            var local_1 = MathfM.Clamp(2.5f);
            if (player) goto IL_00F1;
            // goto IL_0110
            local_2 = (0.2f * MathfM.Clamp(1.5f));
            (speed - threshold);
            (0.5f / MathfM.Max(threshold));
            get_Value();
            (get_Value() * 1.5f);
            return;
            var local_3 = (local_2 * MathfM.Min(2.0f));
            if (!(get_Value())) goto IL_0204;
            if (color.a > 0.0f) goto IL_021E;
            // goto IL_0220
            BloodSystem._spawnColor = color;
            BloodSystem._spawnSource = source;
            BloodSystem._spawnInherit = V3.zero;
            var local_4 = BloodSystem._spawnColor;
            var local_5 = V3.op_Subtraction(V3.op_Multiply(V3.Dot(n)));
            var local_6 = V3.get_magnitude();
            if (local_6 > 0.2f) goto IL_0273;
            // goto IL_027C
            var local_7 = V3.op_Division(local_6);
            var local_8 = LightSampler.Sample(BloodMaterials.StainIsLit);
            var local_9 = LightSampler.Sample(BloodMaterials.DropletIsLit);
            var local_10 = MathfM.Clamp(0.8f);
            var local_11 = MathfM.Clamp(0.12f);
            var local_12 = MathfM.Clamp(1.5f);
            var local_13 = ((0.0065f + (0.0035f * local_1)) * local_12);
            var local_14 = (0.0022f * local_12);
            var local_15 = MathfM.Min((local_6 / 4.0f));
            var local_16 = BloodSystem.Tangent(n);
            var local_17 = V3.Cross(local_16);
            var local_18 = V3.op_Addition(V3.op_Multiply(local_11));
            var local_19 = BloodSystem.Count((local_3 * MathfM.Min(1.6f)));
            var local_24 = 0;
            // goto IL_0459
            var local_25 = Rng.get_value();
            var local_26 = Rng.Range(6.2831855f);
            var local_30 = V3.op_Subtraction(local_18);
            var local_27 = V3.get_normalized();
            var local_28 = (0.7f * Rng.Range(1.25f));
            var local_29 = (Rng.Range(4.5f) + (1.2f * local_1));
            local_24 = (local_24 + 1);
            local_30 = V3.op_Addition(V3.op_Multiply(0.8f));
            var local_20 = V3.get_normalized();
            var local_21 = V3.op_Addition(V3.op_Multiply(0.03f));
        }

        private static V3 SnapToSurface(Collider c, V3 p, V3 dir, V3 n)
        {
            if (!Object.op_Equality(null)) goto IL_000B;
            return p;
            var local_0 = tok_0x2b00000e(c);
            if (Object.op_Equality(null)) goto IL_0024;
            // goto IL_0025
            if (!1) goto IL_008B;
            var local_6 = V3.op_Implicit(Collider.ClosestPoint(V3.op_Implicit(p)));
            var local_7 = V3.op_Subtraction(local_6);
            var local_8 = V3.get_sqrMagnitude();
            var local_9 = V3.op_Division(MathfM.Sqrt(local_8));
            var local_10 = local_6;
            var local_1 = Collider.get_bounds();
            var local_11 = V3.op_Implicit(Bounds.get_extents());
            var local_2 = MathfM.Max((V3.get_magnitude() * 2.2f));
            if (!Collider.Raycast((local_2 * 1.05f))) goto IL_0119;
            local_10 = V3.op_Implicit(RaycastHit.get_point());
            var local_4 = V3.op_Subtraction(V3.op_Implicit(Bounds.get_center()));
            if (V3.get_sqrMagnitude() > 1.0E-6f) goto IL_0143;
            // goto IL_014A
            local_4 = V3.get_normalized();
            if (!Collider.Raycast((local_2 * 1.05f))) goto IL_01A3;
            local_10 = V3.op_Implicit(RaycastHit.get_point());
            // goto IL_01B6
            local_10 = V3.op_Implicit(Bounds.get_center());
            return p;
            return local_10;
        }

        public static void TestSpray()
        {
            var local_0 = new <>c__DisplayClass51_0();
            if (BloodMaterials.EnsureReady()) goto IL_000E;
            return;
            var local_1 = Camera.get_main();
            if (!Object.op_Equality(null)) goto IL_0063;
            var local_9 = GetEnumerator(Camera.get_allCameras());
            // goto IL_004C
            var local_10 = get_Current();
            if (!Object.op_Inequality(null)) goto IL_004C;
            if (!Behaviour.get_isActiveAndEnabled()) goto IL_004C;
            local_1 = local_10;
            if (IEnumerator.MoveNext(local_9)) goto IL_002B;
            var local_2 = 1;
            if (!local_9) goto IL_0062;
            if (!Object.op_Equality(null)) goto IL_0077;
            IDisposable.Dispose(local_9);
            MelonLogger.Warning("MadnessBlood: no camera found for the test spray.");
            return;
            local_2 = V3.op_Implicit(Transform.get_forward());
            var local_3 = 1.2f;
            if (!Physics.Raycast(1)) goto IL_00CC;
            local_3 = MathfM.Clamp(3.0f);
            var local_5 = V3.op_Addition(V3.op_Multiply(local_3));
            var local_6 = LightSampler.Sample(BloodMaterials.DropletIsLit);
            BloodSystem._spawnColor = Col.op_Implicit(BloodColors.get_Default());
            BloodSystem._spawnSource = IntPtr.Zero;
            var local_7 = get_Value();
            var local_8 = get_Value();
            BloodSystem.Burst(1).until = (Time.get_time() + 6.0f);
            var local_11 = V3.Lerp(0.3f);
            // IL_0207: ext_0x06
            Component.get_transform();
            Transform.get_position();
            V3.op_Implicit(local_2);
            Surfaces.get_Mask();
            (RaycastHit.get_distance() - 1.2f);
            V3.op_Implicit(Transform.get_position());
            BloodSystem.Count((7.0f * local_8));
            (2.4f * local_7);
            (5.8f * local_7);
            BloodSystem.Tendrils(local_6);
            BloodSystem.Count((12.0f * local_8));
            (2.2f * local_7);
            (5.5f * local_7);
            BloodSystem.Burst(0);
            BloodSystem.Count((30.0f * local_8));
            (3.0f * local_7);
            (7.0f * local_7);
            V3.op_UnaryNegation(local_2);
            V3.get_normalized();
            new (local_0);
            BloodSystem.AddWound(0);
            MelonLogger.Msg("MadnessBlood: test spray.");
            return;
        }

        private static bool TryExit(Collider col, V3 entry, V3 dir, V3 p, V3 n)
        {
            var local_0 = V3.zero;
            if (!Collider.Raycast(0.9f)) goto IL_008A;
            var local_3 = 1;
            return 0;
            return local_3;
        }

        private static void Skip(string why, BloodHit hit)
        {
            if (get_Value()) goto IL_000D;
            return;
            if (Object.op_Inequality(null)) goto IL_00AA;
            // goto IL_00B5
            DefaultInterpolatedStringHandler(5);
            DefaultInterpolatedStringHandler.AppendLiteral("MadnessBlood hit skipped (");
            DefaultInterpolatedStringHandler.AppendFormatted(why);
            DefaultInterpolatedStringHandler.AppendLiteral("): dmg=");
            tok_0x2b000003("0.###");
            DefaultInterpolatedStringHandler.AppendLiteral(" type=");
            tok_0x2b00000d(hit.Type);
            DefaultInterpolatedStringHandler.AppendLiteral(" player=");
            tok_0x2b000004(hit.Player);
            DefaultInterpolatedStringHandler.AppendLiteral(" ");
            DefaultInterpolatedStringHandler.AppendLiteral("collider='");
            DefaultInterpolatedStringHandler.AppendFormatted(Object.get_name());
            DefaultInterpolatedStringHandler.AppendLiteral("'");
            MelonLogger.Msg(DefaultInterpolatedStringHandler.ToStringAndClear(ref local_0));
            return;
        }

        private static bool IsDuplicate(V3 p)
        {
            var local_0 = new <>c__DisplayClass54_0();
            /*stack*/.now = Time.get_time();
            // IL_0017: ext_0x06
            RemoveAll(new (local_0));
            var local_1 = GetEnumerator(BloodSystem._recent);
            // goto IL_005A
            var local_2 = V3.op_Subtraction(p);
            var local_3 = 1;
            if (0.0016f <= arg2) goto IL_006D;
            if (MoveNext(V3.get_sqrMagnitude())) goto IL_0035;
            // IL_0067: ext_0x16
            return 0;
            return local_3;
        }

        private static void AddWound(Transform anchor, V3 p, V3 n, float intensity, Func`1<bool> alive, bool player)
        {
            var local_0 = MathfM.Max(get_Value());
            // goto IL_001E
            if (get_Count() >= local_0) goto IL_0013;
            new Wound(RemoveAt(0)).Anchor = anchor;
            new Wound(RemoveAt(0)).Pos = p;
            new Wound(RemoveAt(0)).Normal = n;
            new Wound(RemoveAt(0)).Intensity = intensity;
            0.6f.Duration = (1.4f * MathfM.Lerp(MathfM.Clamp01((intensity / 3.0f))));
            if (alive) goto IL_009E;
            if (<>c.<>9__55_0) goto IL_009E;
            // IL_008D: ext_0x06
            <>c.<>9__55_0 = new (local_0);
            <>c.<>9.Alive = new (local_0);
            get_Value().Player = player;
            get_Value().Color = BloodSystem._spawnColor;
            get_Value().Source = BloodSystem._spawnSource;
            0.25f.NextPulse = Rng.Range(0.5f);
            0.05f.NextFlow = Rng.Range(0.2f);
            n.Light = LightSampler.Sample(BloodMaterials.DropletIsLit);
            p.NextLight = 1.0f;
            p.Vel = BloodSystem._spawnInherit;
            var local_1 = p;
            if (!Object.op_Inequality(null)) goto IL_019C;
            local_1.Anchored = 1;
            anchor.LocalPos = V3.op_Implicit(Transform.InverseTransformPoint(V3.op_Implicit(p)));
            anchor.LocalNormal = V3.op_Implicit(Transform.InverseTransformDirection(V3.op_Implicit(n)));
            local_1.Body = BloodSystem.BodyCore(anchor);
            if (!Object.op_Inequality(null)) goto IL_019C;
            var local_2 = V3.op_Subtraction(p);
            V3.op_Implicit(Transform.get_position()).BodyReach = ((V3.get_magnitude() * 4.0f) + 1.5f);
            new Wound(RemoveAt(0));
            new Wound(RemoveAt(0));
            get_Value();
            get_Value();
            get_Value();
            get_Value();
            get_Value();
            Add(local_1);
            return;
        }

        private static Transform BodyCore(Transform part)
        {
            var local_0 = tok_0x2b000008(part);
            if (!Object.op_Inequality(null)) goto IL_002F;
            if (Object.op_Inequality(null)) goto IL_0021;
            // goto IL_002C
            var local_2 = Rig.get_m_pelvis();
            var local_1 = tok_0x2b000009(part);
            if (!Object.op_Inequality(null)) goto IL_0069;
            if (!PuppetMaster.get_muscles()) goto IL_0069;
            if (get_Length() <= 0) goto IL_0069;
            local_2 = Muscle.get_transform();
            return null;
            return local_2;
        }

        private static void TickWounds(float dt)
        {
            var local_0 = get_Value();
            var local_1 = get_Value();
            var local_2 = (get_Count() - 1);
            // goto IL_0484
            var local_3 = get_Item();
            local_3.Age = (local_3.Age + dt);
            BloodSystem._spawnColor = local_3.Color;
            BloodSystem._spawnSource = local_3.Source;
            if (!(local_3.Anchored)) goto IL_01F4;
            if (Object.op_Equality(null)) goto IL_0083;
            if (GameObject.get_activeInHierarchy()) goto IL_0093;
            // goto IL_0480
            var local_7 = V3.op_Implicit(Transform.TransformPoint(V3.op_Implicit(local_3.LocalPos)));
            if (!Object.op_Inequality(null)) goto IL_0128;
            var local_8 = V3.op_Subtraction(local_7);
            if (!get_Value()) goto IL_0118;
            // goto IL_0480
            if (!local_3.HasVel) goto IL_015D;
            local_8 = V3.op_Subtraction(local_3.Pos);
            // goto IL_0480
            if (!local_3.HasVel) goto IL_01BB;
            var local_9 = V3.op_Division(dt);
            local_9 = V3.zero;
            1.0f.Vel = V3.Lerp(MathfM.Min((dt * 12.0f)));
            local_3.HasVel = 1;
            local_3.Pos = local_7;
            var local_10 = Transform.TransformDirection(V3.op_Implicit(local_3.LocalNormal));
            local_3.Anchor.Normal = V3.op_Implicit(Vector3.get_normalized());
            var local_4 = 1;
            local_4 = Invoke(local_3.Alive);
            if (local_4) goto IL_0216;
            local_3.WasDead = 1;
            // goto IL_022E
            if (!local_3.WasDead) goto IL_022E;
            // goto IL_0480
            if (local_3.WasDead) goto IL_023E;
            // goto IL_024F
            var local_5 = (local_3.Duration * get_Value());
            // goto IL_0480
            var local_6 = MathfM.Pow(0.7f);
            local_3.NextLight = (local_3.NextLight - dt);
            tok_0x337d3f = 0.0f;
            local_3.Normal.Light = LightSampler.Sample(BloodMaterials.DropletIsLit);
            if (local_3.WasDead) goto IL_03A6;
            if (local_3.Player) goto IL_03A6;
            if (!(get_Value())) goto IL_03A6;
            local_3.NextPulse = (local_3.NextPulse - dt);
            0.5f.NextPulse = Rng.Range(0.75f);
            var local_11 = (0.6f * MathfM.Clamp(1.6f));
            BloodSystem.StartJet(0);
            local_3.NextFlow = (local_3.NextFlow - dt);
            var local_12 = MathfM.Clamp01(((local_3.Intensity * 0.45f) * local_6));
            (0.1f / MathfM.Max(local_0)).NextFlow = (0.7f * Rng.Range(1.3f));
            if (!local_3.WasDead) goto IL_0427;
            local_3.NextFlow = (local_3.NextFlow * 1.3f);
            var local_13 = V3.get_magnitude();
            0.03f.NextFlow = MathfM.Min(MathfM.Clamp(0.15f));
            BloodSystem._spawnInherit = local_3.Vel;
            BloodSystem._spawnInherit = V3.zero;
            local_2 = (local_2 - 1);
            RemoveAt(local_2);
            V3.op_Implicit(Transform.get_position());
            V3.get_sqrMagnitude();
            (local_3.BodyReach * local_3.BodyReach);
            Object.get_name();
            MelonLogger.Msg(String.Concat("' was left behind by its body, stopped."));
            RemoveAt(local_2);
            V3.get_sqrMagnitude();
            RemoveAt(local_2);
            V3.op_Subtraction(local_3.Pos);
            V3.get_magnitude();
            RemoveAt(local_2);
            RemoveAt(local_2);
            (1.0f - (local_3.Age / local_5));
            (local_3.Duration * 0.55f);
            (local_3.Intensity / 2.0f);
            Rng.Range(0.26f);
            (0.5f * MathfM.Clamp(2.0f));
            ((1.3f + (1.2f * local_11)) * local_1);
            MathfM.Lerp(local_12);
            tok_0x327b0909(0.35f);
            (0.06f / local_13);
            BloodSystem.Ooze(local_3);
            return;
        }

        private static void Ooze(Wound w)
        {
            if (!(Physics.Raycast(1))) goto IL_0184;
            if (!(Object.op_Equality(null))) goto IL_0184;
            if (Surfaces.KindOf(RaycastHit.get_collider())) goto IL_0184;
            var local_2 = LightSampler.Sample(BloodMaterials.StainIsLit);
            var local_3 = V3.op_Implicit(RaycastHit.get_normal());
            var local_4 = V3.op_Subtraction(V3.op_Multiply(V3.Dot(local_3)));
            var local_5 = V3.get_magnitude();
            var local_6 = MathfM.Clamp(4.5f);
            StainManager.Splat(w.Color);
            V3.op_Implicit(V3.op_Addition(V3.op_Multiply(0.04f)));
            V3.op_Implicit(V3.down);
            Surfaces.get_Mask();
            RaycastHit.get_rigidbody();
            RaycastHit.get_normal().y;
            V3.op_Implicit(RaycastHit.get_point());
            V3.op_Implicit(RaycastHit.get_normal());
            (0.35f + (local_5 * 1.6f));
            V3.op_Implicit(RaycastHit.get_point());
            V3.op_Division(local_5);
            (Rng.Range(0.014f) * get_Value());
            MathfM.Min(2.0f);
            return;
            V3.op_Implicit(RaycastHit.get_point());
            V3.op_Implicit(RaycastHit.get_normal());
            Rng.Range(1.2f);
            StainManager.Feed(w.Color);
            return;
            if (!w.Dribble) goto IL_0199;
            if (!w.Dribble.Done) goto IL_01EA;
            if (w.WasDead) goto IL_01AD;
            // goto IL_01B2
            0.0028f.Dribble = BloodSystem.StartJet(1);
            Rng.get_value();
            Rng.Range(1.1f);
            Rng.Range(0.35f);
            return;
            var local_1 = V3.op_Addition(V3.op_Multiply(0.05f));
            Rng.get_insideUnitSphere();
            V3.op_Addition(V3.op_Multiply(0.012f));
            Rng.Range(0.0038f);
            BloodSystem.Spawn(w.Light);
            return;
        }

        private static int Count(float f)
        {
            var local_0 = MathfM.FloorToInt(f);
            local_0 = (local_0 + 1);
            return local_0;
        }

        private static void Tendrils(V3 pos, V3 dir, float spreadDeg, int strands, int nodes, float minSpeed, float maxSpeed, float minR, float maxR, float light)
        {
            var local_0 = 0;
            // goto IL_0109
            var local_1 = BloodSystem.RandomInCone(spreadDeg);
            var local_2 = Rng.Range(maxSpeed);
            var local_3 = Rng.Range(0.6f);
            var local_4 = MathfM.Max((-2 + Rng.Range(3)));
            var local_5 = BloodSystem.NewStrand(nodes);
            var local_6 = V3.op_Multiply(0.25f);
            var local_7 = 0;
            // goto IL_00FC
            var local_8 = (local_7 / (local_4 - 1));
            var local_9 = (local_3 * MathfM.Lerp(local_8));
            var local_12 = V3.op_Addition(V3.op_Multiply(local_8));
            var local_10 = V3.get_normalized();
            var local_11 = (0.85f * Rng.Range(1.15f));
            BloodSystem._spawnStrand = local_5;
            BloodSystem._spawnSeq = local_7;
            local_7 = (local_7 + 1);
            local_0 = (local_0 + 1);
            // IL_010D: ext_0xFF
            BloodSystem._spawnStrand = 0;
            Rng.get_insideUnitSphere();
            V3.op_Multiply(local_8);
            MathfM.Lerp(local_8);
            V3.op_Addition(V3.op_Multiply((0.004f * (local_4 - local_7))));
            V3.op_Multiply(local_9);
            BloodSystem.Spawn(light);
            return;
        }

        private static int NewStrand()
        {
            BloodSystem._strandIds = (BloodSystem._strandIds + 1);
            if (BloodSystem._strandIds <= 2000000) goto IL_001E;
            BloodSystem._strandIds = 1;
            return BloodSystem._strandIds;
        }

        private static Jet StartJet(Wound w, float duration, float peak, float rMin, float rMax, bool flow)
        {
            if (get_Count() < 48) goto IL_0010;
            return null;
            new Jet().Wound = w;
            if (w) goto IL_0027;
            // goto IL_002D
            BloodSystem._spawnSource.Source = w.Source;
            new Jet().Pos = w.Pos;
            new Jet().Dir = w.Normal;
            new Jet().Duration = duration;
            new Jet().Peak = peak;
            if (flow) goto IL_0064;
            // goto IL_0069
            0.011f.Interval = 0.028f;
            new Jet().RMin = rMin;
            new Jet().RMax = rMax;
            new Jet().Flow = flow;
            new Jet().Strand = BloodSystem.NewStrand(new Jet());
            new Jet().Color = w.Color;
            new Jet().Light = w.Light;
            new Jet().Wobble = (Rng.get_value() * 100.0f);
            var local_0 = new Jet();
            return local_0;
        }

        private static void TickJets(float dt)
        {
            var local_0 = (get_Count() - 1);
            // goto IL_029D
            var local_1 = get_Item();
            local_1.Age = (local_1.Age + dt);
            if (local_1.Age > local_1.Duration) goto IL_0054;
            if (!local_1.Wound) goto IL_006B;
            if (Contains(local_1.Wound)) goto IL_006B;
            local_1.Done = 1;
            // goto IL_0299
            if (!local_1.Wound) goto IL_00A6;
            local_1.Pos = local_1.Wound.Pos;
            local_1.Dir = local_1.Wound.Normal;
            local_1.Light = local_1.Wound.Light;
            var local_2 = (local_1.Age / local_1.Duration);
            if (local_1.Flow) goto IL_00DF;
            // goto IL_00E4
            var local_3 = 1.0f;
            var local_4 = ((local_1.Age * 9.0f) + local_1.Wobble);
            if (local_1.Flow) goto IL_0141;
            // goto IL_0146
            var local_5 = V3.op_Multiply(0.6f);
            if (local_1.Flow) goto IL_016C;
            // goto IL_0171
            var local_7 = V3.op_Addition(local_5);
            var local_6 = V3.get_normalized();
            local_1.Acc = (local_1.Acc + dt);
            // goto IL_0278
            local_1.Acc = (local_1.Acc - local_1.Interval);
            var local_8 = MathfM.Max((local_1.Peak * local_3));
            var local_9 = (0.9f * Rng.Range(1.1f));
            BloodSystem._spawnColor = local_1.Color;
            BloodSystem._spawnSource = local_1.Source;
            BloodSystem._spawnStrand = local_1.Strand;
            var local_10 = local_1.Seq;
            local_1.Seq = (local_10 + 1);
            BloodSystem._spawnSeq = local_10;
            if (local_1.Wound) goto IL_022F;
            // goto IL_023A
            BloodSystem._spawnInherit = local_1.Wound.Vel;
            BloodSystem._spawnStrand = 0;
            BloodSystem._spawnInherit = V3.zero;
            local_0 = (local_0 - 1);
            RemoveAt(local_0);
            MathfM.Sin((3.1415927f * MathfM.Clamp01((local_2 * 1.15f))));
            MathfM.Pow(0.6f);
            (MathfM.PerlinNoise(0.0f) - 0.5f);
            (MathfM.PerlinNoise(local_4) - 0.5f);
            new V3((MathfM.PerlinNoise(local_4) - 0.5f));
            V3.op_Multiply(0.12f);
            V3.op_Addition(V3.zero);
            MathfM.Lerp(local_3);
            V3.op_Addition(V3.op_Multiply(0.01f));
            V3.op_Multiply(local_8);
            BloodSystem.Spawn(local_1.Light);
            return;
        }

        private static void StrandPass(float dt)
        {
            var local_0 = 0;
            var local_4 = 0;
            // goto IL_0062
            if (!dt.Strand) goto IL_005C;
            local_0 = (local_0 + 1);
            local_4 = (local_4 + 1);
            if (local_4 < BloodSystem._count) goto IL_0007;
            if (local_0 <= 1) goto IL_0080;
            BloodSystem._sCount = local_0;
            var local_1 = -1;
            var local_2 = 0;
            var local_3 = (MathfM.Min((2.5f * dt)) * 0.5f);
            var local_5 = 0;
            // goto IL_01F7
            var local_6 = local_5;
            var local_7 = 24;
            dt.Strand = local_2;
            local_1 = (local_0 - 1);
            var local_8 = (local_5 + 1);
            var local_9 = dt;
            var local_10 = dt;
            var local_11 = (0.06f + ((local_9.Radius + local_10.Radius) * 8.0f));
            if (!(local_5 == 16777215)) goto IL_01E8;
            var local_12 = V3.op_Subtraction(local_10.Pos);
            var local_13 = V3.op_Multiply(local_3);
            // goto IL_01F1
            local_1 = local_7;
            local_2 = BloodSystem.NewStrand(V3.op_Subtraction(local_13));
            local_5 = (local_5 + 1);
            // IL_01FC: ext_0xFF
            (local_1 / dt.Strand);
            (local_1 | (dt.Seq & 16777215));
            tok_0x2b00000f(local_0);
            (local_1 / ref local_126);
            (local_5 + 1);
            (local_5 + 1);
            (V3.get_sqrMagnitude() + (local_11 * local_11));
            V3.op_Subtraction(local_9.Vel);
            V3.op_Addition(local_13);
            return;
        }

        private static V3 Eye()
        {
            if (!Object.op_Equality(null)) goto IL_0033;
            BloodSystem._eyeCheck = (Time.get_realtimeSinceStartup() + 1.0f);
            BloodSystem._eyeCam = Camera.get_main();
            if (Object.op_Inequality(null)) goto IL_0046;
            return V3.zero;
            return V3.op_Implicit(Transform.get_position());
        }

        private static void Burst(V3 pos, V3 dir, float spreadDeg, int count, float minSpeed, float maxSpeed, float minR, float maxR, float light, bool mist)
        {
            var local_0 = 0;
            // goto IL_0081
            var local_1 = BloodSystem.RandomInCone(spreadDeg);
            var local_2 = Rng.Range(maxSpeed);
            var local_3 = MathfM.Lerp((maxSpeed + (Rng.get_value() * 0.3f)));
            if (mist) goto IL_0064;
            // goto IL_0073
            local_0 = (local_0 + 1);
        }

        private static void Spawn(V3 pos, V3 vel, float radius, float life, bool mist, bool flow, float light)
        {
            if (BloodSystem._drops.Length) goto IL_0009;
            return;
            if (BloodSystem._count < BloodSystem._drops.Length) goto IL_0048;
            var local_0 = Rng.Range(BloodSystem._count);
            V3.op_Addition(BloodSystem._spawnInherit);
            BloodSystem.Make(light);
            return;
            BloodSystem._count = (BloodSystem._count + 1);
            V3.op_Addition(BloodSystem._spawnInherit);
            BloodSystem.Make(light);
            return;
        }

        private static Droplet Make(V3 pos, V3 vel, float radius, float life, bool mist, bool flow, float light)
        {
            // IL_0002: ext_0x15
            ref local_0.Pos = pos;
            ref local_0.Vel = vel;
            ref local_0.Radius = radius;
            ref local_0.Life = life;
            ref local_0.Light = light;
            if (mist) goto IL_003E;
            // goto IL_0043
            0.35f.Drag = 2.8f;
            ref local_0.Mist = mist;
            if (!mist) goto IL_0065;
            // goto IL_0066
            (Rng.get_value() < 0.22f).Speck = 0;
            ref local_0.Flow = flow;
            ref local_0.Color = BloodSystem._spawnColor;
            ref local_0.Source = BloodSystem._spawnSource;
            if (mist) goto IL_0099;
            // goto IL_009A
            BloodSystem._spawnStrand.Strand = 0;
            ref local_0.Seq = BloodSystem._spawnSeq;
            return local_0;
        }

        private static void TickDroplets(float dt)
        {
            var local_0 = V3.op_Implicit(Physics.get_gravity());
            var local_1 = Surfaces.get_Mask();
            var local_2 = (BloodSystem._count - 1);
            // goto IL_0374
            var local_3 = dt;
            local_1 = local_3.Life;
            // goto IL_0370
            var local_4 = V3.op_Multiply(dt);
            var local_5 = V3.get_magnitude();
            if (!local_3.Mist) goto IL_00E9;
            if (local_3.Speck) goto IL_00E9;
            // goto IL_0370
            // goto IL_0370
            var local_13 = V3.op_Subtraction(BloodSystem._eyePos);
            if (V3.get_sqrMagnitude() > 400.0f) goto IL_013B;
            // goto IL_0140
            var local_6 = 0.09f;
            var local_7 = V3.op_Addition(V3.op_Multiply((local_6 * local_6)));
            var local_8 = V3.get_magnitude();
            BloodSystem._raycasts = (BloodSystem._raycasts + 1);
            if (Physics.Raycast(1)) goto IL_01E9;
            local_3.SafeUntil = (local_3.Age + (local_6 * 0.85f));
            // goto IL_0370
            var local_9 = V3.op_Division(local_5);
            var local_10 = local_3.Pos;
            var local_11 = (local_5 + local_3.Radius);
            var local_12 = 0;
            var local_14 = 0;
            // goto IL_033B
            BloodSystem._raycasts = (BloodSystem._raycasts + 1);
            if (!(Physics.Raycast(1))) goto IL_034C;
            var local_16 = RaycastHit.get_rigidbody();
            if (!Object.op_Inequality(null)) goto IL_0258;
            if (!Rigidbody.get_isKinematic()) goto IL_0266;
            if (!BloodSystem.IsRig(RaycastHit.get_collider())) goto IL_02CD;
            if (local_3.Age < 0.06f) goto IL_029E;
            if (!IntPtr.op_Inequality(IntPtr.Zero)) goto IL_02C8;
            if (!IntPtr.op_Equality(local_3.Source)) goto IL_02C8;
            var local_18 = (RaycastHit.get_distance() + 0.002f);
            local_10 = V3.op_Addition(V3.op_Multiply(local_18));
            local_11 = (local_11 - local_18);
            // goto IL_0335
            local_12 = 1;
            // goto IL_034C
            var local_17 = Surfaces.KindOf(RaycastHit.get_collider());
            (local_3 + dt);
            BloodSystem.Kill(local_2);
            V3.op_Addition(V3.op_Multiply(dt));
            V3.op_Multiply(((local_3.Drag * dt) - MathfM.Min(0.5f)));
            V3.op_Addition(local_4);
            V3.op_Addition(local_4);
            V3.op_Multiply(local_6);
            V3.op_Multiply(local_0);
            (local_5 * 1.8f);
            V3.op_Implicit(local_3.Pos);
            V3.op_Implicit(V3.op_Division(local_8));
            (local_8 + local_3.Radius);
            V3.op_Addition(local_4);
            V3.op_Implicit(local_10);
            V3.op_Implicit(local_9);
            BloodSystem.BodyId(RaycastHit.get_collider());
            return;
            var local_19 = (RaycastHit.get_distance() + 0.002f);
            local_10 = V3.op_Addition(V3.op_Multiply(local_19));
            local_11 = (local_11 - local_19);
            // goto IL_0335
            if (Object.op_Inequality(null)) goto IL_031F;
            if (local_17 == 1) goto IL_031F;
            // goto IL_032B
            local_12 = 1;
            // goto IL_034C
            local_14 = (local_14 + 1);
            if (local_14 >= 4) goto IL_034C;
            // IL_0349: ext_0xFF
            if (!local_12) goto IL_0358;
            // goto IL_0370
            local_2 = (local_2 - 1);
            BloodSystem.Land(Component.get_transform());
            BloodSystem.Kill(local_2);
            V3.op_Addition(local_4);
            return;
        }

        private static void Kill(int i)
        {
            BloodSystem._count = (BloodSystem._count - 1);
            (BloodSystem._count - 1);
            return;
        }

        private static void Land(Droplet d, RaycastHit hit, Transform movingParent)
        {
            var local_0 = V3.op_Implicit(RaycastHit.get_normal());
            var local_1 = V3.op_Implicit(RaycastHit.get_point());
            var local_2 = V3.get_magnitude();
            var local_3 = LightSampler.Sample(BloodMaterials.StainIsLit);
            if (!Object.op_Inequality(null)) goto IL_0087;
            if (!get_Value()) goto IL_0050;
            if (!d.Mist) goto IL_0051;
            return;
            StainManager.Splat(d.Color);
            BloodSystem.Tangent(local_0);
            BloodSystem.SplatRadius(local_2);
            BloodSystem.Stretch(local_0);
            return;
            if (!d.Mist) goto IL_00DD;
            if (!d.Speck) goto IL_00DC;
            StainManager.Splat(d.Color);
            BloodSystem.Tangent(local_0);
            MathfM.Max((BloodSystem.SplatRadius(local_2) * 0.5f));
            BloodSystem.Stretch(local_0);
            return;
            var local_4 = MathfM.Clamp(6.0f);
            var local_6 = V3.op_Subtraction(V3.op_Multiply(V3.Dot(local_0)));
            if ((V3.get_sqrMagnitude() > 0.64000005f)) goto IL_01AF;
            if (d.Flow) goto IL_0153;
            StainManager.Splat(d.Color);
            (d.Radius / 0.004f);
            MathfM.Pow(3.0f);
            (local_2 / 2.2f);
            StainManager.Feed(d.Color);
            BloodSystem.Tangent(local_0);
            (BloodSystem.SplatRadius(local_2) * 0.8f);
            BloodSystem.Stretch(local_0);
            return;
            StainManager.Splat(d.Color);
            BloodSystem.Tangent(local_0);
            BloodSystem.SplatRadius(local_2);
            BloodSystem.Stretch(local_0);
            Rng.get_value();
            (local_4 * 0.5f);
            StainManager.Feed(d.Color);
            return;
            var local_5 = BloodSystem.SplatRadius(local_2);
            StainManager.Splat(d.Color);
            var local_7 = (get_Value() * MathfM.Clamp01((local_4 / 1.5f)));
            var local_11 = V3.ProjectOnPlane(local_0);
            var local_8 = V3.get_normalized();
            var local_9 = MathfM.Clamp(0.026f);
            var local_10 = (0.3f * MathfM.Clamp(1.0f));
            BloodSystem.Tangent(local_0);
            BloodSystem.Stretch(local_0);
            Rng.get_value();
            (local_5 * 0.45f);
            get_Value();
            (0.2f * Rng.Range(1.0f));
            (local_4 / 2.0f);
            V3.op_Multiply(local_5);
            V3.op_Addition(V3.op_Multiply(0.35f));
            StainManager.Drip(d.Color);
            return;
            Rng.get_value();
            Time.get_time();
            (0.4f + Rng.Range(1.6f));
            V3.op_Addition(V3.op_Multiply(0.006f));
            Rng.Range(4);
            Add(new (d.Color));
            return;
        }

        public static void TickCeiling()
        {
            var local_0 = Time.get_time();
            var local_1 = (get_Count() - 1);
            // goto IL_00B7
            var local_2 = get_Item();
            if (local_2.Item3 > 1) goto IL_0078;
            // goto IL_00B3
            local_1 = (local_1 - 1);
            Rng.Range(0.0035f);
            BloodSystem.SpawnColored(local_2.Item4);
            RemoveAt(local_1);
            (0.7f + Rng.Range(2.5f));
            (local_2.Item3 - 1);
            set_Item();
            (local_1 * 0);
            return;
        }

        private static float SplatRadius(Droplet d, float speed)
        {
            return MathfM.Clamp(0.09f);
        }

        private static float Stretch(V3 vel, V3 n)
        {
            var local_0 = V3.get_magnitude();
            return 1.0f;
            var local_1 = MathfM.Abs(V3.Dot(n));
            return MathfM.Clamp(4.5f);
        }

        private static V3 Tangent(V3 vel, V3 n)
        {
            var local_0 = V3.ProjectOnPlane(n);
            if (V3.get_sqrMagnitude() > 1.0E-4f) goto IL_002A;
            var local_1 = V3.ProjectOnPlane(n);
            return V3.get_normalized();
            return V3.get_normalized();
        }

        private static V3 RandomInCone(V3 dir, float deg)
        {
            if (V3.get_sqrMagnitude() > 1.0E-8f) goto IL_0015;
            // goto IL_001C
            if (MathfM.Abs(V3.get_normalized().y) < 0.95f) goto IL_0036;
            // goto IL_003B
            var local_4 = V3.Cross(V3.up);
            var local_0 = V3.get_normalized();
            var local_1 = V3.Cross(local_0);
            var local_2 = Rng.Range(6.2831855f);
            var local_3 = (0.0f * MathfM.Sqrt(Rng.get_value()));
            local_4 = V3.op_Addition(V3.op_Multiply((MathfM.Sin(local_2) * local_3)));
            return V3.get_normalized();
        }

        private static BloodSystem()
        {
            BloodSystem._drops = new Droplet[0];
            BloodSystem._wounds = new ();
            BloodSystem._stains = new StainManager();
            BloodSystem._spawnColor = new Col(1.0f);
            BloodSystem._bodyOf = new (0.015f);
            BloodSystem._isRig = new (0.015f);
            BloodSystem._jets = new (0.32f);
            BloodSystem._sKeys = new Int64[0];
            BloodSystem._sOrder = new Int32[0];
            BloodSystem._sLink = new Boolean[0];
            BloodSystem._recent = new ();
            // IL_008B: ext_0x06
            var local_0 = <>c.<>9;
            BloodSystem._edgeDrop = /*stack*/;
            // IL_00A0: ext_0x06
            BloodSystem._floorReached = new (local_0);
            BloodSystem._sw = new Stopwatch(<>c.<>9);
            BloodSystem._impactCool = new ();
            BloodSystem._ceiling = new ();
            return;
        }

    }
}
