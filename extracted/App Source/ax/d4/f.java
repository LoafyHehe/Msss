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
        super();
        this.a = p0;
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        this.f = p5;
        return;
    }

    public static f a(long p0, long p1, d0$a p2, a0 p3) {
        p3.c0(6);
        int var1 = p3.v();
        int var2 = p3.v();
        if (var2 <= 0) {
            return null;
        }
        long var3 = l0.q1(((r9 * r14) - 1L), r10, p2.d);
        int var4 = p3.U();
        int var5 = p3.U();
        int var6 = p3.U();
        p3.c0(2);
        if (0 < var4) {
            new long[var4][0] = ((new long[var4] * var3) / (new long[var4] * var3));
            new long[var4][0] = (p1 + 0);
            if (var6 != 1) {
                if (var6 != 2) {
                    if (var6 != 3) {
                        if (var6 != 4) {
                            return null;
                        }
                        int var7 = p3.Q();
                    } else {
                        int var8 = p3.P();
                        int var9 = p3.U();
                        int var10 = p3.M();
                    }
                }
            }
            continue;
        }
        if (var6 != 0) {
            if (-1L != 0) {
                StringBuilder var11 = i.h(p0, r1, "VBRI data size mismatch: ", ", ");
                var11.append((var1 + (p1 + p2.c)), p2.c);
                String var12 = var11.toString();
                s.h("VbriSeeker", var12);
            }
        }
        if (var12 != null) {
            StringBuilder var13 = i.h((var1 + (p1 + p2.c)), p2.c, "VBRI bytes and ToC mismatch (using max): ", ", ");
            var13.append((p1 + 0), 0);
            var13.append("\nSeeking will be inaccurate.");
            String var14 = var13.toString();
            s.h("VbriSeeker", var14);
            long var15 = Math.max((var1 + (p1 + p2.c)), p2.c, (p1 + 0), 0);
        }
        f var16 = new f(new long[var4], new long[var4], var3, r11, (p1 + p2.c), r13, var15, 0, p2.f);
        return var16;
    }

    public long e() {
        return this.e;
    }

    public long f() {
        return this.d;
    }

    public boolean h() {
        return true;
    }

    public long i(long p0) {
        int var1 = l0.h(this.b, p0, r5, true, 1);
        return this.a[var1];
    }

    public h0$a l(long p0) {
        int var1 = l0.h(this.a, p0, r10, true, 1);
        i0 var2 = new i0(this.a[var1], r5, this.b[var1], r7);
        if (r5 < 0) {
            if (var1 == (this.a.length - 1)) {
            } else {
                i0 var3 = new i0(this.a[(var1 + 1)], this.a[var1], this.b[(var1 + 1)], 1);
                h0$a var4 = new h0$a(var2, var3);
                return var4;
            }
        }
        h0$a var5 = new h0$a(var2);
        return var5;
    }

    public int m() {
        return this.f;
    }

    public long n() {
        return this.c;
    }
}
