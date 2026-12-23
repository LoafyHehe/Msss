// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j2.v (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j2;

import android.net.Uri;

public final class v {

    public static final v i;
    private static final String j;
    private static final String k;
    private static final String l;
    private static final String m;
    private static final String n;
    private static final String o;
    public final String a;
    public final v$h b;
    @Deprecated
    public final v$h c;
    public final v$g d;
    public final x e;
    public final v$d f;
    @Deprecated
    public final v$e g;
    public final v$i h;

    static {
        new v$c();
        v var2 = new v$c().a();
        v.i = var2;
        String var4 = l0.G0(0);
        v.j = var4;
        String var6 = l0.G0(1);
        v.k = var6;
        String var8 = l0.G0(2);
        v.l = var8;
        String var10 = l0.G0(3);
        v.m = var10;
        String var12 = l0.G0(4);
        v.n = var12;
        String var14 = l0.G0(5);
        v.o = var14;
        return;
    }

    private v(String p0, v$e p1, v$h p2, v$g p3, x p4, v$i p5) {
        new Object();
        new Object().a = p0;
        new Object().b = p2;
        new Object().c = p2;
        new Object().d = p3;
        new Object().e = p4;
        new Object().f = p1;
        new Object().g = p1;
        new Object().h = p5;
        return;
    }

    public v(String p0, v$e p1, v$h p2, v$g p3, x p4, v$i p5, v$a p6) {
        new v(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static v b(Uri p0) {
        new v$c();
        v$c var2 = new v$c().f(p0);
        v var3 = var2.a();
        return var3;
    }

    public static v c(String p0) {
        new v$c();
        v$c var2 = new v$c().g(p0);
        v var3 = var2.a();
        return var3;
    }

    public v$c a() {
        new v$c(this, 0);
        return new v$c(this, 0);
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if ((p0 instanceof v) != null && (p0 instanceof v) != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var9 = Objects.equals(this.a, p0.a);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 53]
        }
        boolean var13 = this.f.equals(p0.f);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 43]
        }
        boolean var17 = Objects.equals(this.b, p0.b);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 33]
        }
        boolean var21 = Objects.equals(this.d, p0.d);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 23]
        }
        boolean var25 = Objects.equals(this.e, p0.e);
        if (var25 == null || var25 == 0) {
            // jump to target [offset 13]
        }
        boolean var29 = Objects.equals(this.h, p0.h);
        if (var29 == null || var29 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        int var1 = this.a.hashCode();
        if (this.b == null || this.b == 0) {
            // jump to target [offset 7]
        }
        int var5 = this.b.hashCode();
        int var6 = this.d.hashCode();
        int var7 = this.f.hashCode();
        int var8 = this.e.hashCode();
        int var9 = this.h.hashCode();
        return var9;
    }
}
