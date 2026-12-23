// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c1.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c1;

import android.view.accessibility.AccessibilityNodeInfo;
import ax.ag.b0;
import ax.ag.f;
import ax.kb.g;
import ax.m2.j;
import ax.ts.i;
import ax.ts.l;

public final class b implements g, f, l, j {

    public static byte a(int p0) {
        if (p0 == 1) {
            // jump to target [offset 14]
        }
        if (p0 == 2) {
            // jump to target [offset 11]
        }
        if (p0 == 3) {
            // jump to target [offset 8]
        }
        if (p0 != 4) {
            // jump to target [offset 3]
        }
        return 4;
        throw 0;
        return 4;
    }

    public static Duration c(AccessibilityNodeInfo p0) {
        Duration var1 = p0.getMinDurationBetweenContentChanges();
        Duration var2 = TimeConversions.convert(var1);
        return var2;
    }

    public static void e() {
        new IndexOutOfBoundsException();
        throw new IndexOutOfBoundsException();
    }

    public static void f(String p0, Object p1, Object p2, Object p3) {
        new StringBuilder(p0);
        StringBuilder var2 = new StringBuilder(p0).append(p1);
        StringBuilder var3 = new StringBuilder(p0).append(p2);
        StringBuilder var4 = new StringBuilder(p0).append(p3);
        String var5 = new StringBuilder(p0).toString();
        new IllegalStateException(var5);
        throw new IllegalStateException(var5);
    }

    public static void g(String p0, String p1, String p2) {
        new StringBuilder(p0);
        StringBuilder var2 = new StringBuilder(p0).append(p1);
        String var3 = new StringBuilder(p0).toString();
        s.h(p2, var3);
        return;
    }

    public static boolean h(Object p0) {
        return (p0 instanceof AnimatedImageDrawable);
    }

    public static void i() {
        new EOFException();
        throw new EOFException();
    }

    public static void j() {
        new a();
        throw new a();
    }

    public void accept(Object p0) {
        p0.j();
        return;
    }

    public Object apply(Object p0) {
        Class var1 = k0.a.getClass();
        String var2 = k0.b.b(p0);
        Class var3 = var2.getClass();
        Class var4 = p0.getClass();
        int var5 = Log.d("EventGDTLogger", "Session Event Type: SESSION_START");
        byte[] var6 = var2.getBytes(a.b);
        Class var7 = var6.getClass();
        return var6;
    }

    public boolean b(i p0) {
        boolean var1 = m.b(p0);
        return var1;
    }

    public Object d(b0 p0) {
        i var1 = TransportRegistrar.c(p0);
        return var1;
    }
}
