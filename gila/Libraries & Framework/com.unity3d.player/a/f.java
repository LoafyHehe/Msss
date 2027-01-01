// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.a.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player.a;

import android.window.OnBackInvokedDispatcher;

public abstract class f {

    public static OnBackInvokedDispatcher a(Object p0) {
        if ((p0 instanceof Activity)) {
            OnBackInvokedDispatcher var1 = p0.getOnBackInvokedDispatcher();
            return var1;
        }
        if ((p0 instanceof Dialog)) {
            OnBackInvokedDispatcher var2 = p0.getOnBackInvokedDispatcher();
            return var2;
        }
        StringBuilder var3 = new StringBuilder("Unsupported context type when getting '");
        Class var4 = p0.getClass();
        String var5 = var4.getName();
        var3.append(var5);
        var3.append("' OnBackInvokedDispatcher");
        String var6 = var3.toString();
        IllegalArgumentException var7 = new IllegalArgumentException(var6);
        throw var7;
    }

    public static void a(OnBackInvokedDispatcher p0, int p1, e p2) {
        p0.registerOnBackInvokedCallback(p1, p2);
        return;
    }

    public static void a(OnBackInvokedDispatcher p0, e p1) {
        p0.unregisterOnBackInvokedCallback(p1);
        return;
    }
}
