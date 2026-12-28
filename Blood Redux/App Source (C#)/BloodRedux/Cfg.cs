// ByteLab .NET CIL -> C# Decompiler
// Assembly   : BloodRedux (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BloodRedux
{
    internal static class Cfg
    {
        public static readonly string[] PresetNames;
        private static readonly Def[] _defs;
        private static readonly float[] _v;
        private static readonly MelonPreferences_Entry`1<float>[] _e;
        private static MelonPreferences_Category _cat;
        private static bool _dirty;
        private static float _saveAt;
        public static int Ver;
        private static Action Changed;

        public static void add_Changed(Action value)
        {
            var local_0 = Cfg.Changed;
            var local_1 = local_0;
            var local_2 = (Action)Delegate.Combine(value);
            local_0 = tok_0x2b000001(local_1);
            return;
        }

        public static void remove_Changed(Action value)
        {
            var local_0 = Cfg.Changed;
            var local_1 = local_0;
            var local_2 = (Action)Delegate.Remove(value);
            local_0 = tok_0x2b000001(local_1);
            return;
        }

        private static void Pre(P id, string key, string label, K kind, float min, float max, float step, float perf, float redux, float fun, Type et)
        {
            var local_0 = new Def();
            local_0.Id = id;
            local_0.Key = key;
            local_0.Label = label;
            local_0.Kind = kind;
            local_0.Min = min;
            local_0.Max = max;
            local_0.Step = step;
            local_0.Perf = perf;
            local_0.Redux = redux;
            local_0.Fun = fun;
            local_0.Default = redux;
            local_0.InPreset = 1;
            local_0.EnumType = et;
            return;
        }

        private static void Fix(P id, string key, string label, K kind, float min, float max, float step, float def)
        {
            var local_0 = new Def();
            local_0.Id = id;
            local_0.Key = key;
            local_0.Label = label;
            local_0.Kind = kind;
            local_0.Min = min;
            local_0.Max = max;
            local_0.Step = step;
            local_0.Default = def;
            local_0.InPreset = 0;
            return;
        }

        public static void Init()
        {
            Cfg._cat = MelonPreferences.CreateCategory("BloodRedux");
            var local_0 = 0;
            // goto IL_069D
            var local_1 = local_0;
        }

        public static Def Of(P id)
        {
            return id;
        }

        public static float F(P id)
        {
            return id;
        }

        public static bool B(P id)
        {
            return (id > 0.5f);
        }

        public static int I(P id)
        {
            return Mathf.RoundToInt(id);
        }

        private static float Clean(Def d, float v)
        {
            if (d.Kind) goto IL_001C;
            if (v > 0.5f) goto IL_0016;
            return 0.0f;
            return 1.0f;
            return (Mathf.Round((Mathf.Clamp(d.Max) * 10000.0f)) / 10000.0f);
        }

        public static void Set(P id, float v)
        {
            Cfg.Clean(v);
            Mathf.Abs((id - v));
            return;
            Cfg.Ver = (Cfg.Ver + 1);
            Cfg._dirty = 1;
            Cfg._saveAt = (Time.get_realtimeSinceStartup() + 1.5f);
            return;
        }

        public static void ApplyPreset(int idx)
        {
            var local_0 = 0;
            // goto IL_002A
            var local_1 = local_0;
            if (!local_1.InPreset) goto IL_0026;
            local_0 = (local_0 + 1);
            if (local_0 < 35) goto IL_0004;
            if (!Cfg.Changed) goto IL_0040;
            Cfg.Set(Def.Preset(idx));
            Action.Invoke(Cfg.Changed);
            return;
        }

        public static void ResetAll()
        {
            var local_0 = 0;
            // goto IL_0025
            local_0 = (local_0 + 1);
            if (local_0 < 35) goto IL_0004;
            if (!Cfg.Changed) goto IL_003B;
            Cfg.Set(local_0.Default);
            Action.Invoke(Cfg.Changed);
            return;
        }

        public static string DetectPreset()
        {
            var local_0 = 0;
            // goto IL_0053
            var local_1 = 1;
            var local_2 = 0;
            // goto IL_003B
            var local_3 = local_2;
            if (!local_3.InPreset) goto IL_0037;
            local_1 = 0;
            local_2 = (local_2 + 1);
            if (((local_2 < 35) & local_1)) goto IL_000A;
            if (!local_1) goto IL_004F;
            return local_0;
            local_0 = (local_0 + 1);
            if (local_0 < 3) goto IL_0004;
            return "Custom";
        }

        public static void Tick(float now)
        {
            if (!Cfg._dirty) goto IL_001A;
            var local_1 = Cfg._saveAt;
            Cfg._dirty = 0;
            MelonPreferences.Save(now);
            return;
        }

        private static Cfg()
        {
            Cfg.PresetNames = "Fun";
            Cfg._defs = new Def[35];
            Cfg._v = new Single[35];
            Cfg._e = new tok_0x1b000005[35];
            return;
        }

    }
}
