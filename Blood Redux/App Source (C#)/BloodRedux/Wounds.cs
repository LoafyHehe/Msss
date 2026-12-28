// ByteLab .NET CIL -> C# Decompiler
// Assembly   : BloodRedux (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BloodRedux
{
    internal static class Wounds
    {
        private static readonly Npc> _npcs;
        private static readonly Wound> _w;
        private static readonly List`1<long> _rm;
        private static int _hitLog;

        public static void Clear()
        {
            Clear(Wounds._npcs);
            Clear(Wounds._w);
            return;
        }

        public static float SampleSize()
        {
            var local_0 = U.R();
            var local_1 = (0.0019f + (((0.0058f * local_0) * local_0) * local_0));
            local_1 = U.R(0.013f);
            return (local_1 * Cfg.F(14));
        }

        public static Vector3 Cone(Vector3 axis, float halfDeg)
        {
            var local_0 = Mathf.Lerp(Mathf.Sqrt(U.R(1.0f)));
            var local_1 = Mathf.Sqrt(Mathf.Max((1.0f - (local_0 * local_0))));
            var local_2 = U.R(6.2831855f);
            if (Mathf.Abs(axis.y) < 0.9f) goto IL_0064;
            // goto IL_0069
            var local_5 = Vector3.Cross(Vector3.get_up());
            var local_3 = Vector3.get_normalized();
            var local_4 = Vector3.Cross(local_3);
            return Vector3.op_Addition(Vector3.op_Multiply(local_1));
        }

        public static float Speed(float median, float sigma)
        {
            return Mathf.Clamp(15.0f);
        }

        public static float TypeFactor(string type)
        {
            if (!String.IsNullOrEmpty(type)) goto IL_000E;
            return 0.7f;
            var local_0 = String.ToLowerInvariant(type);
            if (String.Contains("pierc")) goto IL_0049;
            if (String.Contains("fire")) goto IL_0049;
            if (String.Contains("bullet")) goto IL_0049;
            if (!String.Contains("ballis")) goto IL_004F;
            return 1.0f;
            if (!String.Contains("blunt")) goto IL_0062;
            return 0.35f;
            if (!String.Contains("none")) goto IL_0075;
            return 0.25f;
            if (String.Contains("slash")) goto IL_008E;
            String.Contains("cut");
            return 0.7f;
        }

        public static float DamageFactor(float dmg, float tf)
        {
            return (Mathf.Clamp(1.6f) * tf);
        }

        private static Npc GetNpc(PuppetMaster pm)
        {
            if (Object.op_Inequality(null)) goto IL_001B;
            // goto IL_0026
            var local_0 = Transform.get_parent();
            var local_1 = IntPtr.op_Explicit(Il2CppObjectBase.get_Pointer());
            if (!TryGetValue(ref local_2)) goto IL_0044;
            return local_2;
            var local_2 = new Npc(local_1);
            local_2.Key = local_1;
            local_2.Root = local_0;
            local_2.Pm = pm;
            local_2.Mode = 0;
            return local_2;
        }

        private static Npc GetActor(Transform root, int mode)
        {
            var local_0 = IntPtr.op_Explicit(Il2CppObjectBase.get_Pointer());
            if (!TryGetValue(ref local_1)) goto IL_001D;
            return local_1;
            var local_1 = new Npc(local_0);
            local_1.Key = local_0;
            local_1.Root = root;
            local_1.Mode = mode;
            return local_1;
        }

        private static float LodAt(Vector3 p)
        {
            if (U.EyeOk) goto IL_000E;
            // goto IL_0021
            var local_1 = Vector3.op_Subtraction(U.EyePos);
            var local_0 = Vector3.get_magnitude();
            return Mathf.Clamp(1.0f);
        }

        public static void OnHit(Collider col, ColInfo ci, Vector3 p, Vector3 n, Vector3 dir, float dmg, string type, float now)
        {
            var local_0 = tok_0x2b000004(col);
            if (!Object.op_Equality(null)) goto IL_0011;
            return;
            var local_1 = Wounds.GetNpc(local_0);
            var local_2 = Wounds.TypeFactor(type);
            var local_3 = Wounds.DamageFactor(local_2);
            local_1.LastHit = now;
            var local_4 = U.R(0.95f);
            Wounds._hitLog = (Wounds._hitLog + 1);
            if (U.EyeOk) goto IL_0067;
            // goto IL_007B
            var local_6 = Vector3.op_Subtraction(U.EyePos);
            var local_5 = Vector3.get_magnitude();
            Object.get_name();
            Object.get_name();
            Single.ToString("0.###");
            Single.ToString("0.###");
            Single.ToString("0.0");
            Single.ToString("0.0");
            MelonLogger.Msg(String.Concat(Single.ToString("0.00")));
            Wounds.LodAt(p);
            Wounds.Spray(1.0f);
            Component.get_transform();
            U.BodyOf(col);
            Wounds.AddWound(now);
            return;
        }

        public static void OnPlayerHit(Transform bone, bool local, Vector3 p, Vector3 n, Vector3 dir, float dmg, string type, float now)
        {
            if (local) goto IL_0011;
            // goto IL_0026
            if (U.PlayerRoot(Wounds.GetActor(2))) goto IL_0020;
            U.PlayerRoot(Wounds.GetActor(2));
            var local_0 = Wounds.GetActor(1);
            var local_1 = Wounds.TypeFactor(type);
            var local_2 = Wounds.DamageFactor(local_1);
            local_0.LastHit = now;
            var local_3 = U.R(0.95f);
            if (local) goto IL_0067;
            // goto IL_006E
            var local_4 = tok_0x2b000012(bone);
            Transform.get_root();
            Transform.get_root();
            Wounds.LodAt(p);
            Wounds.Spray(Cfg.F(33));
            Wounds.AddWound(now);
            return;
        }

        public static void OnRemoteHit(Vector3 p, Vector3 n, Vector3 dir, float dmg, float tf, float now)
        {
            var local_0 = Wounds.DamageFactor(tf);
            var local_1 = U.R(0.95f);
            var local_2 = Physics.OverlapSphere(0.3f);
            var local_3 = null;
            var local_4 = 9.0f;
            var local_5 = 0;
            // goto IL_009E
            var local_6 = get_Item();
            if (Object.op_Equality(null)) goto IL_0098;
            if (!ColCache.Get(local_6).Npc) goto IL_0098;
            var local_8 = Vector3.op_Subtraction(p);
            var local_7 = Vector3.get_sqrMagnitude();
            local_4 = local_7;
            local_3 = local_6;
            local_5 = (local_5 + 1);
            if (local_5 < get_Length()) goto IL_004C;
            if (!Object.op_Inequality(null)) goto IL_0101;
            var local_9 = tok_0x2b000004(local_3);
            if (Object.op_Inequality(null)) goto IL_00D6;
            // goto IL_00DD
            var local_10 = Wounds.GetNpc(local_9);
            local_10.LastHit = now;
            var local_11 = 4;
            Wounds.LodAt(p);
            Wounds.Spray(Cfg.F(34));
            Transform.get_position();
            Transform.get_root();
            Wounds.GetActor(2);
            Component.get_transform();
            U.BodyOf(local_3);
            Wounds.AddWound(now);
            MelonLogger.Warning(String.Concat(Exception.get_Message()));
            return;
        }

        private static void Emit(Vector3 pos, Vector3 vel, float oxy, int gen)
        {
            var local_0 = Wounds.SampleSize();
            var local_1 = (0.9f * U.R(1.0f));
            Mathf.Lerp(Mathf.Clamp01(((local_0 - 0.002f) / 0.006f)));
            Vector3.op_Multiply(Cfg.F(10));
            (3.5f * Cfg.F(13));
            Drops.Spawn(U.R(1.05f));
            return;
        }

        private static void Spray(Vector3 p, Vector3 n, Vector3 dir, float f, float oxy, float lod, float tf, float scale)
        {
            var local_0 = ((Perf.get_Spawn() * lod) * scale);
            var local_1 = Cfg.F(11);
            var local_2 = Mathf.RoundToInt((1.0f * Mathf.Lerp(tf)));
            var local_3 = Mathf.RoundToInt((((36.0f + (52.0f * f)) * local_0) * tf));
            var local_6 = Vector3.op_Addition(Vector3.op_Multiply(0.35f));
            var local_4 = Vector3.get_normalized();
            var local_7 = 0;
            // goto IL_00EF
            if (U.R(n) < 0.25f) goto IL_00A0;
            // goto IL_00AF
            var local_8 = Wounds.Speed(0.4f);
            local_7 = (local_7 + 1);
            if (local_7 < local_2) goto IL_0083;
            var local_5 = Vector3.op_Addition(Vector3.op_Multiply(0.15f));
            var local_9 = 0;
            // goto IL_0168
            if (U.R(dir) < 0.4f) goto IL_0129;
            // goto IL_0138
            var local_10 = Wounds.Speed(0.4f);
            local_9 = (local_9 + 1);
            if (local_9 < local_3) goto IL_010C;
            ((14.0f + (20.0f * f)) * local_0);
            Vector3.op_UnaryNegation(dir);
            Vector3.op_Multiply(0.65f);
            Wounds.Speed(0.55f);
            Vector3.op_Addition(Vector3.op_Multiply(0.012f));
            Wounds.Cone(Mathf.Min((42.0f * local_1)));
            Vector3.op_Multiply(local_8);
            Wounds.Emit(0);
            Wounds.Speed(0.5f);
            Wounds.Cone(Mathf.Min((26.0f * local_1)));
            Vector3.op_Multiply(local_10);
            Wounds.Emit(0);
            return;
        }

        private static void AddWound(Transform bone, Rigidbody rb, Npc npc, Vector3 p, Vector3 n, float f, float oxy, float now)
        {
            var local_0 = 0;
            var local_1 = -1;
            var local_4 = 0;
            // goto IL_002E
            local_1 = npc;
            local_0 = (local_0 + 1);
            if (local_1 >= 0) goto IL_0028;
            local_1 = local_4;
            local_4 = (local_4 + 1);
            if (local_4 < get_Count()) goto IL_0009;
            if (local_0 < 5) goto IL_004F;
            if (local_1 < 0) goto IL_004F;
            if (RemoveAt(local_1) < Perf.get_MaxWounds()) goto IL_006B;
            var local_2 = new Wound(RemoveAt(0));
            local_2.N = npc;
            local_2.Bone = bone;
            local_2.Rb = rb;
            n.Local = Transform.InverseTransformPoint(Vector3.op_Addition(Vector3.op_Multiply(0.004f)));
            bone.LocalN = Transform.InverseTransformDirection(n);
            local_2.Born = now;
            local_2.Oxy = oxy;
            Perf.get_Spawn().Rate = ((0.4f * Mathf.Clamp(1.5f)) * Cfg.F(2));
            5.0f.Tau = (U.R(9.0f) * Cfg.F(3));
            now.NextDrip = (0.15f + U.R(0.5f));
            var local_3 = String.ToLowerInvariant(Object.get_name());
            if (String.Contains("head")) goto IL_016B;
            if (String.Contains("neck")) goto IL_016B;
            if (String.Contains("jaw")) goto IL_016B;
            // goto IL_016C
            String.Contains("skull").Head = 1;
            if (String.Contains("chest")) goto IL_0199;
            if (String.Contains("spine")) goto IL_0199;
            // goto IL_019A
            String.Contains("torso").Chest = 1;
            get_Item().N;
            Add(local_2);
            return;
        }

        public static void Tick(float now, float dt)
        {
            var local_0 = GetEnumerator(Wounds._npcs);
            // goto IL_0094
            var local_1 = get_Current();
            var local_2 = get_Value();
            if (now < local_2.NextPoll) goto IL_0094;
            local_2.NextPoll = (now + 0.25f);
            if (!Npc.get_Gone()) goto IL_0068;
            // goto IL_0094
            var local_3 = Npc.CheckDead(local_2);
            if (!local_3) goto IL_008A;
            if (local_2.Dead) goto IL_008A;
            local_2.Dead = 1;
            local_2.DeadAt = now;
            // goto IL_0094
            if (local_3) goto IL_0094;
            local_2.Dead = 0;
            if (MoveNext(ref local_0)) goto IL_0027;
            // IL_00A1: ext_0x16
            var local_4 = 0;
            // goto IL_00CF
            Remove(get_Item());
            local_4 = (local_4 + 1);
            if (local_4 < get_Count()) goto IL_00B2;
            var local_5 = (get_Count() - 1);
            // goto IL_0241
            var local_6 = get_Item();
            if (Object.op_Equality(null)) goto IL_0146;
            if (Npc.get_Gone()) goto IL_0146;
            if (!GameObject.get_activeInHierarchy()) goto IL_0146;
            if (GameObject.get_activeInHierarchy()) goto IL_0157;
            // goto IL_023B
            if (!local_6.N.Dead) goto IL_0176;
            if (local_6.DeadApplied) goto IL_0176;
            var local_7 = (now - local_6.Born);
            var local_8 = (local_6.Rate * Mathf.Exp((local_7 / local_6.Tau)));
            // goto IL_023B
            0.15f.NextDrip = (Mathf.Clamp(6.0f) + (0.6f * U.R(1.4f)));
            get_Count();
            Clear(Wounds._rm);
            Add(get_Key());
            IDisposable.Dispose(5);
            RemoveAt(local_5);
            Wounds.OnDeath(now);
            RemoveAt(local_5);
            Wounds.Drip(local_6);
            (0.1f / Mathf.Max(local_8));
            return;
            570557969.NextPulse = (null + U.R(0.95f));
            local_5 = (local_5 - 1);
            // IL_0246: ext_0xFF
            Wounds.Pulse(now);
            return;
        }

        private static void OnDeath(Wound w, float now)
        {
            w.DeadApplied = 1;
            22.0f.Tau = (U.R(42.0f) * Cfg.F(3));
            w.Rate.Rate = (Mathf.Max(2.2f) * 1.15f);
            w.Born = (now - 0.5f);
            if (w.Head) goto IL_007E;
            if (w.Chest) goto IL_0077;
            // goto IL_0083
            // goto IL_0083
            var local_0 = (0.6f * Cfg.F(4));
            now.SpurtEnd = (1.4f + U.R(2.6f));
            w.NextPulse = now;
            0.7f.Pw = U.R(1.0f);
            (now - w.N.LastHit);
            U.R(0.3f);
            return;
        }

        private static void Drip(Wound w)
        {
            var local_0 = Transform.TransformDirection(w.LocalN);
            var local_1 = U.Vel(w.Rb);
            local_1 = Vector3.op_Multiply(8.0f);
            var local_2 = (U.R(0.0068f) * Cfg.F(14));
            var local_3 = Vector3.op_Addition(new Vector3(U.R(0.08f)));
            var local_4 = (local_2 / 0.0055f);
            var local_5 = (((1.2E-6f * local_4) * local_4) * local_4);
            Transform.TransformPoint(w.Local);
            Vector3.get_sqrMagnitude();
            Vector3.get_normalized();
            Vector3.op_Multiply(0.7f);
            Vector3.op_Addition(Vector3.op_Multiply(U.R(0.25f)));
            U.R(0.08f);
            Vector3.op_Addition(Vector3.op_Multiply(0.01f));
            (4.0f * Cfg.F(13));
            U.R(1.0f);
            Drops.Spawn(U.R(1.05f));
            return;
        }

        private static void Pulse(Wound w, float now)
        {
            var local_0 = Transform.TransformPoint(w.Local);
            var local_1 = Transform.TransformDirection(w.LocalN);
            var local_2 = Mathf.Clamp01(((w.SpurtEnd - now) / 2.0f));
            var local_3 = (w.Pw * (0.4f + (0.6f * local_2)));
            var local_4 = Mathf.RoundToInt(((16.0f * Perf.get_Spawn()) * local_3));
            var local_6 = Vector3.op_Addition(Vector3.op_Multiply(0.12f));
            var local_5 = Vector3.get_normalized();
            var local_7 = 0;
            // goto IL_0151
            var local_8 = Wounds.Cone(13.0f);
            var local_9 = (U.R(3.4f) * (0.55f + (0.45f * local_3)));
            var local_10 = ((Wounds.SampleSize(1.3f) * 0.85f) + 0.0012f);
            local_7 = (local_7 + 1);
            if (!(local_4)) goto IL_2B00015A;
        }

        private static Wounds()
        {
            Wounds._npcs = new ();
            Wounds._w = new ();
            Wounds._rm = new ();
            return;
        }

    }
}
