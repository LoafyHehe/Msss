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
        new w(p0);
        int var2 = p0.p();
        int var3 = p0.p();
        new w(p0).g = new long[var3];
        new i0$c();
        if (0 >= var2) {
            // jump to target [offset 15]
        }
        i0$c var9 = p0.n(0, new i0$c());
        array[idx] = var9.m;
        int var11 = p0.i();
        new w(p0).f = new long[var11];
        new i0$b();
        if (0 >= var11) {
            // jump to target [offset 61]
        }
        i0$b var17 = p0.g(0, new i0$b(), 1);
        Object var18 = p1.get(new i0$b().b);
        Object var19 = a.e(var18);
        long var20 = var19.longValue();
        if (r8 == null || r8 == 0) {
            // jump to target [offset 3]
        }
        array[idx] = new i0$b().d;
        if (r9 == null || r9 == 0) {
            // jump to target [offset 12]
        }
        array[idx] = new w(p0).g[idx];
        return;
    }

    public i0$b g(int p0, i0$b p1, boolean p2) {
        i0$b var1 = super.g(p0, p1, p2);
        p1.d = this.f[idx];
        return p1;
    }

    public i0$c o(int p0, i0$c p1, long p2) {
        i0$c var1 = super.o(p0, p1, p2, r8);
        p1.m = this.g[idx];
        if (p0 == null || p0 == 0) {
            // jump to target [offset 14]
        }
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        long var9 = Math.min(p1.l, r3, this.g[idx], r1);
        p1.l = p1.l;
        return p1;
    }
}
