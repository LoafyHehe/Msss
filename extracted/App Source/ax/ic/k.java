// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ic.k (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ic;

import android.os.Handler;

public final class k {

    public static void a(boolean p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 3]
        }
        return;
        l.n();
        return;
    }

    public static void b(boolean p0, String p1) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 3]
        }
        return;
        g.l(p1);
        return;
    }

    public static void c(Handler p0) {
        Looper var1 = Looper.myLooper();
        Looper var2 = p0.getLooper();
        if (var1 == var2) {
            // jump to target [offset 40]
        }
        if (var1 == null || var1 == 0) {
            // jump to target [offset 11]
        }
        Thread var9 = var1.getThread();
        String var10 = var9.getName();
        Looper var11 = p0.getLooper();
        Thread var12 = var11.getThread();
        String var13 = var12.getName();
        String var14 = e.k("Must be called on ", var13, " thread, but got ", "null current looper", ".");
        d.u(var14);
        return;
    }

    public static void d(String p0) {
        boolean var1 = TextUtils.isEmpty(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
        g.l("Given String is empty or null");
        return;
    }

    public static void e(String p0, String p1) {
        boolean var1 = TextUtils.isEmpty(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
        g.l(p1);
        return;
    }

    public static void f(String p0) {
        Looper var1 = Looper.getMainLooper();
        Looper var2 = Looper.myLooper();
        if (var1 == var2) {
            // jump to target [offset 3]
        }
        return;
        d.u(p0);
        return;
    }

    public static void g(Object p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 3]
        }
        return;
        g.i("null reference");
        return;
    }

    public static void h(Object p0, String p1) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 3]
        }
        return;
        g.i(p1);
        return;
    }

    public static void i(String p0, boolean p1) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 3]
        }
        return;
        d.u(p0);
        return;
    }
}
