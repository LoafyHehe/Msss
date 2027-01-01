// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.a.t (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player.a;

public abstract class t {

    public static boolean a = false;

    public static void Log(int p0, String p1) {
        if (!(t.a)) {
            if (p0 == 6) {
                int var1 = Log.e("Unity", p1);
            }
            if (p0 == 5) {
                int var2 = Log.w("Unity", p1);
            }
        }
        return;
    }

    public static void logDebug(String p0) {
        t.Log(3, p0);
        return;
    }

    public static void logError(String p0) {
        t.Log(6, p0);
        return;
    }

    public static void logInfo(String p0) {
        t.Log(4, p0);
        return;
    }

    public static void logVerbose(String p0) {
        t.Log(2, p0);
        return;
    }

    public static void logWarning(String p0) {
        t.Log(5, p0);
        return;
    }
}
