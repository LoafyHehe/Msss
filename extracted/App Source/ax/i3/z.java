// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i3.z (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i3;

import ax.j2.s0;
import ax.m2.f0;
import ax.m2.u;

final class z {

    private final z$a a;
    private final w b;
    private final w$a c;
    private final f0 d;
    private final f0 e;
    private final u f;
    private long g;
    private long h;
    private long i;
    private s0 j;
    private long k;

    public z(z$a p0, w p1) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new w$a();
        new Object().c = new w$a();
        new f0();
        new Object().d = new f0();
        new f0();
        new Object().e = new f0();
        new u();
        new Object().f = new u();
        new Object().g = -9223372036854775807L;
        new Object().j = s0.e;
        new Object().h = -9223372036854775807L;
        new Object().i = -9223372036854775807L;
        return;
    }

    private void a() {
        long var1 = this.f.f();
        this.a.b();
        return;
    }

    private static Object c(f0 p0) {
        int var1 = p0.l();
        if (var1 <= 0) {
            // jump to target [offset 4]
        }
        a.a(0);
        int var6 = p0.l();
        if (var6 <= 1) {
            // jump to target [offset 6]
        }
        Object var10 = p0.i();
        Object var11 = p0.i();
        Object var12 = a.e(var11);
        return var12;
    }

    private boolean e(long p0) {
        Object var1 = this.e.j(p0, r6);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 20]
        }
        long var5 = var1.longValue();
        if (r6 == null || r6 == 0) {
            // jump to target [offset 10]
        }
        long var9 = var1.longValue();
        this.k = var9;
        return 1;
        return 0;
    }

    private boolean f(long p0) {
        Object var1 = this.d.j(p0, r3);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 22]
        }
        boolean var5 = var1.equals(s0.e);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 14]
        }
        boolean var9 = var1.equals(this.j);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 6]
        }
        this.j = var1;
        return 1;
        return 0;
    }

    private void k(boolean p0) {
        long var1 = this.f.f();
        boolean var2 = this.f(var1, r5);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 9]
        }
        this.a.a(this.j);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 10]
        }
        long var10 = f.a.nanoTime();
        long var11 = this.c.g();
        boolean var12 = this.b.g();
        this.a.c(var10, r3, var1, r5, var12);
        return;
    }

    public void b() {
        this.f.b();
        this.g = -9223372036854775807L;
        this.h = -9223372036854775807L;
        this.i = -9223372036854775807L;
        int var5 = this.e.l();
        if (var5 <= 0) {
            // jump to target [offset 16]
        }
        Object var9 = z.c(this.e);
        long var10 = var9.longValue();
        this.k = var10;
        int var12 = this.d.l();
        if (var12 <= 0) {
            // jump to target [offset 17]
        }
        Object var16 = z.c(this.d);
        this.d.a(0L, r3, var16);
        return;
    }

    public boolean d() {
        if (r4 == null || r4 == 0) {
            // jump to target [offset 10]
        }
        if (r4 != null && r4 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void g(long p0) {
        this.f.a(p0, r3);
        this.g = p0;
        this.i = -9223372036854775807L;
        return;
    }

    public void h(int p0, long p1) {
        boolean var1 = this.f.e();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 10]
        }
        this.b.j(p0);
        this.k = p1;
        return;
        if (r4 != null && r4 != 0) {
            // jump to target [offset 5]
        }
        Long var11 = Long.valueOf(p1, r8);
        this.e.a(-4611686018427387904L, r1, var11);
        return;
    }

    public void i(int p0, int p1) {
        if (r5 != null && r5 != 0) {
            // jump to target [offset 5]
        }
        new s0(p0, p1);
        this.d.a(0L, r2, new s0(p0, p1));
        return;
    }

    public void j(long p0, long p1) {
        boolean var1 = this.f.e();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 79]
        }
        long var5 = this.f.d();
        boolean var6 = this.e(var5, r3);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 7]
        }
        this.b.j(2);
        int var11 = this.b.c(var5, r3, p0, r5, p1, r7, this.k, r9, 0, 0, this.c);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 33]
        }
        if (var11 == 1) {
            // jump to target [offset 31]
        }
        if (var11 == 2) {
            // jump to target [offset 23]
        }
        if (var11 == 3) {
            // jump to target [offset 20]
        }
        if (var11 == 4) {
            // jump to target [offset 14]
        }
        if (var11 != 5) {
            // jump to target [offset 3]
        }
        String var30 = String.valueOf(var11);
        d.u(var30);
        return;
        this.h = var5;
        this.h = var5;
        this.a();
        this.h = var5;
        if (var30 != null && var30 != 0) {
            // jump to target [offset 3]
        }
        this.k(0);
        return;
    }

    public void l() {
        if (r4 != null && r4 != 0) {
            // jump to target [offset 8]
        }
        this.g = -9223372036854775808L;
        this.h = -9223372036854775808L;
        this.i = -9223372036854775808L;
        return;
    }
}
