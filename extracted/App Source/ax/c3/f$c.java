// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.f$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import ax.j2.i0;

final class f$c extends w {

    private final long f;
    private final long g;
    private final long h;
    private final boolean i;

    public f$c(i0 p0, long p1, long p2, boolean p3) {
        super(p0);
        if (Long.compare(p2, -9223372036854775808L) != 0) {
            if (Long.compare(p2, p1) < 0) { break; }
        }
        f$d var1 = new f$d(2, p1, p2);
        throw var1;
        int var2 = p0.i();
        if (var2 == 1) {
            i0$c var3 = new i0$c();
            i0$c var4 = p0.n(0, var3);
            long var5 = Math.max(0L, p1);
            if (!p3) {
                if (!var4.k) {
                    if (Long.compare(var5, 0L) != 0) {
                        if (!(var4.h)) {
                            f$d var6 = new f$d(1);
                            throw var6;
                        }
                    }
                }
            }
            if (Long.compare(p2, -9223372036854775808L) != 0) {
                long var7 = Math.max(0L, p2);
            }
            if (Long.compare(var4.m, -9223372036854775807L) != 0) {
                if (Long.compare(var7, var4.m) > 0) {
                }
                if (Long.compare(var5, var4.m) > 0) {
                }
            }
            this.f = var4.m;
            this.g = var4.m;
            if (Long.compare(var4.m, -9223372036854775807L) != 0) {
            }
            this.h = (var4.m - var4.m);
            if (var4.i) {
                if (Long.compare(var4.m, -9223372036854775807L) != 0) {
                    if (Long.compare(var4.m, -9223372036854775807L) == 0) { break; }
                    if (Long.compare(var4.m, var4.m) != 0) { break; }
                }
            }
            this.i = true;
            return;
        }
        f$d var8 = new f$d(0);
        throw var8;
    }

    public i0$b g(int p0, i0$b p1, boolean p2) {
        i0$b var1 = this.e.g(0, p1, p2);
        long var2 = p1.o();
        if (Long.compare(this.h, -9223372036854775807L) != 0) {
            continue;
        }
        i0$b var3 = p1.t(p1.a, p1.b, 0, -9223372036854775807L, (var2 - this.f));
        return var3;
    }

    public i0$c o(int p0, i0$c p1, long p2) {
        i0$c var1 = this.e.o(0, p1, 0L);
        p1.p = (p1.p + this.f);
        p1.m = this.h;
        p1.i = this.i;
        if (Long.compare(p1.l, -9223372036854775807L) != 0) {
            long var2 = Math.max(p1.l, this.f);
            p1.l = var2;
            if (Long.compare(this.g, -9223372036854775807L) != 0) {
                long var3 = Math.min(var2, this.g);
            }
            p1.l = (var3 - this.f);
        }
        long var4 = l0.G1(this.f);
        if (Long.compare(p1.e, -9223372036854775807L) != 0) {
            p1.e = (p1.e + var4);
        }
        if (Long.compare(p1.f, -9223372036854775807L) != 0) {
            p1.f = (p1.f + var4);
        }
        return p1;
    }
}
