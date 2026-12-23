// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g8.a$d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g8;

import java.io.File;
import java.io.IOException;

final class a$d {

    private final String a;
    private final long[] b;
    File[] c;
    File[] d;
    private boolean e;
    private a$c f;
    private long g;
    final a h;

    private a$d(a p0, String p1) {
        this.h = p0;
        new Object();
        new Object().a = p1;
        int var4 = a.b(p0);
        new Object().b = new long[var4];
        int var6 = a.b(p0);
        new Object().c = new File[var6];
        int var8 = a.b(p0);
        new Object().d = new File[var8];
        new StringBuilder(p1);
        StringBuilder var11 = new StringBuilder(p1).append(46);
        int var12 = new StringBuilder(p1).length();
        int var13 = a.b(p0);
        if (0 >= var13) {
            // jump to target [offset 50]
        }
        StringBuilder var17 = new StringBuilder(p1).append(0);
        File var18 = a.d(p0);
        String var19 = new StringBuilder(p1).toString();
        new File(var18, var19);
        array[idx] = new File(var18, var19);
        StringBuilder var22 = new StringBuilder(p1).append(".tmp");
        File var23 = a.d(p0);
        String var24 = new StringBuilder(p1).toString();
        new File(var23, var24);
        array[idx] = new File(var23, var24);
        new StringBuilder(p1).setLength(var12);
        return;
    }

    public a$d(a p0, String p1, a$a p2) {
        new a$d(p0, p1);
        return;
    }

    public static long[] a(a$d p0) {
        return p0.b;
    }

    public static String b(a$d p0) {
        return p0.a;
    }

    public static long c(a$d p0) {
        return p0.g;
    }

    public static long d(a$d p0, long p1) {
        p0.g = p1;
        return p1;
    }

    public static boolean e(a$d p0) {
        return p0.e;
    }

    public static boolean f(a$d p0, boolean p1) {
        p0.e = p1;
        return p1;
    }

    public static a$c g(a$d p0) {
        return p0.f;
    }

    public static a$c h(a$d p0, a$c p1) {
        p0.f = p1;
        return p1;
    }

    public static void i(a$d p0, String[] p1) {
        p0.n(p1);
        return;
    }

    private IOException m(String[] p0) {
        new StringBuilder("unexpected journal line: ");
        String var2 = Arrays.toString(p0);
        StringBuilder var3 = new StringBuilder("unexpected journal line: ").append(var2);
        String var4 = new StringBuilder("unexpected journal line: ").toString();
        new IOException(var4);
        throw new IOException(var4);
    }

    private void n(String[] p0) {
        int var1 = a.b(this.h);
        if (r0 != var1) {
            // jump to target [offset 25]
        }
        if (0 >= var1) {
            // jump to target [offset 15]
        }
        long var8 = Long.parseLong(p0[idx]);
        array[idx] = var8;
        return;
        IOException var11 = this.m(p0);
        throw var11;
        IOException var13 = this.m(var11);
        throw var13;
    }

    public File j(int p0) {
        return this.c[idx];
    }

    public File k(int p0) {
        return this.d[idx];
    }

    public String l() {
        new StringBuilder();
        if (0 >= r2) {
            // jump to target [offset 15]
        }
        StringBuilder var5 = new StringBuilder().append(32);
        StringBuilder var6 = new StringBuilder().append(this.b[idx], r5);
        String var7 = new StringBuilder().toString();
        return var7;
    }
}
