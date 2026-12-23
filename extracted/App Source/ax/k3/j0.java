// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k3.j0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k3;

import java.util.List;

public final class j0 implements n {

    private final int a;
    private final int b;
    private final String c;
    private int d;
    private int e;
    private p f;
    private m0 g;

    public j0(int p0, int p1, String p2) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p2;
        return;
    }

    private void e(String p0) {
        m0 var1 = this.f.t(1024, 4);
        this.g = var1;
        new s$b();
        s$b var4 = new s$b().W(p0);
        s$b var5 = var4.y0(p0);
        s var6 = var5.P();
        var1.a(var6);
        this.f.o();
        new k0(-9223372036854775807L, 4);
        this.f.h(new k0(-9223372036854775807L, 4));
        this.e = 1;
        return;
    }

    private void f(o p0) {
        Object var1 = a.e(this.g);
        int var2 = var1.e(p0, 1024, 1);
        if (var2 != -1) {
            // jump to target [offset 21]
        }
        this.e = 2;
        this.g.d(0L, 1, 1, this.d, 0, 0);
        this.d = 0;
        return;
        this.d = this.d;
        return;
    }

    public void a(long p0, long p1) {
        if (r1 == null || r1 == 0) {
            // jump to target [offset 8]
        }
        if (this.e != 1) {
            // jump to target [offset 3]
        }
        return;
        this.e = 1;
        this.d = 0;
        return;
    }

    public void b(p p0) {
        this.f = p0;
        this.e(this.c);
        return;
    }

    public void c() {
        return;
    }

    public final n d() {
        return this;
    }

    public boolean g(o p0) {
        if (this.a == -1) {
            // jump to target [offset 8]
        }
        if (this.b == -1) {
            // jump to target [offset 4]
        }
        a.g(0);
        new a0(this.b);
        byte[] var9 = new a0(this.b).f();
        p0.n(var9, 0, this.b);
        int var11 = new a0(this.b).U();
        if (var11 != this.a) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int j(o p0, g0 p1) {
        if (this.e == 1) {
            // jump to target [offset 12]
        }
        if (this.e != 2) {
            // jump to target [offset 4]
        }
        return -1;
        u.k();
        return 0;
        this.f(0);
    }

    public final List k() {
        x var1 = x.z();
        return var1;
    }
}
