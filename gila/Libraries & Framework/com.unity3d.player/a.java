// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class a implements InvocationHandler {

    public a() {
        super();
        return;
    }

    public final Object invoke(Object p0, Method p1, Object[] p2) {
        String var1 = p1.getName();
        boolean var2 = "onSuccess".equals(var1);
        if (!var2) {
            Object var3 = AndroidAppSetIdHelper.-$$Nest$smdefaultProxyResult(p0, p1, p2);
            return var3;
        }
        if (p2 != null) {
            if (p2.length > 0) {
                if (p2[0] != null) {
                    Class var4 = p2[0].getClass();
                    Method var5 = var4.getMethod("getId", null);
                    Object var6 = var5.invoke(p2[0], null);
                    if (var6 != null) {
                        String var7 = var6.toString();
                    }
                    boolean var8 = TextUtils.isEmpty(null);
                    if (!var8) {
                        AndroidAppSetIdHelper.-$$Nest$smnativeOnAndroidAppSetIdResult(null);
                        return null;
                        StringBuilder var10 = new StringBuilder("AndroidAppSetIdHelper: failed to extract app set ID: ");
                        var10.append(var9);
                        String var11 = var10.toString();
                        int var12 = Log.w("Insights", var11);
                    }
                }
            }
        }
        AndroidAppSetIdHelper.-$$Nest$smnativeOnAndroidAppSetIdResult(null);
        return null;
    }
}
