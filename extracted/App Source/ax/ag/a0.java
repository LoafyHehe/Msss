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
        p0.append(p1, r2);
        p0.append(p2);
        String var1 = p0.toString();
        return var1;
    }

    public static String c(StringBuilder p0, String p1, String p2, String p3) {
        p0.append(p1);
        p0.append(p2);
        p0.append(p3);
        String var1 = p0.toString();
        return var1;
    }

    public static IntStream e(CharSequence p0) {
        IntStream var1 = p0.codePoints();
        IntStream var2 = IntStream$VivifiedWrapper.convert(var1);
        return var2;
    }

    public static void f() {
        AssertionError var1 = new AssertionError();
        throw var1;
    }

    public static void g(int p0, int p1, String p2, StringBuilder p3) {
        String var1 = d.c(p0, p1);
        p3.append(var1);
        p3.append(p2);
        return;
    }

    public static void h(j p0, String p1) {
        i var1 = new i(p0, p1);
        throw var1;
    }

    public static void i(Object p0, String p1) {
        StringBuilder var1 = new StringBuilder(p1);
        var1.append(p0);
        var1.append(34);
        String var2 = var1.toString();
        String var3 = var2.toString();
        IllegalArgumentException var4 = new IllegalArgumentException(var3);
        throw var4;
    }

    public static void j(String p0) {
        a var1 = new a(p0);
        throw var1;
    }

    public static void k(String p0, Object p1, Object p2) {
        StringBuilder var1 = new StringBuilder(p0);
        var1.append(p1);
        var1.append(p2);
        String var2 = var1.toString();
        RuntimeException var3 = new RuntimeException(var2);
        throw var3;
    }

    public static void l(String p0, Object p1, Throwable p2) {
        StringBuilder var1 = new StringBuilder(p0);
        var1.append(p1);
        String var2 = var1.toString();
        z var3 = new z(var2, p2);
        throw var3;
    }

    public static void m(StringBuilder p0, String p1, String p2, String p3, String p4) {
        p0.append(p1);
        p0.append(p2);
        p0.append(p3);
        p0.append(p4);
        return;
    }

    public static void n(HashMap p0, String p1, Integer p2, int p3, String p4) {
        Object var1 = p0.put(p1, p2);
        Integer var2 = Integer.valueOf(p3);
        Object var3 = p0.put(p4, var2);
        return;
    }

    public static void o(Object p0, String p1) {
        StringBuilder var1 = new StringBuilder(p1);
        var1.append(p0);
        String var2 = var1.toString();
        IllegalArgumentException var3 = new IllegalArgumentException(var2);
        throw var3;
    }

    public static void p(String p0, Object p1, Object p2) {
        StringBuilder var1 = new StringBuilder(p0);
        var1.append(p1);
        var1.append(p2);
        String var2 = var1.toString();
        IOException var3 = new IOException(var2);
        throw var3;
    }

    public Object d(b0 p0) {
        i var1 = TransportRegistrar.a(p0);
        return var1;
    }
}
