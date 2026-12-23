// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f3.j$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f3;

import ax.j2.k0;
import ax.nf.x;
import java.util.List;

final class j$c extends j$j implements Comparable {

    private final int n0;
    private final int o0;

    public j$c(int p0, k0 p1, int p2, j$e p3, int p4) {
        new j$j(p0, p1, p2);
        boolean var2 = c.m(p4, p3.A0);
        new j$j(p0, p1, p2).n0 = var2;
        int var4 = new j$j(p0, p1, p2).Z.g();
        new j$j(p0, p1, p2).o0 = var4;
        return;
    }

    public static int g(List p0, List p1) {
        Object var1 = p0.get(0);
        Object var2 = p1.get(0);
        int var3 = var1.h(var2);
        return var3;
    }

    public static x i(int p0, k0 p1, j$e p2, int[] p3) {
        x$a var1 = x.p();
        if (0 >= p1.a) {
            // jump to target [offset 18]
        }
        new j$c(p0, p1, 0, p2, p3[idx]);
        x$a var6 = var1.h(new j$c(p0, p1, 0, p2, p3[idx]));
        x var7 = var1.k();
        return var7;
    }

    public int c() {
        return this.n0;
    }

    public int compareTo(Object p0) {
        int var1 = this.h(p0);
        return var1;
    }

    public boolean f(j$j p0) {
        boolean var1 = this.j(p0);
        return var1;
    }

    public int h(j$c p0) {
        int var1 = Integer.compare(this.o0, p0.o0);
        return var1;
    }

    public boolean j(j$c p0) {
        return 0;
    }
}
