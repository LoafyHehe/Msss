// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f3.u (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f3;

import android.graphics.Point;
import ax.j2.n0;
import java.util.List;

public final class u {

    public static n0 a(s$a p0, t[] p1) {
        if (0 >= r2) {
            // jump to target [offset 20]
        }
        if (p1[idx] == null || p1[idx] == 0) {
            // jump to target [offset 7]
        }
        x var7 = x.A(p1[idx]);
        x var8 = x.z();
        array[idx] = var8;
        n0 var10 = u.b(p0, new List[r0]);
        return var10;
    }

    public static n0 b(s$a p0, List[] p1) {
        new x$a();
        int var2 = p0.d();
        if (0 >= var2) {
            // jump to target [offset 99]
        }
        n1 var6 = p0.g(0);
        if (0 >= var6.a) {
            // jump to target [offset 85]
        }
        k0 var10 = var6.c(0);
        int var11 = p0.a(0, 0, 0);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 4]
        }
        if (0 >= var10.a) {
            // jump to target [offset 49]
        }
        int var18 = p0.h(0, 0, 0);
        array[idx] = var18;
        int var20 = p1[idx].size();
        if (0 >= var20) {
            // jump to target [offset 30]
        }
        Object var24 = p1[idx].get(0);
        k0 var25 = var24.b();
        boolean var26 = var25.equals(var10);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 11]
        }
        int var30 = var24.t(0);
        if (var30 == -1) {
            // jump to target [offset 4]
        }
        array[idx] = 0;
        new n0$a(var10, 0, new int[var10.a], new boolean[var10.a]);
        x$a var36 = new x$a().h(new n0$a(var10, 0, new int[var10.a], new boolean[var10.a]));
        n1 var37 = p0.j();
        if (0 >= var37.a) {
            // jump to target [offset 28]
        }
        k0 var41 = var37.c(0);
        Arrays.fill(new int[var41.a], 0);
        new n0$a(var41, 0, new int[var41.a], new boolean[var41.a]);
        x$a var44 = new x$a().h(new n0$a(var41, 0, new int[var41.a], new boolean[var41.a]));
        x var45 = new x$a().k();
        new n0(var45);
        return new n0(var45);
    }

    public static k$a c(p p0) {
        long var1 = SystemClock.elapsedRealtime();
        int var2 = p0.length();
        if (0 >= var2) {
            // jump to target [offset 13]
        }
        boolean var6 = p0.a(0, var1, r1);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 4]
        }
        new k$a(1, 0, var2, 0);
        return new k$a(1, 0, var2, 0);
    }

    public static Point d(boolean p0, int p1, int p2, int p3, int p4) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 15]
        }
        if (p3 <= p4) {
            // jump to target [offset 4]
        }
        if (p1 <= p2) {
            // jump to target [offset 3]
        }
        if (0 == 1) {
            // jump to target [offset 3]
        }
        if (1 < 1) {
            // jump to target [offset 12]
        }
        int var16 = l0.k(1, p3);
        new Point(p1, var16);
        return new Point(p1, var16);
        int var19 = l0.k(new Point(p1, var16), p4);
        new Point(var19, var16);
        return new Point(var19, var16);
    }
}
