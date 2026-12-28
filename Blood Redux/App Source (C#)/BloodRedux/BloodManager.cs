// ByteLab .NET CIL -> C# Decompiler
// Assembly   : BloodRedux (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BloodRedux
{
    internal static class BloodManager
    {
        private static float _readyAt;
        private static bool _inited;
        private static bool _wasOn;
        private static int _cfgVer;
        private static int _lastCap;
        private static int _lastCell;
        public static Vector3, float, float, bool> NetSend;
        private static readonly List`1<Recent> _recent;
        private static int _remoteLog;

        public static void OnLevelLoaded()
        {
            BloodManager._readyAt = (Time.get_realtimeSinceStartup() + 1.5f);
            return;
        }

        public static void OnLevelUnloaded()
        {
            BloodManager._readyAt = 3.4028235E38f;
            BloodManager.ClearAll();
            return;
        }

        public static void ClearAll()
        {
            var local_0 = 2;
            ColCache.Clear(Runs.Clear(Pools.Clear(Wounds.Clear(Decals.Clear(Drops.Clear())))));
            Clear(BloodManager._recent);
            MelonLogger.Warning(String.Concat(Exception.get_Message()));
            return;
        }

        private static int CellPx()
        {
            var local_0 = Settings.get_Res();
            if (!local_0) goto IL_000F;
            if (local_0 == 1) goto IL_0012;
            // goto IL_0018
            return 96;
            return 128;
            return 192;
        }

        private static bool EnsureInit()
        {
            if (!BloodManager._inited) goto IL_0009;
            return 1;
            if (Decals.Init()) goto IL_0012;
            return 0;
            BloodManager._inited = 1;
            return 1;
        }

        private static void Reconfigure()
        {
            var local_0 = Perf.get_ParticleCap();
            if (local_0 == BloodManager._lastCap) goto IL_001D;
            if (Drops.Init(local_0)) goto IL_0017;
            return;
            BloodManager._lastCap = local_0;
            var local_1 = BloodManager.CellPx();
            if (local_1 == BloodManager._lastCell) goto IL_0041;
            BloodManager._lastCell = local_1;
            BloodManager._cfgVer = Settings.get_Ver();
            Atlas.Rebuild(local_1);
            return;
        }

        public static void Tick()
        {
            if (Settings.get_Enabled()) goto IL_001A;
            if (!BloodManager._wasOn) goto IL_0019;
            BloodManager._wasOn = 0;
            BloodManager.ClearAll();
            return;
            BloodManager._wasOn = 1;
            var local_0 = Time.get_realtimeSinceStartup();
            return;
            if (BloodManager.EnsureInit()) goto IL_0037;
            return;
            if (/*stack*/ == Settings.get_Ver()) goto IL_0048;
            U.EyeOk = U.Eye(Atlas.Pump(local_0));
            if (U.EyeOk) goto IL_006A;
            BloodManager.Reconfigure();
            return;
            var local_1 = Stopwatch.GetTimestamp();
            var local_2 = Mathf.Clamp(0.05f);
            Time.get_deltaTime();
            Drops.Update(U.EyePos);
            Wounds.Tick(local_2);
            Runs.Tick(local_0);
            Pools.Tick(local_0);
            (((Stopwatch.GetTimestamp(Decals.Tick(local_0)) - local_1) * 1000.0) / Stopwatch.Frequency);
            Perf.Record(local_0);
            return;
        }

        private static bool IsDuplicate(Vector3 p, float now, int sender)
        {
            var local_1 = (get_Count() - 1);
            // goto IL_008C
            var local_2 = get_Item();
            var local_3 = 1.0f;
            // goto IL_0088
            if (local_2.Used) goto IL_0088;
            if (local_2.Sender == sender) goto IL_0088;
            local_3 = Vector3.op_Subtraction(p);
            if (Vector3.get_sqrMagnitude() > 0.16f) goto IL_0088;
            if ((now - local_2.T) > 0.6f) goto IL_0088;
            ref local_2.Used = 1;
            return 1;
            local_1 = (local_1 - 1);
            // IL_0095: ext_0x15
            ref local_0.Pos = p;
            ref local_0.T = now;
            ref local_0.Sender = sender;
            if (get_Count() <= 64) goto IL_00D7;
            return 0;
        }

        private static void Net(Vector3 p, Vector3 n, Vector3 d, float dmg, float tf, bool player)
        {
            var local_0 = BloodManager.NetSend;
            if (!local_0) goto IL_0019;
            if (!Settings.get_NetSync()) goto IL_0019;
            if (Cfg.B(30)) goto IL_001A;
            return;
            var local_1 = 2;
            Invoke(player);
            MelonLogger.Warning(String.Concat(Exception.get_Message()));
            return;
        }

        private static bool Prep(Vector3 p, Vector3 n, Vector3 d)
        {
            if (Vector3.get_sqrMagnitude() < 0.01f) goto IL_008C;
            var local_0 = Vector3.op_Subtraction(U.EyePos);
            // goto IL_003F
            if (!U.EyeOk) goto IL_00C0;
            local_0 = Vector3.op_Subtraction(U.EyePos);
            return 0;
            return 1;
        }

        public static void OnHit(Collider col, Vector3 origin, Vector3 normal, Vector3 dir, float dmg, string type)
        {
            var local_0 = Time.get_realtimeSinceStartup();
            return;
            if (BloodManager.EnsureInit()) goto IL_0017;
            return;
            var local_1 = ColCache.Get(col);
            if (!local_1.Player) goto IL_0027;
            return;
            var local_2 = origin;
            var local_5 = U.Read("bounds");
            if (!(local_5 as Bounds)) goto IL_006D;
            var local_7 = local_5;
            var local_6 = Bounds.ClosestPoint(local_2);
            var local_8 = Vector3.op_Subtraction(local_2);
            local_2 = local_6;
            var local_3 = dir;
            var local_4 = normal;
            if (BloodManager.Prep(ref local_3)) goto IL_0085;
            Vector3.get_sqrMagnitude();
            return;
            // IL_008C: ext_0x15
            ref local_9.Pos = local_2;
            ref local_9.T = local_0;
            ref local_9.Sender = -1;
            Add(local_9);
            Wounds.OnHit(local_0);
            Wounds.TypeFactor(type);
            BloodManager.Net(0);
            return;
        }

        public static void OnPlayerHit(Transform bone, bool local, Vector3 origin, Vector3 normal, Vector3 dir, float dmg, string type)
        {
            if (Settings.get_PlayerBlood()) goto IL_0008;
            return;
            var local_0 = Time.get_realtimeSinceStartup();
            return;
            if (BloodManager.EnsureInit()) goto IL_001F;
            return;
            var local_1 = origin;
            var local_4 = Vector3.op_Subtraction(Transform.get_position());
            local_1 = Transform.get_position();
            var local_2 = dir;
            var local_3 = normal;
            if (BloodManager.Prep(ref local_2)) goto IL_0057;
            Vector3.get_sqrMagnitude();
            return;
            // IL_005E: ext_0x15
            ref local_5.Pos = local_1;
            ref local_5.T = local_0;
            ref local_5.Sender = -1;
            Add(local_5);
            Wounds.OnPlayerHit(local_0);
            Wounds.TypeFactor(type);
            BloodManager.Net(1);
            return;
        }

        public static void OnRemoteHit(Vector3 origin, Vector3 normal, Vector3 dir, float dmg, float tf, bool player, int sender)
        {
            if (!Settings.get_Enabled()) goto IL_0017;
            if (!Settings.get_NetSync()) goto IL_0017;
            if (Cfg.B(31)) goto IL_0018;
            return;
            if (!player) goto IL_0024;
            if (Settings.get_PlayerBlood()) goto IL_0024;
            return;
            var local_0 = Time.get_realtimeSinceStartup();
            return;
            if (BloodManager.EnsureInit()) goto IL_003B;
            return;
            var local_1 = origin;
            var local_2 = dir;
            var local_3 = normal;
            if (BloodManager.Prep(ref local_2)) goto IL_004F;
            return;
            if (!BloodManager.IsDuplicate(sender)) goto IL_005B;
            return;
            if (BloodManager._remoteLog >= 5) goto IL_00BE;
            BloodManager._remoteLog = (BloodManager._remoteLog + 1);
            var local_4 = local_1;
            // IL_00A8: ext_0x16
            Int32.ToString(local_0);
            Int32.ToString(local_0);
            " (player=";
            " (player=";
            Boolean.ToString(dmg);
            Boolean.ToString(dmg);
            MelonLogger.Msg(String.Concat(Object.ToString(1)));
            Wounds.OnRemoteHit(local_0);
            return;
        }

        private static BloodManager()
        {
            BloodManager._readyAt = 3.4028235E38f;
            BloodManager._wasOn = 1;
            BloodManager._cfgVer = -1;
            BloodManager._lastCap = -1;
            BloodManager._lastCell = -1;
            BloodManager._recent = new ();
            return;
        }

    }
}
