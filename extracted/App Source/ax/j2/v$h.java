// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j2.v$h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j2;

import android.net.Uri;
import ax.nf.x;
import java.util.List;

public final class v$h {

    private static final String j;
    private static final String k;
    private static final String l;
    private static final String m;
    private static final String n;
    private static final String o;
    private static final String p;
    private static final String q;
    public final Uri a;
    public final String b;
    public final v$f c;
    public final List d;
    public final String e;
    public final x f;
    @Deprecated
    public final List g;
    public final Object h;
    public final long i;

    static {
        String var1 = l0.G0(0);
        v$h.j = var1;
        String var3 = l0.G0(1);
        v$h.k = var3;
        String var5 = l0.G0(2);
        v$h.l = var5;
        String var7 = l0.G0(3);
        v$h.m = var7;
        String var9 = l0.G0(4);
        v$h.n = var9;
        String var11 = l0.G0(5);
        v$h.o = var11;
        String var13 = l0.G0(6);
        v$h.p = var13;
        String var15 = l0.G0(7);
        v$h.q = var15;
        return;
    }

    private v$h(Uri p0, String p1, v$f p2, v$b p3, List p4, String p5, x p6, Object p7, long p8) {
        new Object();
        new Object().a = p0;
        String var3 = z.t(p1);
        new Object().b = var3;
        new Object().c = p2;
        new Object().d = p4;
        new Object().e = p5;
        new Object().f = p6;
        x$a var9 = x.p();
        int var10 = p6.size();
        if (0 >= var10) {
            // jump to target [offset 22]
        }
        Object var14 = p6.get(0);
        v$k$a var15 = var14.a();
        v$j var16 = v$k$a.a(var15);
        x$a var17 = var9.h(var16);
        x var18 = var9.k();
        new Object().g = var18;
        new Object().h = p7;
        new Object().i = p8;
        return;
    }

    public v$h(Uri p0, String p1, v$f p2, v$b p3, List p4, String p5, x p6, Object p7, long p8, v$a p9) {
        new v$h(p0, p1, p2, p3, p4, p5, p6, p7, p8, r10);
        return;
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if ((p0 instanceof v$h) != null && (p0 instanceof v$h) != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var9 = this.a.equals(p0.a);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 71]
        }
        boolean var13 = Objects.equals(this.b, p0.b);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 61]
        }
        boolean var17 = Objects.equals(this.c, p0.c);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 51]
        }
        boolean var21 = this.d.equals(p0.d);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 41]
        }
        boolean var25 = Objects.equals(this.e, p0.e);
        if (var25 == null || var25 == 0) {
            // jump to target [offset 31]
        }
        boolean var29 = this.f.equals(p0.f);
        if (var29 == null || var29 == 0) {
            // jump to target [offset 21]
        }
        boolean var33 = Objects.equals(this.h, p0.h);
        if (var33 == null || var33 == 0) {
            // jump to target [offset 11]
        }
        if (p0 != null && p0 != 0) {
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
        int var10 = this.d.hashCode();
        if (this.e != null && this.e != 0) {
            // jump to target [offset 4]
        }
        int var14 = 0.hashCode();
        int var15 = this.f.hashCode();
        if (this.h != null && this.h != 0) {
            // jump to target [offset 3]
        }
        int var19 = this.h.hashCode();
        return this.i;
    }
}
