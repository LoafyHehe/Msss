// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g6.s (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g6;

import android.content.Context;

public final class s {

    public static final String a;

    static {
        String var1 = g.g("WakeLocks");
        s.a = var1;
        return;
    }

    public static final PowerManager$WakeLock a(Context p0, String p1) {
        Class var1 = p0.getClass();
        Context var2 = p0.getApplicationContext();
        Object var3 = var2.getSystemService("power");
        Class var4 = var3.getClass();
        String var5 = "WorkManager: ".concat(p1);
        PowerManager$WakeLock var6 = var3.newWakeLock(1, var5);
        Object var7 = t.b.put(var6, var5);
        Class var8 = var6.getClass();
        return var6;
        throw var6;
    }
}
