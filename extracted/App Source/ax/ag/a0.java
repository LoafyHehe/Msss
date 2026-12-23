// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ag.a0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ag;

import android.app.usage.StorageStatsManager;
import ax.pa.j;
import java.util.HashMap;

public final class a0 implements f {

    public static StorageStatsManager a(Object p0) {
        return p0;
    }

    public static String b(StringBuilder p0, long p1, String p2) {
        StringBuilder var1 = p0.append(p1, r2);
        StringBuilder var2 = p0.append(p2);
        String var3 = p0.toString();
        return var3;
    }

    public static String c(StringBuilder p0, String p1, String p2, String p3) {
        StringBuilder var1 = p0.append(p1);
        StringBuilder var2 = p0.append(p2);
        StringBuilder var3 = p0.append(p3);
        String var4 = p0.toString();
        return var4;
    }

    public static IntStream e(CharSequence p0) {
        IntStream var1 = p0.codePoints();
        IntStream var2 = IntStream$VivifiedWrapper.convert(var1);
        return var2;
    }

    public static void f() {
        new AssertionError();
        throw new AssertionError();
    }

    public static void g(int p0, int p1, String p2, StringBuilder p3) {
        String var1 = d.c(p0, p1);
        StringBuilder var2 = p3.append(var1);
        StringBuilder var3 = p3.append(p2);
        return;
    }

    public static void h(j p0, String p1) {
        new i(p0, p1);
        throw new i(p0, p1);
    }

    public static void i(Object p0, String p1) {
        new StringBuilder(p1);
        StringBuilder var2 = new StringBuilder(p1).append(p0);
        StringBuilder var3 = new StringBuilder(p1).append(34);
        String var4 = new StringBuilder(p1).toString();
        String var5 = var4.toString();
        new IllegalArgumentException(var5);
        throw new IllegalArgumentException(var5);
    }

    public static void j(String p0) {
        new a(p0);
        throw new a(p0);
    }

    public static void k(String p0, Object p1, Object p2) {
        new StringBuilder(p0);
        StringBuilder var2 = new StringBuilder(p0).append(p1);
        StringBuilder var3 = new StringBuilder(p0).append(p2);
        String var4 = new StringBuilder(p0).toString();
        new RuntimeException(var4);
        throw new RuntimeException(var4);
    }

    public static void l(String p0, Object p1, Throwable p2) {
        new StringBuilder(p0);
        StringBuilder var2 = new StringBuilder(p0).append(p1);
        String var3 = new StringBuilder(p0).toString();
        new z(var3, p2);
        throw new z(var3, p2);
    }

    public static void m(StringBuilder p0, String p1, String p2, String p3, String p4) {
        StringBuilder var1 = p0.append(p1);
        StringBuilder var2 = p0.append(p2);
        StringBuilder var3 = p0.append(p3);
        StringBuilder var4 = p0.append(p4);
        return;
    }

    public static void n(HashMap p0, String p1, Integer p2, int p3, String p4) {
        Object var1 = p0.put(p1, p2);
        Integer var2 = Integer.valueOf(p3);
        Object var3 = p0.put(p4, var2);
        return;
    }

    public static void o(Object p0, String p1) {
        new StringBuilder(p1);
        StringBuilder var2 = new StringBuilder(p1).append(p0);
        String var3 = new StringBuilder(p1).toString();
        new IllegalArgumentException(var3);
        throw new IllegalArgumentException(var3);
    }

    public static void p(String p0, Object p1, Object p2) {
        new StringBuilder(p0);
        StringBuilder var2 = new StringBuilder(p0).append(p1);
        StringBuilder var3 = new StringBuilder(p0).append(p2);
        String var4 = new StringBuilder(p0).toString();
        new IOException(var4);
        throw new IOException(var4);
    }

    public Object d(b0 p0) {
        i var1 = TransportRegistrar.a(p0);
        return var1;
    }
}
