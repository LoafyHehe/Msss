// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class b implements InvocationHandler {

    public b() {
        super();
        return;
    }

    public final Object invoke(Object p0, Method p1, Object[] p2) {
        String var1 = p1.getName();
        boolean var2 = "onFailure".equals(var1);
        if (!var2) {
            Object var3 = AndroidAppSetIdHelper.-$$Nest$smdefaultProxyResult(p0, p1, p2);
            return var3;
        }
        AndroidAppSetIdHelper.-$$Nest$smnativeOnAndroidAppSetIdResult(null);
        return null;
    }
}
