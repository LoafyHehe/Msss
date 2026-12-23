// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j2.v$k (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j2;

import android.net.Uri;

public class v$k {

    private static final String h;
    private static final String i;
    private static final String j;
    private static final String k;
    private static final String l;
    private static final String m;
    private static final String n;
    public final Uri a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final String f;
    public final String g;

    static {
        String var1 = l0.G0(0);
        v$k.h = var1;
        String var3 = l0.G0(1);
        v$k.i = var3;
        String var5 = l0.G0(2);
        v$k.j = var5;
        String var7 = l0.G0(3);
        v$k.k = var7;
        String var9 = l0.G0(4);
        v$k.l = var9;
        String var11 = l0.G0(5);
        v$k.m = var11;
        String var13 = l0.G0(6);
        v$k.n = var13;
        return;
    }

    private v$k(v$k$a p0) {
        new Object();
        Uri var2 = v$k$a.b(p0);
        new Object().a = var2;
        String var4 = v$k$a.c(p0);
        new Object().b = var4;
        String var6 = v$k$a.d(p0);
        new Object().c = var6;
        int var8 = v$k$a.e(p0);
        new Object().d = var8;
        int var10 = v$k$a.f(p0);
        new Object().e = var10;
        String var12 = v$k$a.g(p0);
        new Object().f = var12;
        String var14 = v$k$a.h(p0);
        new Object().g = var14;
        return;
    }

    public v$k(v$k$a p0, v$a p1) {
        new v$k(p0);
        return;
    }

    public v$k$a a() {
        new v$k$a(this, 0);
        return new v$k$a(this, 0);
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if ((p0 instanceof v$k) != null && (p0 instanceof v$k) != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var9 = this.a.equals(p0.a);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 55]
        }
        boolean var13 = Objects.equals(this.b, p0.b);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 45]
        }
        boolean var17 = Objects.equals(this.c, p0.c);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 35]
        }
        if (this.d != p0.d) {
            // jump to target [offset 29]
        }
        if (this.e != p0.e) {
            // jump to target [offset 23]
        }
        boolean var27 = Objects.equals(this.f, p0.f);
        if (var27 == null || var27 == 0) {
            // jump to target [offset 13]
        }
        boolean var31 = Objects.equals(this.g, p0.g);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        int var1 = this.a.hashCode();
        if (this.b != null && this.b != 0) {
            // jump to target [offset 4]
        }
        int var5 = 0.hashCode();
        if (this.c != null && this.c != 0) {
            // jump to target [offset 4]
        }
        int var9 = 0.hashCode();
        if (this.f != null && this.f != 0) {
            // jump to target [offset 4]
        }
        int var13 = 0.hashCode();
        if (this.g != null && this.g != 0) {
            // jump to target [offset 3]
        }
        int var17 = this.g.hashCode();
        return var1;
    }
}
