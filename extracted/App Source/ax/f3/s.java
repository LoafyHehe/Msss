// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f3.s (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f3;

import android.util.Pair;
import androidx.media3.exoplayer.a2;
import ax.c3.n1;
import ax.j2.i0;
import ax.j2.k0;

public abstract class s extends v {

    private s$a c;

    public s() {
        new v();
        return;
    }

    private static int n(a2[] p0, k0 p1, int[] p2, boolean p3) {
        if (0 >= r6) {
            // jump to target [offset 50]
        }
        if (0 >= p1.a) {
            // jump to target [offset 19]
        }
        s var7 = p1.b(0);
        int var8 = p0[idx].a(var7);
        int var9 = Math.max(0, var8);
        if (p2[idx] != null && p2[idx] != 0) {
            // jump to target [offset 4]
        }
        if (var9 > 0) {
            // jump to target [offset 10]
        }
        if (var9 != 0) {
            // jump to target [offset 11]
        }
        if (p3 == null || p3 == 0) {
            // jump to target [offset 9]
        }
        if (1 != null && 1 != 0) {
            // jump to target [offset 7]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        return 0;
    }

    private static int[] p(a2 p0, k0 p1) {
        if (0 >= p1.a) {
            // jump to target [offset 15]
        }
        s var4 = p1.b(0);
        int var5 = p0.a(var4);
        array[idx] = var5;
        return new int[p1.a];
    }

    private static int[] q(a2[] p0) {
        if (0 >= r0) {
            // jump to target [offset 13]
        }
        int var4 = p0[idx].y();
        array[idx] = var4;
        return new int[r0];
    }

    public final void i(Object p0) {
        this.c = p0;
        return;
    }

    public final w k(a2[] p0, n1 p1, d0$b p2, i0 p3) {
        if (0 >= r3) {
            // jump to target [offset 15]
        }
        array[idx] = new k0[p1.a];
        array[idx] = new int[][p1.a];
        int[] var6 = s.q(p0);
        if (0 >= p1.a) {
            // jump to target [offset 48]
        }
        k0 var10 = p1.c(0);
        if (var10.c != 5) {
            // jump to target [offset 4]
        }
        int var14 = s.n(p0, var10, new int[r1], 0);
        if (var14 != 5) {
            // jump to target [offset 7]
        }
        int[] var18 = s.p(p0[idx], var10);
        array[idx] = var10;
        array[idx] = var18;
        array[idx] = new int[r1][idx];
        if (0 >= 1) {
            // jump to target [offset 48]
        }
        Object[] var25 = l0.i1(new k0[][r3][idx], new int[r1][idx]);
        new n1(var25);
        array[idx] = new n1(var25);
        Object[] var28 = l0.i1(new int[][][r5][idx], new int[r1][idx]);
        array[idx] = var28;
        String var30 = p0[idx].getName();
        array[idx] = var30;
        int var32 = p0[idx].h();
        array[idx] = var32;
        Object[] var34 = l0.i1(new k0[][r3][idx], new int[r1][idx]);
        new n1(var34);
        new s$a(new String[1], new int[1], new n1[r0], var6, new int[][][r5], new n1(var34));
        Pair var37 = this.r(new s$a(new String[1], new int[1], new n1[r0], var6, new int[][][r5], new n1(var34)), new int[][][r5], var6, p2, p3);
        n0 var38 = u.a(new s$a(new String[1], new int[1], new n1[r0], var6, new int[][][r5], new n1(var34)), var37.second);
        new w(var37.first, var37.second, var38, new s$a(new String[1], new int[1], new n1[r0], var6, new int[][][r5], new n1(var34)));
        return new w(var37.first, var37.second, var38, new s$a(new String[1], new int[1], new n1[r0], var6, new int[][][r5], new n1(var34)));
    }

    public final s$a o() {
        return this.c;
    }

    public abstract Pair r(s$a p0, int[][][] p1, int[] p2, d0$b p3, i0 p4);
}
