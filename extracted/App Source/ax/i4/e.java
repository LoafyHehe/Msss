// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i4.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i4;

import ax.h4.j;
import ax.h4.k;
import ax.h4.n;
import ax.h4.o;
import java.util.ArrayDeque;

abstract class e implements k {

    private final ArrayDeque a;
    private final ArrayDeque b;
    private final ArrayDeque c;
    private e$b d;
    private long e;
    private long f;
    private long g;

    public e() {
        new Object();
        new ArrayDeque();
        new Object().a = new ArrayDeque();
        if (0 >= 10) {
            // jump to target [offset 16]
        }
        new e$b(0);
        boolean var8 = new Object().a.add(new e$b(0));
        new ArrayDeque();
        new Object().b = new ArrayDeque();
        if (0 >= 2) {
            // jump to target [offset 20]
        }
        new d(new Object());
        new e$c(new d(new Object()));
        boolean var16 = new Object().b.add(new e$c(new d(new Object())));
        new ArrayDeque();
        new Object().c = new ArrayDeque();
        new Object().g = -9223372036854775807L;
        return;
    }

    private void p(e$b p0) {
        p0.j();
        boolean var2 = this.a.add(p0);
        return;
    }

    public Object a() {
        o var1 = this.k();
        return var1;
    }

    public final void b(long p0) {
        this.g = p0;
        return;
    }

    public void c() {
        return;
    }

    public void e(long p0) {
        this.e = p0;
        return;
    }

    public Object f() {
        n var1 = this.j();
        return var1;
    }

    public void flush() {
        this.f = 0L;
        this.e = 0L;
        boolean var3 = this.c.isEmpty();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 20]
        }
        Object var7 = this.c.poll();
        Object var8 = l0.i(var7);
        this.p(var8);
        if (this.d == null || this.d == 0) {
            // jump to target [offset 8]
        }
        this.p(this.d);
        this.d = 0;
        return;
    }

    public void g(Object p0) {
        this.o(p0);
        return;
    }

    public abstract j h();

    public abstract void i(n p0);

    public n j() {
        if (this.d != null && this.d != 0) {
            // jump to target [offset 4]
        }
        a.g(0);
        boolean var5 = this.a.isEmpty();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 4]
        }
        return 0;
        Object var10 = this.a.pollFirst();
        this.d = var10;
        return var10;
    }

    public o k() {
        boolean var1 = this.b.isEmpty();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var6 = this.c.isEmpty();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 112]
        }
        Object var10 = this.c.peek();
        Object var11 = l0.i(var10);
        if (var11 > 0) {
            // jump to target [offset 90]
        }
        Object var15 = this.c.poll();
        Object var16 = l0.i(var15);
        boolean var17 = var16.n();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 24]
        }
        Object var21 = this.b.pollFirst();
        Object var22 = l0.i(var21);
        var22.i(4);
        this.p(var16);
        return var22;
        this.i(var16);
        boolean var27 = this.n();
        if (var27 == null || var27 == 0) {
            // jump to target [offset 35]
        }
        j var31 = this.h();
        Object var32 = this.b.pollFirst();
        Object var33 = l0.i(var32);
        var33.u(var16.o0, r5, var31, 9223372036854775807L, r8);
        this.p(var16);
        return var33;
        this.p(var16);
        return var33;
    }

    public final o l() {
        Object var1 = this.b.pollFirst();
        return var1;
    }

    public final long m() {
        return this.e;
    }

    public abstract boolean n();

    public void o(n p0) {
        if (p0 != this.d) {
            // jump to target [offset 4]
        }
        a.a(0);
        boolean var5 = p0.n();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 29]
        }
        if (r4 == null || r4 == 0) {
            // jump to target [offset 21]
        }
        if (r6 == null || r6 == 0) {
            // jump to target [offset 10]
        }
        if (-9223372036854775807L >= 0) {
            // jump to target [offset 6]
        }
        this.p(p0);
        this.f = 1L;
        long var20 = e$b.z(p0, this.f, r1);
        boolean var21 = this.c.add(p0);
        this.d = 0;
        return;
    }

    public void q(o p0) {
        p0.j();
        boolean var2 = this.b.add(p0);
        return;
    }
}
