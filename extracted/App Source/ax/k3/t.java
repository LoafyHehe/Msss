// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k3.t (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k3;

import ax.j2.y;
import ax.m2.a0;
import java.util.List;

public final class t {

    public static boolean a(o p0) {
        new a0(4);
        byte[] var2 = new a0(4).f();
        p0.n(var2, 0, 4);
        long var4 = new a0(4).O();
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static int b(o p0) {
        p0.j();
        new a0(2);
        byte[] var3 = new a0(2).f();
        p0.n(var3, 0, 2);
        int var5 = new a0(2).U();
        if (2 != 16382) {
            // jump to target [offset 6]
        }
        p0.j();
        return var5;
        p0.j();
        a0 var12 = a0.a("First frame does not start with sync code.", 0);
        throw var12;
    }

    public static y c(o p0, boolean p1) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 4]
        }
        new b0();
        y var5 = new b0().a(p0, g.b);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 10]
        }
        int var9 = var5.e();
        if (var9 != null && var9 != 0) {
            // jump to target [offset 3]
        }
        return var5;
        return 0;
    }

    public static y d(o p0, boolean p1) {
        p0.j();
        long var2 = p0.e();
        y var3 = t.c(p0, p1);
        long var4 = p0.e();
        p0.k(var2);
        return var3;
    }

    public static boolean e(o p0, t$a p1) {
        p0.j();
        new z(new byte[4]);
        p0.n(new z(new byte[4]).a, 0, 4);
        boolean var4 = new z(new byte[4]).g();
        int var5 = new z(new byte[4]).h(7);
        int var6 = new z(new byte[4]).h(24);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 9]
        }
        v var10 = t.h(p0);
        p1.a = var10;
        return var4;
        if (p1.a == null || p1.a == 0) {
            // jump to target [offset 66]
        }
        if (var5 != 3) {
            // jump to target [offset 13]
        }
        v$a var19 = t.f(var10, var6);
        v var20 = p1.a.b(var19);
        p1.a = var20;
        return var4;
        if (var5 != 4) {
            // jump to target [offset 13]
        }
        List var26 = t.j(var20, var6);
        v var27 = p1.a.c(var26);
        p1.a = var27;
        return var4;
        if (var5 != 6) {
            // jump to target [offset 32]
        }
        new a0(var6);
        byte[] var34 = new a0(var6).f();
        var27.readFully(var34, 0, var6);
        new a0(var6).c0(4);
        a var37 = a.d(new a0(var6));
        x var38 = x.A(var37);
        v var39 = p1.a.a(var38);
        p1.a = var39;
        return var4;
        var39.k(var6);
        return var4;
        l.n();
        return 0;
    }

    private static v$a f(o p0, int p1) {
        new a0(p1);
        byte[] var2 = new a0(p1).f();
        p0.readFully(var2, 0, p1);
        v$a var4 = t.g(new a0(p1));
        return var4;
    }

    public static v$a g(a0 p0) {
        p0.c0(1);
        int var2 = p0.P();
        int var3 = p0.g();
        if (0 >= var2) {
            // jump to target [offset 36]
        }
        long var7 = p0.F();
        if (r10 != null && r10 != 0) {
            // jump to target [offset 11]
        }
        long[] var11 = Arrays.copyOf(new long[var2], 0);
        long[] var12 = Arrays.copyOf(new long[var2], 0);
        array[idx] = var7;
        long var14 = p0.F();
        array[idx] = var14;
        p0.c0(2);
        int var17 = p0.g();
        p0.c0(var17);
        new v$a(var11, var12);
        return new v$a(var11, var12);
    }

    private static v h(o p0) {
        p0.readFully(new byte[38], 0, 38);
        new v(new byte[38], 4);
        return new v(new byte[38], 4);
    }

    public static void i(o p0) {
        new a0(4);
        byte[] var2 = new a0(4).f();
        p0.readFully(var2, 0, 4);
        long var4 = new a0(4).O();
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return;
        a0 var9 = a0.a("Failed to read FLAC stream marker.", 0);
        throw var9;
    }

    private static List j(o p0, int p1) {
        new a0(p1);
        byte[] var2 = new a0(p1).f();
        p0.readFully(var2, 0, p1);
        new a0(p1).c0(4);
        p0$a var5 = p0.k(new a0(p1), 0, 0);
        List var6 = Arrays.asList(var5.b);
        return var6;
    }
}
