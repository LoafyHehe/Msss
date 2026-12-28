// ByteLab .NET CIL -> C# Decompiler
// Assembly   : BloodRedux (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BloodRedux
{
    internal static class U
    {
        private static uint _s;
        private static float[] _nt;
        private const BindingFlags BF;
        private static readonly MemberInfo> _mc;
        private static PropertyInfo _velP;
        private static bool _velInit;
        private static Camera _cam;
        private static float _camNext;
        public static Vector3 EyePos;
        public static bool EyeOk;
        private static int _mask;

        public static float R()
        {
            U._s = (U._s ^ 13);
            U._s = (U._s ^ 17);
            U._s = (U._s ^ 5);
            return ((U._s & 16777215) / 1.6777216E7f);
        }

        public static float R(float a, float b)
        {
            return (/*stack*/ + (a * U.R((b - a))));
        }

        public static float Gauss()
        {
            return (((/*stack*/ + U.R((/*stack*/ + U.R((/*stack*/ + U.R(U.R())))))) - 2.0f) * 1.7320508f);
        }

        public static float Sm(float a, float b, float x)
        {
            var local_0 = (b - a);
            if (x < a) goto IL_001B;
            return 1.0f;
            return 0.0f;
            var local_1 = Mathf.Clamp01(((x - a) / local_0));
            return ((local_1 * local_1) * (3.0f - (2.0f * local_1)));
        }

        public static float Hash(int x, int y, int seed)
        {
            return ((((((((x * 374761393) + (y * 668265263)) + (seed * 1274126177)) ^ 13) * 1274126177) ^ 16) & 16777215) / 1.6777216E7f);
        }

        private static void InitNt()
        {
            var local_0 = new Single[65536];
            var local_1 = 0;
            // goto IL_0027
            local_1 = (local_1 + 1);
            if (local_1 < 65536) goto IL_000F;
            U._nt = local_0;
            (local_1 & 255);
            U.Hash(77);
            return;
        }

        public static float VNoise(float x, float y, int seed)
        {
            if (U._nt) goto IL_000C;
            var local_0 = Mathf.FloorToInt(x);
            var local_1 = Mathf.FloorToInt(y);
            var local_2 = (x - local_0);
            var local_3 = (y - local_1);
            local_2 = ((local_2 * local_2) * (3.0f - (2.0f * local_2)));
            local_3 = ((local_3 * local_3) * (3.0f - (2.0f * local_3)));
            var local_4 = (seed * 37);
            var local_5 = (seed * 91);
            var local_6 = ((local_0 + local_4) & 255);
            var local_7 = (((local_0 + local_4) + 1) & 255);
            var local_8 = 8;
            var local_9 = 8;
            var local_10 = (local_8 + local_7);
            var local_11 = (local_9 + local_6);
            var local_12 = (local_9 + local_7);
            return Mathf.Lerp(local_3);
        }

        public static float Fbm(float x, float y, int seed, int oct)
        {
            var local_0 = 0.0f;
            var local_1 = 0.5f;
            var local_2 = 0.0f;
            var local_3 = 0;
            // goto IL_004A
            local_0 = (x + (y * U.VNoise((seed + (local_3 * 17)))));
            local_2 = (local_2 + local_1);
            local_1 = (local_1 * 0.5f);
            local_3 = (local_3 + 1);
            if (local_3 < oct) goto IL_0016;
            return (local_0 / local_2);
        }

        private static byte B(float x)
        {
            var local_0 = ((x * 255.0f) + 0.5f);
            if (local_0 >= 0) goto IL_0017;
            local_0 = 0;
            // goto IL_0025
            if (local_0 <= 255) goto IL_0025;
            local_0 = 255;
            return local_0;
        }

        public static Color32 To32(float r, float g, float b, float a)
        {
            return new Color32(U.B(a));
        }

        private static MemberInfo Find(Type t, string name)
        {
            var local_0 = String.Concat(name);
            if (!TryGetValue(ref local_1)) goto IL_0023;
            return local_1;
            var local_1 = null;
            var local_2 = Type.GetProperties(52);
            var local_3 = 0;
            // goto IL_005A
            var local_4 = local_3;
            if (PropertyInfo.GetIndexParameters(local_4).Length) goto IL_0056;
            if (!String.Equals(5)) goto IL_0056;
            local_1 = local_4;
            // goto IL_0060
            local_3 = (local_3 + 1);
            if (local_3 < local_2.Length) goto IL_0032;
            if (!MemberInfo.op_Equality(null)) goto IL_009D;
            var local_5 = Type.GetFields(52);
            local_3 = 0;
            // goto IL_0096
            var local_6 = local_3;
            if (!String.Equals(5)) goto IL_0092;
            local_1 = local_6;
            // goto IL_009D
            local_3 = (local_3 + 1);
            if (local_3 < local_5.Length) goto IL_0077;
            return local_1;
        }

        public static object Read(object o, string name)
        {
            if (o) goto IL_0005;
            return null;
            var local_0 = U.Find(name);
            var local_1 = (local_0 as PropertyInfo);
            if (!PropertyInfo.op_Inequality(null)) goto IL_002E;
            var local_3 = PropertyInfo.GetValue(null);
            if (!FieldInfo.op_Inequality(null)) goto IL_0048;
            local_3 = FieldInfo.GetValue(o);
            return null;
            return local_3;
        }

        public static bool ReadBool(object o, string name, bool def)
        {
            var local_0 = U.Read(name);
            if (local_0) goto IL_000D;
            return def;
            var local_1 = Convert.ToBoolean(local_0);
            local_1 = def;
            return local_1;
        }

        public static float ReadFloat(object o, string name, float def)
        {
            var local_0 = U.Read(name);
            if (local_0) goto IL_000D;
            return def;
            var local_1 = Convert.ToSingle(local_0);
            local_1 = def;
            return local_1;
        }

        public static Vector3 ReadV3(object o, string name, Vector3 def)
        {
            var local_0 = U.Read(name);
            if (!(local_0 as Vector3)) goto IL_0017;
            return local_0;
            return def;
        }

        public static Vector3 Vel(Rigidbody rb)
        {
            if (!Object.op_Equality(null)) goto IL_000F;
            return Vector3.get_zero();
            if (U._velInit) goto IL_004E;
            U._velInit = 1;
            if (Type.GetProperty("velocity")) goto IL_0049;
            Type.GetProperty("velocity");
            U._velP = Type.GetProperty("linearVelocity");
            if (!PropertyInfo.op_Inequality(null)) goto IL_006F;
            var local_0 = PropertyInfo.GetValue(null);
            var local_1 = rb;
            return Vector3.get_zero();
            return local_0;
        }

        public static Rigidbody BodyOf(Collider col)
        {
            return (U.Read("attachedRigidbody") as Rigidbody);
        }

        public static Camera Cam()
        {
            if (!Object.op_Inequality(null)) goto IL_0013;
            return U._cam;
            var local_0 = Time.get_realtimeSinceStartup();
            return null;
            U._camNext = (local_0 + 1.0f);
            var local_1 = Camera.get_allCameras();
            var local_2 = 0;
            // goto IL_0068
            var local_3 = get_Item();
            if (Object.op_Equality(null)) goto IL_0064;
            if (!String.op_Equality("Headset")) goto IL_0064;
            U._cam = local_3;
            // goto IL_0071
            local_2 = (local_2 + 1);
            if (local_2 < get_Length()) goto IL_0039;
            return U._cam;
        }

        public static bool Eye(Vector3 pos)
        {
            var local_0 = U.Cam();
            if (!Object.op_Inequality(null)) goto IL_0022;
            return 1;
            var local_1 = Player.get_Head();
            if (!Object.op_Inequality(null)) goto IL_0042;
            var local_2 = 1;
            return 0;
            return local_2;
        }

        public static Transform PlayerRoot()
        {
            var local_0 = Player.get_RigManager();
            if (!Object.op_Equality(null)) goto IL_0013;
            var local_1 = null;
            local_1 = Component.get_transform();
            local_1 = null;
            return local_1;
        }

        public static bool PlayerDead()
        {
            var local_0 = Player.get_RigManager();
            if (!Object.op_Equality(null)) goto IL_0013;
            var local_2 = 0;
            var local_1 = U.Read("health");
            if (local_1) goto IL_0026;
            local_2 = 0;
            // goto IL_002E
            if (U.ReadBool(1)) goto IL_0038;
            local_2 = 1;
            if (!U.ReadBool(0)) goto IL_004A;
            local_2 = 1;
            return 0;
            return local_2;
        }

        public static int get_WorldMask()
        {
            return U._mask;
        }

        private static void BuildMask()
        {
            var local_0 = "background";
            var local_1 = 0;
            var local_2 = "";
            var local_3 = 0;
            var local_4 = 0;
            // goto IL_0167
            var local_5 = LayerMask.LayerToName(local_4);
            if (!String.IsNullOrEmpty(local_5)) goto IL_00E0;
            local_3 = (local_3 + 1);
            // goto IL_0161
            var local_6 = String.ToLowerInvariant(String.Replace(""));
            var local_7 = 0;
            // goto IL_015A
            if (!String.op_Equality(local_7)) goto IL_0154;
            local_1 = (1 | (local_4 & 31));
            local_2 = String.Concat(" ");
            // goto IL_0161
            local_7 = (local_7 + 1);
            if (local_7 < local_0.Length) goto IL_010C;
            local_4 = (local_4 + 1);
            U._mask = local_1;
            String.Replace("");
            Int32.ToString(ref local_4);
            Int32.ToString(ref local_4);
            MelonLogger.Msg(String.Concat(Int32.ToString(ref local_3)));
            return;
        }

        public static Material NewMat(int queue)
        {
            var local_0 = null;
            var local_1 = new GameObject("RB_tmp");
            local_0 = Renderer.get_sharedMaterial();
            if (!Object.op_Equality(null)) goto IL_0039;
            return null;
            return Material.set_renderQueue();
        }

        public static void SetMesh(MeshFilter mf, Mesh m)
        {
            if (Type.GetProperty("sharedMesh")) goto IL_002C;
            Type.GetProperty("sharedMesh");
            var local_0 = Type.GetProperty("mesh");
            if (!PropertyInfo.op_Inequality(null)) goto IL_0041;
            // goto IL_004B
            var local_1 = MelonLogger.Error("MeshFilter mesh property not found.");
            if (Exception.get_InnerException()) goto IL_0059;
            Exception.get_InnerException();
            var local_2 = local_1;
            Type.GetTypeFromHandle(Type.GetTypeFromHandle());
            PropertyInfo.SetValue(null);
            MelonLogger.Error(String.Concat(Exception.get_Message()));
            return;
        }

        public static GameObject MakeMeshObject(string name, Mesh mesh, Material mat, MeshRenderer mr)
        {
            var local_0 = new GameObject(name);
            return local_0;
        }

        private static U()
        {
            U._s = -1831433054;
            U._mc = new ();
            U._mask = -2;
            return;
        }

    }
}
