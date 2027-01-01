// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.FirebaseIdentifiersHelper (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.content.Context;

class FirebaseIdentifiersHelper {

    static void -$$Nest$smnativeOnFirebaseAppInstanceIdResult(String p0) {
        FirebaseIdentifiersHelper.nativeOnFirebaseAppInstanceIdResult(p0);
        return;
    }

    FirebaseIdentifiersHelper() {
        super();
        return;
    }

    private static void nativeOnFirebaseAppInstanceIdResult(String p0) /* native */;

    public static void requestFirebaseIdentifiers(Context p0) {
        Class var1 = Class.forName("com.google.firebase.analytics.FirebaseAnalytics");
        new Class[1][0] = Context.class;
        Method var2 = var1.getMethod("getInstance", new Class[1]);
        boolean var3 = FirebaseIdentifiersHelper.validateGetInstanceMethod(var2, var1);
        if (!var3) {
            FirebaseIdentifiersHelper.nativeOnFirebaseAppInstanceIdResult(null);
            return;
        }
        Object var4 = var2.invoke(null, void);
        if (var4 == null) {
            FirebaseIdentifiersHelper.nativeOnFirebaseAppInstanceIdResult(null);
            return;
        }
        Method var5 = var1.getMethod("getAppInstanceId", null);
        boolean var6 = FirebaseIdentifiersHelper.validateGetAppInstanceIdMethod(var5);
        if (!var6) {
            FirebaseIdentifiersHelper.nativeOnFirebaseAppInstanceIdResult(null);
            return;
        }
        Object var7 = var5.invoke(var4, null);
        r var8 = new r();
        Task var9 = var7.addOnCompleteListener(var8);
        return;
        FirebaseIdentifiersHelper.nativeOnFirebaseAppInstanceIdResult(null);
        return;
    }

    private static boolean validateGetAppInstanceIdMethod(Method p0) {
        if (p0 == null) {
            return false;
        }
        int var1 = p0.getParameterCount();
        if (var1 != 0) {
            return false;
        }
        Type var2 = p0.getGenericReturnType();
        if (var2 != null) {
            if ((var2 instanceof ParameterizedType)) {
                Type var3 = var2.getRawType();
                if (var3 != Task.class) {
                    return false;
                }
                Type[] var4 = var2.getActualTypeArguments();
                if (var4.length == 1) {
                    if (var4[0] == String.class) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private static boolean validateGetInstanceMethod(Method p0, Class p1) {
        if (p0 == null) {
            return false;
        }
        Class var1 = p0.getReturnType();
        if (var1 != p1) {
            return false;
        }
        return true;
    }
}
