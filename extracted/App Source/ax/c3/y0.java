// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.y0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import ax.g3.b;
import ax.j2.h;
import ax.m2.a0;
import ax.p2.g;
import java.nio.ByteBuffer;

class y0 {

    private final b a;
    private final int b;
    private final a0 c;
    private y0$a d;
    private y0$a e;
    private y0$a f;
    private long g;

    public y0(b p0) {
        new Object();
        new Object().a = p0;
        int var3 = p0.e();
        new Object().b = var3;
        new a0(32);
        new Object().c = new a0(32);
        new y0$a(0L, r2, var3);
        new Object().d = new y0$a(0L, r2, var3);
        new Object().e = new y0$a(0L, r2, var3);
        new Object().f = new y0$a(0L, r2, var3);
        return;
    }

    private void a(y0$a p0) {
        if (p0.c != null && p0.c != 0) {
            // jump to target [offset 3]
        }
        return;
        this.a.d(p0);
        y0$a var6 = p0.b();
        return;
    }

    private static y0$a d(y0$a p0, long p1) {
        if (r2 < 0) {
            // jump to target [offset 5]
        }
        return p0.d;
    }

    private void g(int p0) {
        this.g = this.g;
        if (r4 != null && r4 != 0) {
            // jump to target [offset 6]
        }
        this.f = this.f.d;
        return;
    }

    private int h(int p0) {
        if (this.f.c != null && this.f.c != 0) {
            // jump to target [offset 22]
        }
        a var4 = this.a.a();
        new y0$a(this.f.b, r4, this.b);
        this.f.c(var4, new y0$a(this.f.b, r4, this.b));
        int var7 = Math.min(p0, var4);
        return var7;
    }

    private static y0$a i(y0$a p0, long p1, ByteBuffer p2, int p3) {
        y0$a var1 = y0.d(p0, p1, r5);
        if (p3 <= 0) {
            // jump to target [offset 33]
        }
        int var5 = Math.min(p3, r1);
        int var6 = var1.e(p1, r5);
        ByteBuffer var7 = p2.put(var1.c.a, var6, var5);
        if (var6 != null && var6 != 0) {
            // jump to target [offset -28]
        }
        return var1.d;
    }

    private static y0$a j(y0$a p0, long p1, byte[] p2, int p3) {
        y0$a var1 = y0.d(p0, p1, r7);
        if (p3 <= 0) {
            // jump to target [offset 35]
        }
        int var5 = Math.min(p3, r2);
        int var6 = var1.e(p1, r7);
        System.arraycopy(var1.c.a, var6, p2, r4, var5);
        if (var6 != null && var6 != 0) {
            // jump to target [offset -30]
        }
        return var1.d;
    }

    private static y0$a k(y0$a p0, g p1, a1$b p2, a0 p3) {
        p3.X(1);
        byte[] var2 = p3.f();
        y0$a var3 = y0.j(p0, p2.b, r3, var2, 1);
        byte[] var4 = p3.f();
        if (r8 == null || r8 == 0) {
            // jump to target [offset 4]
        }
        if (p1.Y.a != null && p1.Y.a != 0) {
            // jump to target [offset 9]
        }
        p1.Y.a = new byte[16];
        Arrays.fill(new byte[16], 0);
        y0$a var13 = y0.j(var3, p2.b, r3, p1.Y.a, var4[idx]);
        if (0 == null || 0 == 0) {
            // jump to target [offset 23]
        }
        p3.X(2);
        byte[] var18 = p3.f();
        y0$a var19 = y0.j(var13, p2.b, r3, var18, 2);
        int var20 = p3.U();
        if (p1.Y.d == null || p1.Y.d == 0) {
            // jump to target [offset 8]
        }
        if (var18 >= 1) {
            // jump to target [offset 3]
        }
        if (p1.Y.e == null || p1.Y.e == 0) {
            // jump to target [offset 8]
        }
        if (var18 >= 1) {
            // jump to target [offset 3]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 37]
        }
        p3.X(new int[1]);
        byte[] var37 = p3.f();
        y0$a var38 = y0.j(var19, p2.b, r3, var37, new int[1]);
        p3.b0(0);
        if (0 >= 1) {
            // jump to target [offset 29]
        }
        int var43 = p3.U();
        array[idx] = var43;
        int var45 = p3.Q();
        array[idx] = var45;
        array[idx] = 0;
        array[idx] = p2.a;
        Object var49 = l0.i(p2.c);
        p1.Y.c(1, p1.Y.d, p1.Y.e, var49.b, p1.Y.a, var49.a, var49.c, var49.d);
        p2.b = p2.b;
        p2.a = p2.a;
        return var38;
    }

    private static y0$a l(y0$a p0, g p1, a1$b p2, a0 p3) {
        boolean var1 = p1.w();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 6]
        }
        y0$a var5 = y0.k(p0, p1, p2, p3);
        boolean var6 = p1.m();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 68]
        }
        p3.X(4);
        byte[] var11 = p3.f();
        y0$a var12 = y0.j(var5, p2.b, r2, var11, 4);
        int var13 = p3.Q();
        p2.b = p2.b;
        p2.a = p2.a;
        p1.u(var13);
        y0$a var17 = y0.i(var12, p2.b, p2.a, p1.Z, var13);
        p2.b = p2.b;
        p2.a = p2.a;
        p1.y(p2.a);
        y0$a var21 = y0.i(var17, p2.b, p2.a, p1.p0, p2.a);
        return var21;
        p1.p0.u(p2.a.a);
        y0$a var24 = y0.i(var21, p2.a.b, p2.a, p1.p0.Z, p2.a.a);
        return var24;
    }

    public void b(long p0) {
        if (r2 != null && r2 != 0) {
            // jump to target [offset 3]
        }
        if (r3 < 0) {
            // jump to target [offset 18]
        }
        this.a.c(this.d.c);
        y0$a var8 = this.d.b();
        this.d = var8;
        if (r3 >= 0) {
            // jump to target [offset 4]
        }
        this.e = var8;
        return;
    }

    public void c(long p0) {
        if (r2 > 0) {
            // jump to target [offset 4]
        }
        a.a(0);
        this.g = p0;
        if (r2 == null || r2 == 0) {
            // jump to target [offset 61]
        }
        if (r3 != null && r3 != 0) {
            // jump to target [offset 3]
        }
        if (r3 <= 0) {
            // jump to target [offset 4]
        }
        Object var15 = a.e(this.d.d);
        this.a(var15);
        new y0$a(this.d.d.b, r2, this.b);
        this.d.d.d = new y0$a(this.d.d.b, r2, this.b);
        if (r5 != null && r5 != 0) {
            // jump to target [offset 3]
        }
        this.f = new y0$a(this.d.d.b, r2, this.b);
        if (this.e != var15) {
            // jump to target [offset 4]
        }
        this.e = new y0$a(this.d.d.b, r2, this.b);
        return;
        this.a(this.d);
        new y0$a(this.g, this.g, this.b);
        this.d = new y0$a(this.g, this.g, this.b);
        this.e = new y0$a(this.g, this.g, this.b);
        this.f = new y0$a(this.g, this.g, this.b);
        return;
    }

    public long e() {
        return this.g;
    }

    public void f(g p0, a1$b p1) {
        y0$a var1 = y0.l(this.e, p0, p1, this.c);
        return;
    }

    public void m(g p0, a1$b p1) {
        y0$a var1 = y0.l(this.e, p0, p1, this.c);
        this.e = var1;
        return;
    }

    public void n() {
        this.a(this.d);
        this.d.d(0L, r3, this.b);
        this.e = this.d;
        this.f = this.d;
        this.g = 0L;
        this.a.b();
        return;
    }

    public void o() {
        this.e = this.d;
        return;
    }

    public int p(h p0, int p1, boolean p2) {
        int var1 = this.h(p1);
        int var2 = this.f.e(this.g, r3);
        int var3 = p0.read(this.f.c.a, var2, var1);
        if (var3 != -1) {
            // jump to target [offset 10]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 3]
        }
        return -1;
        b.i();
        return 0;
        this.g(0);
        return 0;
    }

    public void q(a0 p0, int p1) {
        if (p1 <= 0) {
            // jump to target [offset 26]
        }
        int var4 = this.h(p1);
        int var5 = this.f.e(this.g, r4);
        p0.q(this.f.c.a, var5, var4);
        this.g(var4);
        return;
    }
}
