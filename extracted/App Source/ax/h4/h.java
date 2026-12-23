// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.h4.h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.h4;

import ax.m2.j;

public class h {

    private static int a(j p0, long p1) {
        if (r2 != null && r2 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        int var5 = 0.c(p1, r6);
        if (var5 != -1) {
            // jump to target [offset 6]
        }
        int var9 = 0.h();
        if (var9 <= 0) {
            // jump to target [offset 13]
        }
        long var13 = 0.f(r2);
        if (0 != null && 0 != 0) {
            // jump to target [offset 3]
        }
        return var9;
    }

    private static void b(j p0, int p1, j p2) {
        long var1 = p0.f(p1);
        List var2 = p0.g(var1, r3);
        boolean var3 = var2.isEmpty();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 3]
        }
        int var7 = p0.h();
        if (p1 == var7) {
            // jump to target [offset 28]
        }
        long var11 = p0.f(var7);
        long var12 = p0.f(p1);
        if (var7 <= 0) {
            // jump to target [offset 10]
        }
        new d(var2, var1, r3, var11, r5);
        p2.accept(new d(var2, var1, r3, var11, r5));
        return;
        u.k();
        return;
    }

    public static void c(j p0, q$b p1, j p2) {
        int var1 = h.a(p0, p1.a, r1);
        if (r6 == null || r6 == 0) {
            // jump to target [offset 42]
        }
        int var5 = p0.h();
        if (var1 >= var5) {
            // jump to target [offset 36]
        }
        List var9 = p0.g(p1.a, r2);
        long var10 = p0.f(var1);
        boolean var11 = var9.isEmpty();
        if (var11 != null && var11 != 0) {
            // jump to target [offset 20]
        }
        if (var11 >= 0) {
            // jump to target [offset 14]
        }
        new d(var9, p1.a, r9, r10, r11);
        p2.accept(new d(var9, p1.a, r9, r10, r11));
        int var20 = p0.h();
        if (var1 >= var20) {
            // jump to target [offset 8]
        }
        h.b(p0, var1, p2);
        if (p1.b == null || p1.b == 0) {
            // jump to target [offset 42]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 4]
        }
        if (0 >= var1) {
            // jump to target [offset 8]
        }
        h.b(p0, 0, p2);
        if (0 == null || 0 == 0) {
            // jump to target [offset 28]
        }
        List var38 = p0.g(p1.a, p1.b);
        long var39 = p0.f(var1);
        long var40 = p0.f(var1);
        new d(var38, var39, r9, r10, r11);
        p2.accept(new d(var38, var39, r9, r10, r11));
        return;
    }
}
