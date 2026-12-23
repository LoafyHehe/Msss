// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.h4.m (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.h4;

import ax.j2.s;
import ax.k3.g0;
import ax.k3.m0;
import ax.k3.n;
import ax.k3.o;
import ax.k3.p;
import ax.m2.a0;
import java.util.List;

public class m implements n {

    private final q a;
    private final c b;
    private final s c;
    private final List d;
    private final a0 e;
    private byte[] f;
    private m0 g;
    private int h;
    private int i;
    private long[] j;
    private long k;

    public m(q p0, s p1) {
        new Object();
        new Object().a = p0;
        new c();
        new Object().b = new c();
        new Object().f = l0.f;
        new a0();
        new Object().e = new a0();
        if (p1 == null || p1 == 0) {
            // jump to target [offset 31]
        }
        s$b var11 = p1.b();
        s$b var12 = var11.y0("application/x-media3-cues");
        s$b var13 = var12.U(p1.o);
        int var14 = p0.c();
        s$b var15 = var13.Y(var14);
        s var16 = var15.P();
        new Object().c = 0;
        new ArrayList();
        new Object().d = new ArrayList();
        new Object().i = 0;
        new Object().j = l0.g;
        new Object().k = -9223372036854775807L;
        return;
    }

    public static void e(m p0, d p1) {
        p0.f(p1);
        return;
    }

    private void f(d p0) {
        byte[] var1 = this.b.a(p0.a, p0.c, r6);
        new m$b(p0.b, r2, var1, 0);
        boolean var3 = this.d.add(new m$b(p0.b, r2, var1, 0));
        if (p0.c == null || p0.c == 0) {
            // jump to target [offset 10]
        }
        if (p0 < 0) {
            // jump to target [offset 3]
        }
        return;
        this.n(new m$b(p0.b, r2, var1, 0));
        return;
    }

    private void h() {
        if (r4 == null || r4 == 0) {
            // jump to target [offset 10]
        }
        q$b var4 = q$b.c(this.k, r1);
        q$b var5 = q$b.b();
        new e(this, 3);
        this.a.b(this.f, 0, this.h, var4, new e(this, 3));
        Collections.sort(this.d);
        int var9 = this.d.size();
        this.j = new long[var9];
        int var11 = this.d.size();
        if (0 >= var11) {
            // jump to target [offset 21]
        }
        Object var15 = this.d.get(0);
        long var16 = m$b.c(var15);
        array[idx] = var16;
        this.f = l0.f;
        return;
        a0 var20 = a0.a("SubtitleParser failed.", l0.f);
        throw var20;
    }

    private boolean i(o p0) {
        if (r1 != this.h) {
            // jump to target [offset 11]
        }
        byte[] var4 = Arrays.copyOf(this.f, r1);
        this.f = var4;
        int var6 = p0.read(var4, this.h, this.h);
        if (var6 == -1) {
            // jump to target [offset 7]
        }
        this.h = this.h;
        long var11 = p0.getLength();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 9]
        }
        if (this.h == null || this.h == 0) {
            // jump to target [offset 4]
        }
        if (var6 != -1) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private boolean l(o p0) {
        long var1 = p0.getLength();
        if (r4 == null || r4 == 0) {
            // jump to target [offset 11]
        }
        long var5 = p0.getLength();
        int var6 = f.e(var5, r1);
        int var7 = p0.g(1024);
        if (var7 != -1) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private void m() {
        if (r4 != null && r4 != 0) {
            // jump to target [offset 4]
        }
        int var4 = l0.h(this.j, 0, r1, 1, 1);
        int var5 = this.d.size();
        if (var4 >= var5) {
            // jump to target [offset 16]
        }
        Object var9 = this.d.get(var4);
        this.n(var9);
        return;
    }

    private void n(m$b p0) {
        Object var1 = a.i(this.g);
        byte[] var2 = m$b.f(p0);
        byte[] var3 = m$b.f(p0);
        this.e.Y(var3);
        this.g.g(this.e, r5);
        long var6 = m$b.c(p0);
        this.g.d(var6, r3, 1, r5, 0, 0);
        return;
    }

    public void a(long p0, long p1) {
        if (this.i == null || this.i == 0) {
            // jump to target [offset 7]
        }
        if (this.i == 5) {
            // jump to target [offset 4]
        }
        a.g(0);
        this.k = p1;
        if (this.i != 2) {
            // jump to target [offset 5]
        }
        this.i = 1;
        if (this.i != 4) {
            // jump to target [offset 5]
        }
        this.i = 3;
        return;
    }

    public void b(p p0) {
        if (this.i != null && this.i != 0) {
            // jump to target [offset 4]
        }
        a.g(0);
        m0 var5 = p0.t(0, 3);
        this.g = var5;
        if (this.c == null || this.c == 0) {
            // jump to target [offset 31]
        }
        var5.a(this.c);
        p0.o();
        array[idx] = 0L;
        array[idx] = 0L;
        new c0(new long[1], new long[1], -9223372036854775807L, r5);
        p0.h(new c0(new long[1], new long[1], -9223372036854775807L, r5));
        this.i = 1;
        return;
    }

    public void c() {
        if (this.i != 5) {
            // jump to target [offset 3]
        }
        return;
        this.a.reset();
        this.i = 5;
        return;
    }

    public final n d() {
        return this;
    }

    public boolean g(o p0) {
        return 1;
    }

    public int j(o p0, g0 p1) {
        if (this.i == null || this.i == 0) {
            // jump to target [offset 7]
        }
        if (this.i == 5) {
            // jump to target [offset 4]
        }
        a.g(0);
        if (this.i != 1) {
            // jump to target [offset 37]
        }
        long var11 = p0.getLength();
        if (this.i == null || this.i == 0) {
            // jump to target [offset 11]
        }
        long var15 = p0.getLength();
        int var16 = f.e(var15, r4);
        if (1024 <= this.f) {
            // jump to target [offset 6]
        }
        this.f = new byte[1024];
        this.h = 0;
        this.i = 2;
        if (2 != 2) {
            // jump to target [offset 13]
        }
        boolean var26 = this.i(p0);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 7]
        }
        this.h();
        this.i = 4;
        if (this.i != 3) {
            // jump to target [offset 13]
        }
        boolean var35 = this.l(p0);
        if (var35 == null || var35 == 0) {
            // jump to target [offset 7]
        }
        this.m();
        this.i = 4;
        if (this.i != 4) {
            // jump to target [offset 4]
        }
        return -1;
        return 0;
    }

    public final List k() {
        x var1 = x.z();
        return var1;
    }
}
