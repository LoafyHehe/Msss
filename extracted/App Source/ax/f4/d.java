// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f4.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f4;

import ax.k3.g0;
import ax.k3.n;
import ax.k3.o;
import ax.k3.p;
import ax.k3.r;
import ax.m2.a0;
import java.util.List;

public class d implements n {

    public static final r d;
    private p a;
    private i b;
    private boolean c;

    static {
        new c(0);
        d.d = new c(0);
        return;
    }

    public d() {
        new Object();
        return;
    }

    public static n[] e() {
        n[] var1 = d.f();
        return var1;
    }

    private static n[] f() {
        new d();
        array[idx] = new d();
        return new n[1];
    }

    private static a0 h(a0 p0) {
        p0.b0(0);
        return p0;
    }

    private boolean i(o p0) {
        new f();
        boolean var2 = new f().a(p0, 1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 83]
        }
        if (new f().b == 2) {
            // jump to target [offset 3]
        }
        int var9 = Math.min(new f().i, 8);
        new a0(var9);
        byte[] var11 = new a0(var9).f();
        p0.n(var11, 0, var9);
        a0 var13 = d.h(new a0(var9));
        boolean var14 = b.p(var13);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 10]
        }
        new b();
        this.b = new b();
        a0 var20 = d.h(new a0(var9));
        boolean var21 = j.r(var20);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 10]
        }
        new j();
        this.b = new j();
        a0 var27 = d.h(new a0(var9));
        boolean var28 = h.o(var27);
        if (var28 == null || var28 == 0) {
            // jump to target [offset 10]
        }
        new h();
        this.b = new h();
        return 1;
        return 0;
    }

    public void a(long p0, long p1) {
        if (this.b == null || this.b == 0) {
            // jump to target [offset 5]
        }
        this.b.m(p0, r3, p1, r5);
        return;
    }

    public void b(p p0) {
        this.a = p0;
        return;
    }

    public void c() {
        return;
    }

    public final n d() {
        return this;
    }

    public boolean g(o p0) {
        boolean var1 = this.i(p0);
        return var1;
        return 0;
    }

    public int j(o p0, g0 p1) {
        Object var1 = a.i(this.a);
        if (this.b != null && this.b != 0) {
            // jump to target [offset 20]
        }
        boolean var5 = this.i(p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 6]
        }
        p0.j();
        a0 var10 = a0.a("Failed to determine bitstream type", 0);
        throw var10;
        if (this.c != null && this.c != 0) {
            // jump to target [offset 24]
        }
        m0 var15 = this.a.t(0, 1);
        this.a.o();
        this.b.d(this.a, var15);
        this.c = 1;
        int var19 = this.b.g(var10, 0);
        return var19;
    }

    public final List k() {
        x var1 = x.z();
        return var1;
    }
}
