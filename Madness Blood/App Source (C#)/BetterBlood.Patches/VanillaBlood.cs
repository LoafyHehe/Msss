// ByteLab .NET CIL -> C# Decompiler
// Assembly   : MadnessBlood (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BetterBlood.Patches
{
    internal static class VanillaBlood
    {
        private static readonly HitMark[] _hits;
        private static int _next;
        private static readonly Dictionary`2<IntPtr, bool> _isBody;
        private static readonly HashSet`1<IntPtr> _hidden;
        private static readonly Dictionary`2<IntPtr, IntPtr> _spawnerPoolee;
        private static readonly HashSet`1<string> _logged;
        private static float _lastError;

        public static bool get_Active()
        {
            if (!get_Value()) goto IL_0017;
            return get_Value();
            return 0;
        }

        public static void OnSceneChanged()
        {
            var local_0 = 0;
            // goto IL_0037
            // IL_002D: ext_0x15
            local_0 = (local_0 + 1);
            if (local_0 < VanillaBlood._hits.Length) goto IL_0022;
            Clear(VanillaBlood._isBody);
            Clear(VanillaBlood._hidden);
            Clear(VanillaBlood._spawnerPoolee);
            return;
        }

        public static void Record(Vector3 p)
        {
            // IL_000C: ext_0x15
            ref local_0.P = V3.op_Implicit(p);
            p.T = Time.get_time();
            VanillaBlood._next = ((VanillaBlood._next + 1) % VanillaBlood._hits.Length);
            return;
        }

        public static bool NearRecentHit(V3 p, float window, float radius)
        {
            var local_0 = Time.get_time();
            var local_1 = (radius * radius);
            var local_2 = 0;
            // goto IL_0061
            if (p.T <= 0.0f) goto IL_005D;
            if ((local_2 - p.T) > window) goto IL_005D;
            var local_3 = V3.op_Subtraction(p);
            return 1;
            local_2 = (local_2 + 1);
            if (local_2 < VanillaBlood._hits.Length) goto IL_000E;
            return 0;
        }

        public static bool IsBody(Collider c)
        {
            if (!Object.op_Equality(null)) goto IL_000B;
            return 0;
            var local_0 = Il2CppObjectBase.get_Pointer();
            if (!TryGetValue(ref local_1)) goto IL_0023;
            return local_1;
            if (Object.op_Inequality(null)) goto IL_003F;
            // goto IL_0040
            var local_1 = 1;
            if (get_Count() <= 4096) goto IL_005C;
            return local_1;
        }

        public static void OnPooleeSpawn(Poolee p)
        {
            if (!Object.op_Equality(null)) goto IL_000A;
            return;
            var local_0 = Il2CppObjectBase.get_Pointer();
            var local_1 = Contains(local_0);
            if (!VanillaBlood.get_Active()) goto IL_004D;
            if (!VanillaBlood.NearRecentHit(0.75f)) goto IL_004D;
            // goto IL_004E
            var local_2 = 0;
            V3.op_Implicit(Transform.get_position());
            VanillaBlood.LooksLikeBloodEffect(p);
            return;
            var local_3 = GetEnumerator(tok_0x2b000023(1));
            // goto IL_0072
            if (IEnumerator.MoveNext(local_3)) goto IL_0063;
            local_0 = Renderer.set_enabled();
            if (!local_3) goto IL_0085;
            if (!local_2) goto IL_00C7;
            Add(local_0);
            var local_4 = Object.get_name();
            if (!Add(local_4)) goto IL_00D3;
            get_Current();
            IDisposable.Dispose(local_3);
            MelonLogger.Msg(String.Concat("'."));
            return;
            Remove(local_0);
            return;
        }

        private static bool LooksLikeBloodEffect(Poolee p)
        {
            if (!Object.op_Inequality(null)) goto IL_0011;
            return 1;
            var local_0 = String.ToLowerInvariant(Object.get_name());
            if (String.Contains("blood")) goto IL_0056;
            if (String.Contains("gore")) goto IL_0056;
            if (String.Contains("splat")) goto IL_0056;
            if (!String.Contains("flesh")) goto IL_0058;
            return 1;
            if (!String.Contains("impact")) goto IL_0082;
            if (!Object.op_Inequality(null)) goto IL_0082;
            return Object.op_Equality(null);
            return 0;
        }

        public static bool BlockSplatter(ParticleImpactSpawn s)
        {
            if (!VanillaBlood.get_Active()) goto IL_0010;
            if (!Object.op_Equality(null)) goto IL_0012;
            return 0;
            var local_0 = Il2CppObjectBase.get_Pointer();
            if (TryGetValue(ref local_1)) goto IL_0052;
            var local_2 = tok_0x2b00001b(s);
            if (Object.op_Inequality(null)) goto IL_003F;
            // goto IL_0045
            var local_1 = Il2CppObjectBase.get_Pointer();
            if (!IntPtr.op_Inequality(IntPtr.Zero)) goto IL_006B;
            return Contains(local_1);
            return VanillaBlood.NearRecentHit(0.75f);
        }

        public static void Error(string where, Exception e)
        {
            (Time.get_realtimeSinceStartup() - VanillaBlood._lastError);
            return;
            VanillaBlood._lastError = Time.get_realtimeSinceStartup();
            "MadnessBlood: vanilla blood hook (";
            MelonLogger.Warning(String.Concat(Exception.get_Message()));
            return;
        }

        private static VanillaBlood()
        {
            VanillaBlood._hits = new HitMark[32];
            VanillaBlood._isBody = new ();
            VanillaBlood._hidden = new ();
            VanillaBlood._spawnerPoolee = new ();
            VanillaBlood._logged = new ();
            return;
        }

    }
}
