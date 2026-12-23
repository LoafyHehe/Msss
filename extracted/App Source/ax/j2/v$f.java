// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j2.v$f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j2;

import android.net.Uri;
import ax.nf.x;
import ax.nf.y;
import java.util.UUID;

public final class v$f {

    private static final String l;
    private static final String m;
    private static final String n;
    private static final String o;
    static final String p;
    private static final String q;
    private static final String r;
    private static final String s;
    public final UUID a;
    @Deprecated
    public final UUID b;
    public final Uri c;
    @Deprecated
    public final y d;
    public final y e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    @Deprecated
    public final x i;
    public final x j;
    private final byte[] k;

    static {
        String var1 = l0.G0(0);
        v$f.l = var1;
        String var3 = l0.G0(1);
        v$f.m = var3;
        String var5 = l0.G0(2);
        v$f.n = var5;
        String var7 = l0.G0(3);
        v$f.o = var7;
        String var9 = l0.G0(4);
        v$f.p = var9;
        String var11 = l0.G0(5);
        v$f.q = var11;
        String var13 = l0.G0(6);
        v$f.r = var13;
        String var15 = l0.G0(7);
        v$f.s = var15;
        return;
    }

    private v$f(v$f$a p0) {
        new Object();
        boolean var2 = v$f$a.g(p0);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 11]
        }
        Uri var6 = v$f$a.e(p0);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        a.g(1);
        UUID var11 = v$f$a.f(p0);
        Object var12 = a.e(var11);
        new Object().a = var12;
        new Object().b = var12;
        Uri var15 = v$f$a.e(p0);
        new Object().c = var15;
        y var17 = v$f$a.h(p0);
        new Object().d = var17;
        y var19 = v$f$a.h(p0);
        new Object().e = var19;
        boolean var21 = v$f$a.a(p0);
        new Object().f = var21;
        boolean var23 = v$f$a.g(p0);
        new Object().h = var23;
        boolean var25 = v$f$a.b(p0);
        new Object().g = var25;
        x var27 = v$f$a.c(p0);
        new Object().i = var27;
        x var29 = v$f$a.c(p0);
        new Object().j = var29;
        byte[] var31 = v$f$a.d(p0);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 16]
        }
        byte[] var35 = v$f$a.d(p0);
        byte[] var36 = v$f$a.d(p0);
        byte[] var37 = Arrays.copyOf(var35, var36);
        new Object().k = 0;
        return;
    }

    public v$f(v$f$a p0, v$a p1) {
        new v$f(p0);
        return;
    }

    public static byte[] a(v$f p0) {
        return p0.k;
    }

    public v$f$a b() {
        new v$f$a(this, 0);
        return new v$f$a(this, 0);
    }

    public byte[] c() {
        if (this.k == null || this.k == 0) {
            // jump to target [offset 8]
        }
        byte[] var4 = Arrays.copyOf(this.k, r1);
        return var4;
        return 0;
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if ((p0 instanceof v$f) != null && (p0 instanceof v$f) != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var9 = this.a.equals(p0.a);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 61]
        }
        boolean var13 = Objects.equals(this.c, p0.c);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 51]
        }
        boolean var17 = Objects.equals(this.e, p0.e);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 41]
        }
        if (this.f != p0.f) {
            // jump to target [offset 35]
        }
        if (this.h != p0.h) {
            // jump to target [offset 29]
        }
        if (this.g != p0.g) {
            // jump to target [offset 23]
        }
        boolean var30 = this.j.equals(p0.j);
        if (var30 == null || var30 == 0) {
            // jump to target [offset 13]
        }
        boolean var34 = Arrays.equals(this.k, p0.k);
        if (var34 == null || var34 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        int var1 = this.a.hashCode();
        if (this.c == null || this.c == 0) {
            // jump to target [offset 7]
        }
        int var5 = this.c.hashCode();
        int var6 = this.e.hashCode();
        int var7 = this.j.hashCode();
        int var8 = Arrays.hashCode(this.k);
        return var8;
    }
}
