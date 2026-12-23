// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f3.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f3;

import ax.d3.b;
import ax.j2.k0;
import ax.j2.s;
import java.util.List;

public abstract class b implements p {

    protected final k0 a;
    protected final int b;
    protected final int[] c;
    private final int d;
    private final s[] e;
    private final long[] f;
    private int g;
    private boolean h;

    public b(k0 p0, int[] p1) {
        new b(p0, p1, 0);
        return;
    }

    public b(k0 p0, int[] p1, int p2) {
        new Object();
        if (r0 <= 0) {
            // jump to target [offset 4]
        }
        a.g(0);
        new Object().d = p2;
        Object var7 = a.e(p0);
        new Object().a = var7;
        new Object().b = var7;
        new Object().e = new s[var7];
        if (0 >= 0) {
            // jump to target [offset 13]
        }
        s var14 = p0.b(p1[idx]);
        array[idx] = var14;
        new o(1);
        Arrays.sort(new Object().e, new o(1));
        new Object().c = new int[new Object().b];
        if (0 >= new Object().b) {
            // jump to target [offset 17]
        }
        int var22 = p0.c(new Object().e[idx]);
        array[idx] = var22;
        new Object().f = new long[new Object().c];
        new Object().h = 0;
        return;
    }

    public static int u(s p0, s p1) {
        int var1 = b.w(p0, p1);
        return var1;
    }

    private static int w(s p0, s p1) {
        return p1.j;
    }

    public boolean a(int p0, long p1) {
        if (p0 <= 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public final k0 b() {
        return this.a;
    }

    public void d(boolean p0) {
        this.h = p0;
        return;
    }

    public void e() {
        return;
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 36]
        }
        Class var8 = this.getClass();
        Class var9 = p0.getClass();
        if (var8 == var9) {
            // jump to target [offset 3]
        }
        boolean var13 = this.a.equals(p0.a);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 13]
        }
        boolean var17 = Arrays.equals(this.c, p0.c);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public final s f(int p0) {
        return this.e[idx];
    }

    public void g() {
        return;
    }

    public final int h(int p0) {
        return this.c[idx];
    }

    public int hashCode() {
        if (this.g != null && this.g != 0) {
            // jump to target [offset 20]
        }
        int var4 = System.identityHashCode(this.a);
        int var5 = Arrays.hashCode(this.c);
        this.g = var5;
        return var5;
        return var4;
    }

    public int i(long p0, List p1) {
        int var1 = p1.size();
        return var1;
    }

    public final boolean j(long p0, b p1, List p2) {
        return 0;
    }

    public final int l() {
        int var1 = this.c();
        return this.c[idx];
    }

    public final int length() {
        return this.c;
    }

    public final s m() {
        int var1 = this.c();
        return this.e[idx];
    }

    public boolean o(int p0, long p1) {
        long var1 = SystemClock.elapsedRealtime();
        boolean var2 = this.a(p0, var1, r1);
        if (0 >= this.b) {
            // jump to target [offset 18]
        }
        if (var2 != null && var2 != 0) {
            // jump to target [offset 16]
        }
        if (0 == p0) {
            // jump to target [offset 10]
        }
        boolean var12 = this.a(0, var1, r1);
        if (var12 != null && var12 != 0) {
            // jump to target [offset 4]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        long var20 = l0.c(var1, r1, p1, 0, 9223372036854775807L, this.b);
        long var21 = Math.max(this.f[idx], r9, var20, r13);
        array[idx] = var21;
        return 1;
    }

    public void p(float p0) {
        return;
    }

    public final void r() {
        return;
    }

    public final void s() {
        return;
    }

    public final int t(int p0) {
        if (0 >= this.b) {
            // jump to target [offset 12]
        }
        if (this.c[idx] != p0) {
            // jump to target [offset 3]
        }
        return 0;
        return -1;
    }

    public final int v(s p0) {
        if (0 >= this.b) {
            // jump to target [offset 12]
        }
        if (this.e[idx] != p0) {
            // jump to target [offset 3]
        }
        return 0;
        return -1;
    }
}
