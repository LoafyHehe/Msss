// ByteLab .NET CIL -> C# Decompiler
// Assembly   : MadnessBlood (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BetterBlood.Patches
{
    internal static class ImpactBridge
    {
        private static float _lastError;
        private static readonly Dictionary`2<IntPtr, bool> _surface;
        private static readonly SubBehaviourHealth>> _npc;

        public static bool FastEnough(Collision c, float threshold)
        {
            if (!c) goto IL_001B;
            if (!get_Value()) goto IL_001B;
            if (get_Value()) goto IL_001D;
            return 0;
            var local_0 = V3.op_Implicit(Collision.get_relativeVelocity());
            return ((V3.get_sqrMagnitude() < (threshold * threshold)) == 0);
        }

        public static bool Organic(PuppetMaster pm, SubBehaviourHealth health)
        {
            if (!TryGetValue(ref local_0)) goto IL_0042;
            if (!local_0.Item2) goto IL_0033;
            if (!IntPtr.op_Inequality(IntPtr.Zero)) goto IL_0042;
            return local_0.Item1;
            var local_1 = 1;
            var local_2 = PuppetMaster.get_behaviours();
            if (!local_2) goto IL_009D;
            var local_3 = 0;
            // goto IL_0094
            if (get_Item()) goto IL_0063;
            get_Item();
            // goto IL_0068
            var local_4 = tok_0x2b000022(null);
            if (Object.op_Equality(null)) goto IL_0090;
            if (!BehaviourBaseNav.get_health()) goto IL_0090;
            local_1 = SubBehaviourHealth.get_isOrganic();
            // goto IL_009D
            local_3 = (local_3 + 1);
            if (local_3 < get_Length()) goto IL_0055;
            if (get_Count() <= 256) goto IL_00BD;
            return local_1;
        }

        private static bool IsSurface(Collider c)
        {
            var local_0 = Il2CppObjectBase.get_Pointer();
            if (!TryGetValue(ref local_1)) goto IL_0018;
            return local_1;
            var local_1 = 0;
            if (!Object.op_Equality(null)) goto IL_0054;
            if (Collider.get_isTrigger()) goto IL_0054;
            if (Surfaces.KindOf(c)) goto IL_0054;
            if (!Object.op_Equality(null)) goto IL_0054;
            // goto IL_0055
            local_1 = 0;
            if (get_Count() <= 4096) goto IL_0076;
            return local_1;
        }

        public static void Handle(Collision c, Component part, bool player, Func`1<bool> alive, Health rigHealth, float threshold, RigManager rig, bool legs)
        {
            var local_0 = Collision.get_collider();
            if (Object.op_Equality(null)) goto IL_0018;
            if (ImpactBridge.IsSurface(local_0)) goto IL_0019;
            return;
            if (Collision.get_contactCount() >= 1) goto IL_0023;
            return;
            var local_1 = Collision.GetContact(0);
            var local_2 = V3.op_Implicit(ContactPoint.get_point());
            var local_3 = V3.op_Implicit(ContactPoint.get_normal());
            var local_4 = ContactPoint.get_thisCollider();
            V3.get_sqrMagnitude();
            return;
            local_3 = V3.get_normalized();
            local_3 = V3.op_UnaryNegation(local_3);
            if (!Collider.Raycast(0.25f)) goto IL_00F1;
            var local_8 = V3.op_Implicit(RaycastHit.get_normal());
            local_2 = V3.op_Implicit(RaycastHit.get_point());
            local_3 = local_8;
            var local_6 = MathfM.Abs(V3.Dot(local_3));
            V3.op_Implicit(Transform.get_position());
            V3.op_Subtraction(local_2);
            V3.Dot(local_3);
            V3.op_Implicit(V3.op_Addition(V3.op_Multiply(0.1f)));
            new Ray(V3.op_Implicit(V3.op_UnaryNegation(local_3)));
            V3.Dot(local_3);
            V3.op_Implicit(Collision.get_relativeVelocity());
            return;
            if (!Object.op_Inequality(null)) goto IL_0133;
            local_2 = 0.5f;
            if (!ImpactBridge.Upright(legs)) goto IL_0133;
            return;
            var local_7 = V3.zero;
            if (Object.op_Inequality(null)) goto IL_0147;
            // goto IL_014E
            var local_9 = Collider.get_attachedRigidbody();
            if (!Object.op_Inequality(null)) goto IL_0168;
            local_7 = V3.op_Implicit(Rigidbody.get_velocity());
            Component.get_transform();
            Col.op_Implicit(BloodColors.For(rigHealth));
            BloodSystem.BodyId(local_4);
            BloodSystem.OnImpact(player);
            return;
        }

        private static bool Upright(RigManager rig, bool legs)
        {
            var local_0 = RigManager.get_physicsRig();
            if (!Object.op_Equality(null)) goto IL_0012;
            return 0;
            var local_1 = Rig.get_m_pelvis();
            var local_2 = Rig.get_m_chest();
            var local_3 = Rig.get_m_head();
            if (Object.op_Equality(null)) goto IL_0042;
            if (Object.op_Equality(null)) goto IL_0042;
            if (!Object.op_Equality(null)) goto IL_0044;
            return 0;
            var local_4 = V3.op_Implicit(Transform.get_position());
            var local_5 = V3.op_Implicit(Vector3.op_Subtraction(V3.op_Implicit(local_4)));
            var local_6 = V3.op_Implicit(Transform.get_position());
            if (V3.get_sqrMagnitude() < 1.0E-6f) goto IL_0095;
            return 0;
            if (legs) goto IL_00AD;
            // goto IL_00B2
            return (0.7f > 0.35f);
        }

        public static void Error(Exception e)
        {
            (Time.get_realtimeSinceStartup() - ImpactBridge._lastError);
            return;
            ImpactBridge._lastError = Time.get_realtimeSinceStartup();
            MelonLogger.Warning(String.Concat(Exception.get_Message()));
            return;
        }

        private static ImpactBridge()
        {
            ImpactBridge._surface = new ();
            ImpactBridge._npc = new ();
            return;
        }

    }
}
