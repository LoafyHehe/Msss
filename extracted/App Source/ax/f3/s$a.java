// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f3.s$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f3;

import ax.c3.n1;

public final class s$a {

    private final int a;
    private final String[] b;
    private final int[] c;
    private final n1[] d;
    private final int[] e;
    private final int[][][] f;
    private final n1 g;

    public s$a(String[] p0, int[] p1, n1[] p2, int[] p3, int[][][] p4, n1 p5) {
        new Object();
        new Object().b = p0;
        new Object().c = p1;
        new Object().d = p2;
        new Object().f = p4;
        new Object().e = p3;
        new Object().g = p5;
        new Object().a = p0;
        return;
    }

    public int a(int p0, int p1, boolean p2) {
        k0 var1 = this.d[idx].c(p1);
        if (0 >= var1.a) {
            // jump to target [offset 22]
        }
        int var5 = this.h(p0, p1, 0);
        if (var5 == 4) {
            // jump to target [offset 7]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 10]
        }
        if (var5 != 3) {
            // jump to target [offset 7]
        }
        array[idx] = 0;
        int[] var16 = Arrays.copyOf(new int[var1.a], var5);
        int var17 = this.b(p0, p1, var16);
        return var17;
    }

    public int b(int p0, int p1, int[] p2) {
        if (0 >= r5) {
            // jump to target [offset 49]
        }
        k0 var4 = this.d[idx].c(p1);
        s var5 = var4.b(p2[idx]);
        if (0 != null && 0 != 0) {
            // jump to target [offset 4]
        }
        boolean var9 = Objects.equals(var5.o, var5.o);
        int var10 = Math.min(16, this.f[idx][idx][idx]);
        if (0 == null || 0 == 0) {
            // jump to target [offset 11]
        }
        int var14 = Math.min(var10, this.e[idx]);
        return var14;
        return var10;
    }

    public int c(int p0, int p1, int p2) {
        return this.f[idx][idx][idx];
    }

    public int d() {
        return this.a;
    }

    public int e(int p0) {
        if (0 >= this.f) {
            // jump to target [offset 42]
        }
        if (0 >= r5) {
            // jump to target [offset 33]
        }
        if (this.f[idx][idx][idx] == null || this.f[idx][idx][idx] == 0) {
            // jump to target [offset 19]
        }
        if (this.f[idx][idx][idx] == 1) {
            // jump to target [offset 17]
        }
        if (this.f[idx][idx][idx] == 2) {
            // jump to target [offset 14]
        }
        if (this.f[idx][idx][idx] == 3) {
            // jump to target [offset 10]
        }
        if (this.f[idx][idx][idx] != 4) {
            // jump to target [offset 3]
        }
        return 3;
        u.k();
        return 0;
        int var25 = Math.max(0, 2);
        return var25;
    }

    public int f(int p0) {
        return this.c[idx];
    }

    public n1 g(int p0) {
        return this.d[idx];
    }

    public int h(int p0, int p1, int p2) {
        int var1 = this.c(p0, p1, p2);
        return var1;
    }

    public int i(int p0) {
        if (0 >= this.a) {
            // jump to target [offset 19]
        }
        if (this.c[idx] != p0) {
            // jump to target [offset 10]
        }
        int var7 = this.e(0);
        int var8 = Math.max(0, var7);
        return var8;
    }

    public n1 j() {
        return this.g;
    }
}
