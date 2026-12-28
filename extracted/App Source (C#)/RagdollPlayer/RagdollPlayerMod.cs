// ByteLab .NET CIL -> C# Decompiler
// Assembly   : RagdollPlayer (1.3.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace RagdollPlayer
{
    public class RagdollPlayerMod : MelonMod
    {
        public const string Version;
        private const float DoubleTapTimer;
        private static MelonPreferences_Category <MelonPrefCategory>k__BackingField;
        private static MelonPreferences_Entry`1<bool> <MelonPrefEnabled>k__BackingField;
        private static MelonPreferences_Entry`1<RagdollBinding> <MelonPrefBinding>k__BackingField;
        private static MelonPreferences_Entry`1<RagdollHand> <MelonPrefHand>k__BackingField;
        private static MelonPreferences_Entry`1<RagdollMode> <MelonPrefMode>k__BackingField;
        private static bool <IsEnabled>k__BackingField;
        private static RagdollBinding <Binding>k__BackingField;
        private static RagdollHand <Hand>k__BackingField;
        private static RagdollMode <Mode>k__BackingField;
        private static Page <MainPage>k__BackingField;
        private static BoolElement <EnabledElement>k__BackingField;
        private static EnumElement <BindingElement>k__BackingField;
        private static EnumElement <HandElement>k__BackingField;
        private static EnumElement <ModeElement>k__BackingField;
        private static float _lastTimeInput;
        private static bool _ragdollNextButton;
        private static bool _preferencesSetup;
        private static FootstepSFX> _footsteps;

        public static MelonPreferences_Category get_MelonPrefCategory()
        {
            return RagdollPlayerMod.<MelonPrefCategory>k__BackingField;
        }

        private static void set_MelonPrefCategory(MelonPreferences_Category value)
        {
            RagdollPlayerMod.<MelonPrefCategory>k__BackingField = value;
            return;
        }

        public static MelonPreferences_Entry`1<bool> get_MelonPrefEnabled()
        {
            return RagdollPlayerMod.<MelonPrefEnabled>k__BackingField;
        }

        private static void set_MelonPrefEnabled(MelonPreferences_Entry`1<bool> value)
        {
            RagdollPlayerMod.<MelonPrefEnabled>k__BackingField = value;
            return;
        }

        public static MelonPreferences_Entry`1<RagdollBinding> get_MelonPrefBinding()
        {
            return RagdollPlayerMod.<MelonPrefBinding>k__BackingField;
        }

        private static void set_MelonPrefBinding(MelonPreferences_Entry`1<RagdollBinding> value)
        {
            RagdollPlayerMod.<MelonPrefBinding>k__BackingField = value;
            return;
        }

        public static MelonPreferences_Entry`1<RagdollHand> get_MelonPrefHand()
        {
            return RagdollPlayerMod.<MelonPrefHand>k__BackingField;
        }

        private static void set_MelonPrefHand(MelonPreferences_Entry`1<RagdollHand> value)
        {
            RagdollPlayerMod.<MelonPrefHand>k__BackingField = value;
            return;
        }

        public static MelonPreferences_Entry`1<RagdollMode> get_MelonPrefMode()
        {
            return RagdollPlayerMod.<MelonPrefMode>k__BackingField;
        }

        private static void set_MelonPrefMode(MelonPreferences_Entry`1<RagdollMode> value)
        {
            RagdollPlayerMod.<MelonPrefMode>k__BackingField = value;
            return;
        }

        public static bool get_IsEnabled()
        {
            return RagdollPlayerMod.<IsEnabled>k__BackingField;
        }

        private static void set_IsEnabled(bool value)
        {
            RagdollPlayerMod.<IsEnabled>k__BackingField = value;
            return;
        }

        public static RagdollBinding get_Binding()
        {
            return RagdollPlayerMod.<Binding>k__BackingField;
        }

        private static void set_Binding(RagdollBinding value)
        {
            RagdollPlayerMod.<Binding>k__BackingField = value;
            return;
        }

        public static RagdollHand get_Hand()
        {
            return RagdollPlayerMod.<Hand>k__BackingField;
        }

        private static void set_Hand(RagdollHand value)
        {
            RagdollPlayerMod.<Hand>k__BackingField = value;
            return;
        }

        public static RagdollMode get_Mode()
        {
            return RagdollPlayerMod.<Mode>k__BackingField;
        }

        private static void set_Mode(RagdollMode value)
        {
            RagdollPlayerMod.<Mode>k__BackingField = value;
            return;
        }

        public static Page get_MainPage()
        {
            return RagdollPlayerMod.<MainPage>k__BackingField;
        }

        private static void set_MainPage(Page value)
        {
            RagdollPlayerMod.<MainPage>k__BackingField = value;
            return;
        }

        public static BoolElement get_EnabledElement()
        {
            return RagdollPlayerMod.<EnabledElement>k__BackingField;
        }

        private static void set_EnabledElement(BoolElement value)
        {
            RagdollPlayerMod.<EnabledElement>k__BackingField = value;
            return;
        }

        public static EnumElement get_BindingElement()
        {
            return RagdollPlayerMod.<BindingElement>k__BackingField;
        }

        private static void set_BindingElement(EnumElement value)
        {
            RagdollPlayerMod.<BindingElement>k__BackingField = value;
            return;
        }

        public static EnumElement get_HandElement()
        {
            return RagdollPlayerMod.<HandElement>k__BackingField;
        }

        private static void set_HandElement(EnumElement value)
        {
            RagdollPlayerMod.<HandElement>k__BackingField = value;
            return;
        }

        public static EnumElement get_ModeElement()
        {
            return RagdollPlayerMod.<ModeElement>k__BackingField;
        }

        private static void set_ModeElement(EnumElement value)
        {
            RagdollPlayerMod.<ModeElement>k__BackingField = value;
            return;
        }

        public override void OnInitializeMelon()
        {
            // IL_0001: ext_0x06
            var local_0 = 1929773056;
            RagdollPlayerMod.SetupBoneMenu(RagdollPlayerMod.SetupMelonPrefs(Hooking.add_OnLevelLoaded(this)));
            return;
        }

        public static bool DisableFootstep(FootstepSFX sfx)
        {
            if (RagdollPlayerMod.get_IsEnabled()) goto IL_0009;
            return 0;
            if (Contains(sfx)) goto IL_0018;
            return 0;
            var local_0 = Player.get_PhysicsRig();
            if (!Object.op_Equality(null)) goto IL_0029;
            return 0;
            if (PhysTorso.get_shutdown()) goto IL_0040;
            return (PhysicsRig.get_ballLocoEnabled() == 0);
            return 1;
        }

        private void OnLevelLoaded(LevelInfo info)
        {
            RagdollPlayerMod._footsteps = new ();
            var local_0 = Locomotion.get_footsteps();
            Add(Footstep.get_stepSfx());
            Add(Footstep.get_stepSfx());
            return;
        }

        public static void SetupMelonPrefs()
        {
            RagdollPlayerMod._preferencesSetup = 1;
            RagdollPlayerMod.get_MelonPrefCategory();
            RagdollPlayerMod.get_MelonPrefCategory();
            RagdollPlayerMod.get_MelonPrefCategory();
            RagdollPlayerMod.get_MelonPrefCategory();
            RagdollPlayerMod.set_Mode();
            return;
        }

        public static void SetupBoneMenu()
        {
            // IL_0030: ext_0x06
            // IL_005F: ext_0x06
            // IL_008E: ext_0x06
            // IL_00BD: ext_0x06
            Page.get_Root();
            Color.get_green();
            RagdollPlayerMod.get_MainPage();
            RagdollPlayerMod.get_IsEnabled();
            RagdollPlayerMod.get_MainPage();
            RagdollPlayerMod.get_Binding();
            RagdollPlayerMod.get_MainPage();
            RagdollPlayerMod.get_Mode();
            RagdollPlayerMod.get_MainPage();
            RagdollPlayerMod.get_Hand();
            RagdollPlayerMod.set_HandElement();
            return;
        }

        private static void OnSetEnabled(bool value)
        {
            RagdollPlayerMod.get_MelonPrefEnabled();
            RagdollPlayerMod.get_MelonPrefCategory();
            MelonPreferences_Category.SaveToFile(0);
            return;
        }

        private static void OnSetBinding(Enum value)
        {
            var local_0 = value;
            RagdollPlayerMod.get_MelonPrefBinding();
            RagdollPlayerMod.get_MelonPrefCategory();
            MelonPreferences_Category.SaveToFile(0);
            return;
        }

        private static void OnSetHand(Enum value)
        {
            var local_0 = value;
            RagdollPlayerMod.get_MelonPrefHand();
            RagdollPlayerMod.get_MelonPrefCategory();
            MelonPreferences_Category.SaveToFile(0);
            return;
        }

        private static void OnSetMode(Enum value)
        {
            var local_0 = value;
            RagdollPlayerMod.get_MelonPrefMode();
            RagdollPlayerMod.get_MelonPrefCategory();
            MelonPreferences_Category.SaveToFile(0);
            return;
        }

        public override void OnPreferencesLoaded()
        {
            if (RagdollPlayerMod._preferencesSetup) goto IL_0008;
            return;
            EnumElement.set_Value();
            return;
        }

        public override void OnUpdate()
        {
            if (RagdollPlayerMod.get_IsEnabled()) goto IL_0008;
            return;
            var local_0 = Player.get_RigManager();
            if (!Object.op_Implicit(local_0)) goto IL_006E;
            if (Object.op_Implicit(RigManager.get_activeSeat())) goto IL_006E;
            if (PopUpMenuView.get_m_IsCursorShown()) goto IL_006E;
            if (!RagdollPlayerMod.GetInput(RagdollPlayerMod.GetController())) goto IL_006E;
            var local_1 = Player.get_PhysicsRig();
            if (PhysTorso.get_shutdown()) goto IL_005E;
            // goto IL_005F
            if (1) goto IL_0068;
            (PhysicsRig.get_ballLocoEnabled() == 0);
            RagdollPlayerMod.RagdollRig(local_0);
            return;
            RagdollPlayerMod.UnragdollRig(local_0);
            return;
        }

        public static void RagdollRig(RigManager rig)
        {
            var local_0 = RigManager.get_physicsRig();
            if (RagdollPlayerMod.get_Mode()) goto IL_0014;
            local_0 = 5.825464E-39f;
            PhysicsRig.ShutdownRig(local_0);
            RagdollPlayerMod.get_Mode();
            PhysicsRig.PhysicalLegs(local_0);
            PhysLimb.ShutdownLimb(PhysicsRig.get_legLf());
            PhysLimb.ShutdownLimb(PhysicsRig.get_legRt());
            return;
        }

        public static void UnragdollRig(RigManager rig)
        {
            var local_0 = GameObject.get_transform();
            var local_1 = GameObject.get_transform();
            var local_2 = Component.get_transform();
            var local_3 = Transform.get_position();
            var local_4 = Transform.get_rotation();
            RigManager.get_physicsRig();
            PhysicsRig.UnRagdollRig(PhysicsRig.TurnOnRig(RigManager.get_physicsRig()));
            Transform.SetPositionAndRotation(local_4);
            Transform.SetPositionAndRotation(local_4);
            return;
        }

        private static BaseController GetController()
        {
            var local_0 = Player.get_LeftController();
            // goto IL_0016
            local_0 = Player.get_RightController();
            return local_0;
        }

        private static bool GetInput(BaseController controller)
        {
            var local_2 = RagdollPlayerMod.get_Binding();
            if (!local_2) goto IL_000D;
            if (local_2 == 1) goto IL_0024;
            RagdollPlayerMod._lastTimeInput = 0.0f;
            RagdollPlayerMod._ragdollNextButton = 0;
            return BaseController.GetThumbStickDown(controller);
            var local_0 = BaseController.GetBButtonDown(controller);
            var local_1 = Time.get_realtimeSinceStartup();
            if (!local_0) goto IL_005D;
            if (!RagdollPlayerMod._ragdollNextButton) goto IL_005D;
            return 1;
            RagdollPlayerMod._ragdollNextButton = 0;
            RagdollPlayerMod._lastTimeInput = 0.0f;
            // goto IL_008C
            if (!local_0) goto IL_006E;
            RagdollPlayerMod._lastTimeInput = local_1;
            RagdollPlayerMod._ragdollNextButton = 1;
            // goto IL_008C
            RagdollPlayerMod._ragdollNextButton = 0;
            RagdollPlayerMod._lastTimeInput = 0.0f;
            return 0;
        }

        public RagdollPlayerMod()
        {
            MelonMod(this);
            return;
        }

        private static RagdollPlayerMod()
        {
            RagdollPlayerMod._preferencesSetup = 0;
            RagdollPlayerMod._footsteps = new ();
            return;
        }

    }
}
