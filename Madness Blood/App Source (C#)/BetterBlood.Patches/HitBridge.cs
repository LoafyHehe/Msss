// ByteLab .NET CIL -> C# Decompiler
// Assembly   : MadnessBlood (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BetterBlood.Patches
{
    internal static class HitBridge
    {
        private static float _lastError;
        private static IntPtr _localRig;
        private static float _localRigAt;
        private static readonly Dictionary`2<IntPtr, float> _receiverHit;
        private static readonly PlayerDamageReceiver[]>> _parts;

        public static bool IsLocalRig(RigManager rm)
        {
            if (!Object.op_Equality(null)) goto IL_000B;
            return 0;
            var local_0 = Time.get_realtimeSinceStartup();
            if ((local_0 - HitBridge._localRigAt) > 2.0f) goto IL_0030;
            if (!IntPtr.op_Equality(IntPtr.Zero)) goto IL_0079;
            HitBridge._localRigAt = local_0;
            var local_1 = Camera.get_main();
            if (Object.op_Inequality(null)) goto IL_0048;
            // goto IL_004E
            var local_2 = tok_0x2b000008(local_1);
            if (Object.op_Inequality(null)) goto IL_005F;
            // goto IL_0065
            HitBridge._localRig = Il2CppObjectBase.get_Pointer();
            var local_3 = IntPtr.Zero;
            HitBridge._localRig = IntPtr.Zero;
            return IntPtr.op_Equality(HitBridge._localRig);
        }

        public static void MarkReceiver(Health h)
        {
            if (!Object.op_Equality(null)) goto IL_000A;
            return;
            if (get_Count() <= 256) goto IL_0025;
            Clear(HitBridge._receiverHit);
            set_Item();
            return;
        }

        public static bool ReceiverHandled(Health h)
        {
            if (!Object.op_Inequality(null)) goto IL_002C;
            if (!TryGetValue(ref local_0)) goto IL_002C;
            return ((Time.get_time() - local_0) < 0.5f);
            return 0;
        }

        private static Component FindPart(Health h, Vector3 p, Nullable`1<BodyPart> want)
        {
            var local_0 = Health.get__rigManager();
            if (!Object.op_Equality(null)) goto IL_0017;
            var local_2 = h;
            var local_1 = Time.get_realtimeSinceStartup();
            var local_3 = 0;
            // goto IL_017B
            if (local_3 == 1) goto IL_004C;
            if (!TryGetValue(ref local_4)) goto IL_004C;
            // goto IL_0067
            var local_8 = new PlayerDamageReceiver[get_Length()];
            var local_9 = 0;
            // goto IL_007C
            local_9 = (local_9 + 1);
            if (local_9 < get_Length()) goto IL_0068;
            if (get_Count() <= 64) goto IL_009F;
            var local_4 = new (local_8);
            var local_5 = null;
            var local_6 = 3.4028235E38f;
            var local_10 = local_4.Item2;
            var local_11 = 0;
            // goto IL_015D
            var local_12 = local_11;
            if (Object.op_Equality(null)) goto IL_0157;
            if (!GameObject.get_activeInHierarchy()) goto IL_0157;
            if (Vector3.op_Equality(Vector3.get_zero())) goto IL_011F;
            var local_14 = Vector3.op_Subtraction(p);
            // goto IL_0124
            var local_13 = 1.0f;
            if (!get_HasValue()) goto IL_0149;
            if (PlayerDamageReceiver.get_bodyPart() == get_Value()) goto IL_0149;
            local_13 = (local_13 + 1000000.0f);
            local_6 = local_13;
            local_5 = local_12;
            local_11 = (local_11 + 1);
            if (!Object.op_Inequality(null)) goto IL_0177;
            local_2 = local_5;
            if (local_10.Length >= local_5) goto IL_0181;
            local_3 = (local_11 + 1);
            // IL_017F: ext_0xFF
            if (Object.op_Inequality(null)) goto IL_0193;
            // goto IL_019E
            local_2 = Rig.get_m_chest();
            local_2 = null;
            return local_2;
        }

        public static void Send(Attack attack, Func`1<bool> alive, bool player, bool head, Health rigHealth, float damage, Component part, Nullable`1<BodyPart> bodyPart, bool partWins)
        {
            var local_0 = null;
            local_0 = Attack.get_collider();
            var local_1 = null;
            if (!Object.op_Equality(null)) goto IL_003E;
            if (!Object.op_Equality(null)) goto IL_003E;
            if (!Object.op_Inequality(null)) goto IL_003E;
            if (!Object.op_Inequality(null)) goto IL_0074;
            local_1 = Component.get_transform();
            if (!(Object.op_Equality(null) | partWins)) goto IL_0074;
            if (tok_0x2b000020(part)) goto IL_006E;
            tok_0x2b000020(part);
            local_0 = tok_0x2b000021(part);
            var local_2 = Attack.get_origin();
            if (!Vector3.op_Equality(Vector3.get_zero())) goto IL_00A0;
            if (!Object.op_Inequality(null)) goto IL_00A0;
            var local_3 = Collider.get_bounds();
            local_2 = Bounds.get_center();
            if (!Vector3.op_Equality(Vector3.get_zero())) goto IL_00B2;
            if (player) goto IL_00BB;
            if (head) goto IL_00F3;
            if (!Object.op_Inequality(null)) goto IL_00F3;
            var local_4 = String.ToLowerInvariant(Object.get_name());
            if (String.Contains("head")) goto IL_00F0;
            // goto IL_00F1
            // IL_00F5: ext_0x15
            ref local_5.Anchor = local_1;
            ref local_5.Point = V3.op_Implicit(local_2);
            ref local_5.Normal = V3.op_Implicit(Attack.get_normal());
            ref local_5.Direction = V3.op_Implicit(Attack.get_direction());
            if (damage >= 0.0f) goto IL_0147;
            // goto IL_0149
            Attack.get_damage().Damage = damage;
            ref local_5.Type = Attack.get_attackType();
            ref local_5.Collider = local_0;
            ref local_5.Alive = alive;
            ref local_5.Player = player;
            ref local_5.Head = head;
            local_0.Color = Col.op_Implicit(BloodColors.For(rigHealth));
            var local_6 = BloodSystem.OnHit(local_5);
            local_0 = 42280;
            HitBridge._lastError = 5.0f;
            Attack.get_origin();
            HitBridge.FindPart(bodyPart);
            VanillaBlood.Record(local_2);
            String.Contains("skull");
            (Time.get_realtimeSinceStartup() - HitBridge._lastError);
            MelonLogger.Warning(String.Concat(Exception.get_Message()));
            return;
        }

        private static HitBridge()
        {
            HitBridge._localRigAt = -10.0f;
            HitBridge._receiverHit = new ();
            HitBridge._parts = new ();
            return;
        }

    }
}
