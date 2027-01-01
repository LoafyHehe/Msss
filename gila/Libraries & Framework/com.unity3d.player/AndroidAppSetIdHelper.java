// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.AndroidAppSetIdHelper (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.content.Context;

class AndroidAppSetIdHelper {

    private static Class s_AppSetClass;
    private static Method s_GetClientMethod;
    private static Class s_OnFailureListenerClass;
    private static Class s_OnSuccessListenerClass;

    static Object -$$Nest$smdefaultProxyResult(Object p0, Method p1, Object[] p2) {
        Object var1 = AndroidAppSetIdHelper.defaultProxyResult(p0, p1, p2);
        return var1;
    }

    static void -$$Nest$smnativeOnAndroidAppSetIdResult(String p0) {
        AndroidAppSetIdHelper.nativeOnAndroidAppSetIdResult(p0);
        return;
    }

    AndroidAppSetIdHelper() {
        super();
        return;
    }

    private static Object defaultProxyResult(Object p0, Method p1, Object[] p2) {
        String var1 = p1.getName();
        boolean var2 = "hashCode".equals(var1);
        if (var2) {
            int var3 = System.identityHashCode(p0);
            Integer var4 = Integer.valueOf(var3);
            return var4;
        }
        String var5 = p1.getName();
        boolean var6 = "equals".equals(var5);
        if (var6) {
            if (p2 != null) {
                if (p2.length > 0) {
                    if (p0 == p2[0]) {
                    }
                }
            }
            Boolean var7 = Boolean.valueOf(true);
            return var7;
        }
        String var8 = p1.getName();
        boolean var9 = "toString".equals(var8);
        if (var9) {
            StringBuilder var10 = new StringBuilder("AndroidAppSetIdHelper$Proxy@");
            int var11 = System.identityHashCode(p0);
            String var12 = Integer.toHexString(var11);
            var10.append(var12);
            String var13 = var10.toString();
            return var13;
        }
        return null;
    }

    private static void ensureReflectionCache() {
        if (AndroidAppSetIdHelper.s_AppSetClass != null) {
            return;
        }
        Class var1 = Class.forName("com.google.android.gms.appset.AppSet");
        new Class[1][0] = Context.class;
        Method var2 = var1.getMethod("getClient", new Class[1]);
        AndroidAppSetIdHelper.s_GetClientMethod = var2;
        AndroidAppSetIdHelper.s_OnSuccessListenerClass = OnSuccessListener.class;
        AndroidAppSetIdHelper.s_OnFailureListenerClass = OnFailureListener.class;
        AndroidAppSetIdHelper.s_AppSetClass = var1;
        return;
        throw var3;
    }

    private static void nativeOnAndroidAppSetIdResult(String p0) /* native */;

    public static void requestAppSetId(Context p0) {
        AndroidAppSetIdHelper.ensureReflectionCache();
        Object var1 = AndroidAppSetIdHelper.s_GetClientMethod.invoke(AndroidAppSetIdHelper.s_AppSetClass, void);
        if (var1 == null) {
            AndroidAppSetIdHelper.nativeOnAndroidAppSetIdResult(null);
            return;
        }
        Class var2 = var1.getClass();
        Method var3 = var2.getMethod("getAppSetIdInfo", null);
        Object var4 = var3.invoke(var1, null);
        if (var4 == null) {
            AndroidAppSetIdHelper.nativeOnAndroidAppSetIdResult(null);
            return;
        }
        ClassLoader var5 = AndroidAppSetIdHelper.class.getClassLoader();
        new Class[1][0] = AndroidAppSetIdHelper.s_OnSuccessListenerClass;
        a var6 = new a();
        Object var7 = Proxy.newProxyInstance(var5, new Class[1], var6);
        ClassLoader var8 = AndroidAppSetIdHelper.class.getClassLoader();
        new Class[1][0] = AndroidAppSetIdHelper.s_OnFailureListenerClass;
        b var9 = new b();
        Object var10 = Proxy.newProxyInstance(var8, new Class[1], var9);
        Class var11 = var4.getClass();
        new Class[1][0] = AndroidAppSetIdHelper.s_OnSuccessListenerClass;
        Method var12 = var11.getMethod("addOnSuccessListener", new Class[1]);
        Class var13 = var4.getClass();
        new Class[1][0] = AndroidAppSetIdHelper.s_OnFailureListenerClass;
        Method var14 = var13.getMethod("addOnFailureListener", new Class[1]);
        Object var15 = var12.invoke(var4, var14);
        Object var16 = var14.invoke(var4, var15);
        return;
        AndroidAppSetIdHelper.nativeOnAndroidAppSetIdResult(null);
        return;
    }
}
