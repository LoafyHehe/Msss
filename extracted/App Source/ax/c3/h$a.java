// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.h$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import ax.v2.k;
import java.io.IOException;

final class h$a implements l0, k {

    private l0$a X;
    private k$a Y;
    final h Z;
    private final Object q;

    public h$a(h p0, Object p1) {
        this.Z = p0;
        new Object();
        l0$a var3 = p0.u(0);
        new Object().X = var3;
        k$a var5 = p0.s(0);
        new Object().Y = var5;
        new Object().q = p1;
        return;
    }

    private boolean a(int p0, d0$b p1) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 14]
        }
        d0$b var4 = this.Z.E(this.q, p1);
        if (var4 != null && var4 != 0) {
            // jump to target [offset 5]
        }
        return 0;
        int var9 = this.Z.G(this.q, 0);
        if (this.X.a != var9) {
            // jump to target [offset 10]
        }
        boolean var13 = Objects.equals(this.X.b, 0);
        if (var13 != null && var13 != 0) {
            // jump to target [offset 10]
        }
        l0$a var17 = this.Z.t(var9, 0);
        this.X = var17;
        if (this.Y.a != var9) {
            // jump to target [offset 10]
        }
        boolean var22 = Objects.equals(this.Y.b, 0);
        if (var22 != null && var22 != 0) {
            // jump to target [offset 10]
        }
        k$a var26 = this.Z.r(var9, 0);
        this.Y = var26;
        return 1;
    }

    private b0 b(b0 p0, d0$b p1) {
        long var1 = this.Z.F(this.q, p0.f, r6, p1);
        long var2 = this.Z.F(this.q, p0.g, r6, p1);
        if (this.q != null && this.q != 0) {
            // jump to target [offset 9]
        }
        if (this.q != null && this.q != 0) {
            // jump to target [offset 3]
        }
        return p0;
        new b0(p0.a, p0.b, p0.c, p0.d, p0.e, var1, r14, var2, r16);
        return new b0(p0.a, p0.b, p0.c, p0.d, p0.e, var1, r14, var2, r16);
    }

    public void H(int p0, d0$b p1, y p2, b0 p3, int p4) {
        boolean var1 = this.a(p0, p1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 11]
        }
        b0 var5 = this.b(p3, p1);
        this.X.D(p2, var5, p4);
        return;
    }

    public void K(int p0, d0$b p1, y p2, b0 p3) {
        boolean var1 = this.a(p0, p1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 11]
        }
        b0 var5 = this.b(p3, p1);
        this.X.u(p2, var5);
        return;
    }

    public void M(int p0, d0$b p1, y p2, b0 p3) {
        boolean var1 = this.a(p0, p1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 11]
        }
        b0 var5 = this.b(p3, p1);
        this.X.x(p2, var5);
        return;
    }

    public void V(int p0, d0$b p1) {
        boolean var1 = this.a(p0, p1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        this.Y.h();
        return;
    }

    public void Z(int p0, d0$b p1, y p2, b0 p3, IOException p4, boolean p5) {
        boolean var1 = this.a(p0, p1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 11]
        }
        b0 var5 = this.b(p3, p1);
        this.X.A(p2, var5, p4, p5);
        return;
    }

    public void b0(int p0, d0$b p1, b0 p2) {
        boolean var1 = this.a(p0, p1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 11]
        }
        b0 var5 = this.b(p2, p1);
        this.X.k(var5);
        return;
    }

    public void g0(int p0, d0$b p1) {
        boolean var1 = this.a(p0, p1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        this.Y.j();
        return;
    }

    public void k0(int p0, d0$b p1) {
        boolean var1 = this.a(p0, p1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        this.Y.i();
        return;
    }

    public void n0(int p0, d0$b p1, Exception p2) {
        boolean var1 = this.a(p0, p1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        this.Y.l(p2);
        return;
    }

    public void q0(int p0, d0$b p1) {
        boolean var1 = this.a(p0, p1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        this.Y.m();
        return;
    }

    public void r0(int p0, d0$b p1, int p2) {
        boolean var1 = this.a(p0, p1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        this.Y.k(p2);
        return;
    }

    public void t0(int p0, d0$b p1, b0 p2) {
        boolean var1 = this.a(p0, p1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 11]
        }
        b0 var5 = this.b(p2, p1);
        this.X.G(var5);
        return;
    }
}
