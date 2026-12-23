// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d4.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d4;

import ax.m2.a0;

final class f implements e {

    private final long[] a;
    private final long[] b;
    private final long c;
    private final long d;
    private final long e;
    private final int f;

    private f(long[] p0, long[] p1, long p2, long p3, long p4, int p5) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p2;
        new Object().d = p3;
        new Object().e = p4;
        new Object().f = p5;
        return;
    }

    public static f a(long p0, long p1, d0$a p2, a0 p3) {
        p3.c0(6);
        int var2 = p3.v();
        int var3 = p3.v();
        if (var3 > 0) {
            // jump to target [offset 3]
        }
        return 0;
        long var8 = l0.q1(r9, r10, p2.d);
        int var9 = p3.U();
        int var10 = p3.U();
        int var11 = p3.U();
        p3.c0(2);
        if (0 >= var9) {
            // jump to target [offset 77]
        }
        array[idx] = new long[var9];
        array[idx] = 0;
        if (var11 == 1) {
            // jump to target [offset 27]
        }
        if (var11 == 2) {
            // jump to target [offset 19]
        }
        if (var11 == 3) {
            // jump to target [offset 11]
        }
        if (var11 == 4) {
            // jump to target [offset 3]
        }
        return 0;
        int var31 = p3.Q();
        int var32 = p3.P();
        int var33 = p3.U();
        int var34 = p3.M();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 22]
        }
        if (-1L == null || -1L == 0) {
            // jump to target [offset 18]
        }
        StringBuilder var41 = i.h(p0, r1, "VBRI data size mismatch: ", ", ");
        StringBuilder var42 = var41.append(var2, p2.c);
        String var43 = var41.toString();
        s.h("VbriSeeker", var43);
        if (var43 == null || var43 == 0) {
            // jump to target [offset 27]
        }
        StringBuilder var48 = i.h(var2, p2.c, "VBRI bytes and ToC mismatch (using max): ", ", ");
        StringBuilder var49 = var48.append(0, 0);
        StringBuilder var50 = var48.append("\nSeeking will be inaccurate.");
        String var51 = var48.toString();
        s.h("VbriSeeker", var51);
        long var53 = Math.max(var2, p2.c, 0, 0);
        new f(new long[var9], new long[var9], var8, r11, r12, r13, var53, 0, p2.f);
        return new f(new long[var9], new long[var9], var8, r11, r12, r13, var53, 0, p2.f);
    }

    public long e() {
        return this.e;
    }

    public long f() {
        return this.d;
    }

    public boolean h() {
        return 1;
    }

    public long i(long p0) {
        int var1 = l0.h(this.b, p0, r5, 1, 1);
        return this.a[idx];
    }

    public h0$a l(long p0) {
        int var1 = l0.h(this.a, p0, r10, 1, 1);
        new i0(this.a[idx], r5, this.b[idx], r7);
        if (r5 >= 0) {
            // jump to target [offset 29]
        }
        if (var1 != this.a) {
            // jump to target [offset 3]
        }
        new i0(this.a[idx], this.a[idx], this.b[idx], 1);
        new h0$a(new i0(this.a[idx], r5, this.b[idx], r7), new i0(this.a[idx], this.a[idx], this.b[idx], 1));
        return new h0$a(new i0(this.a[idx], r5, this.b[idx], r7), new i0(this.a[idx], this.a[idx], this.b[idx], 1));
        new h0$a(new i0(this.a[idx], r5, this.b[idx], r7));
        return new h0$a(new i0(this.a[idx], r5, this.b[idx], r7));
    }

    public int m() {
        return this.f;
    }

    public long n() {
        return this.c;
    }
}
