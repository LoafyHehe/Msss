// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.p0$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import ax.j2.i0;
import java.util.Map;

final class p0$b extends w {

    private final long[] f;
    private final long[] g;

    public p0$b(i0 p0, Map p1) {
        super(p0);
        int var1 = p0.p();
        int var2 = p0.p();
        this.g = new long[var2];
        i0$c var3 = new i0$c();
        if (0 < var1) {
            i0$c var4 = p0.n(0, var3);
            this.g[0] = var4.m;
            continue;
        }
        int var5 = p0.i();
        this.f = new long[var5];
        i0$b var6 = new i0$b();
        if (0 < var5) {
            i0$b var7 = p0.g(0, var6, true);
            Object var8 = p1.get(var6.b);
            Object var9 = a.e(var8);
            long var10 = var9.longValue();
            if (Long.compare(var10, -9223372036854775808L) == 0) {
            }
            this.f[0] = var6.d;
            if (Long.compare(var6.d, -9223372036854775807L) != 0) {
                this.g[var6.c] = (this.g[var6.c] - (var6.d - var6.d));
            }
            continue;
        }
        return;
    }

    public i0$b g(int p0, i0$b p1, boolean p2) {
        i0$b var1 = super.g(p0, p1, p2);
        p1.d = this.f[p0];
        return p1;
    }

    public i0$c o(int p0, i0$c p1, long p2) {
        i0$c var1 = super.o(p0, p1, p2);
        p1.m = this.g[p0];
        if (Long.compare(this.g[p0], -9223372036854775807L) != 0) {
            if (Long.compare(p1.l, -9223372036854775807L) != 0) {
                long var2 = Math.min(p1.l, this.g[p0]);
            }
        }
        p1.l = p1.l;
        return p1;
    }
}
