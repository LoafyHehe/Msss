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
        super();
        l0$a var1 = p0.u(null);
        this.X = var1;
        k$a var2 = p0.s(null);
        this.Y = var2;
        this.q = p1;
        return;
    }

    private boolean a(int p0, d0$b p1) {
        if (p1 != null) {
            d0$b var1 = this.Z.E(this.q, p1);
            if (var1 != null) { break; }
            return false;
        }
        int var2 = this.Z.G(this.q, p0);
        if (this.X.a == var2) {
            boolean var3 = Objects.equals(this.X.b, null);
            if (var3) { break; }
        }
        l0$a var4 = this.Z.t(var2, null);
        this.X = var4;
        if (this.Y.a == var2) {
            boolean var5 = Objects.equals(this.Y.b, null);
            if (var5) { break; }
        }
        k$a var6 = this.Z.r(var2, null);
        this.Y = var6;
        return true;
    }

    private b0 b(b0 p0, d0$b p1) {
        long var1 = this.Z.F(this.q, p0.f, p1);
        long var2 = this.Z.F(this.q, p0.g, p1);
        if (Long.compare(var1, p0.f) == 0) {
            if (Long.compare(var2, p0.g) == 0) {
                return p0;
            }
        }
        b0 var3 = new b0(p0.a, p0.b, p0.c, p0.d, p0.e, var1, var2);
        return var3;
    }

    public void H(int p0, d0$b p1, y p2, b0 p3, int p4) {
        boolean var1 = this.a(p0, p1);
        if (var1) {
            b0 var2 = this.b(p3, p1);
            this.X.D(p2, var2, p4);
        }
        return;
    }

    public void K(int p0, d0$b p1, y p2, b0 p3) {
        boolean var1 = this.a(p0, p1);
        if (var1) {
            b0 var2 = this.b(p3, p1);
            this.X.u(p2, var2);
        }
        return;
    }

    public void M(int p0, d0$b p1, y p2, b0 p3) {
        boolean var1 = this.a(p0, p1);
        if (var1) {
            b0 var2 = this.b(p3, p1);
            this.X.x(p2, var2);
        }
        return;
    }

    public void V(int p0, d0$b p1) {
        boolean var1 = this.a(p0, p1);
        if (var1) {
            this.Y.h();
        }
        return;
    }

    public void Z(int p0, d0$b p1, y p2, b0 p3, IOException p4, boolean p5) {
        boolean var1 = this.a(p0, p1);
        if (var1) {
            b0 var2 = this.b(p3, p1);
            this.X.A(p2, var2, p4, p5);
        }
        return;
    }

    public void b0(int p0, d0$b p1, b0 p2) {
        boolean var1 = this.a(p0, p1);
        if (var1) {
            b0 var2 = this.b(p2, p1);
            this.X.k(var2);
        }
        return;
    }

    public void g0(int p0, d0$b p1) {
        boolean var1 = this.a(p0, p1);
        if (var1) {
            this.Y.j();
        }
        return;
    }

    public void k0(int p0, d0$b p1) {
        boolean var1 = this.a(p0, p1);
        if (var1) {
            this.Y.i();
        }
        return;
    }

    public void n0(int p0, d0$b p1, Exception p2) {
        boolean var1 = this.a(p0, p1);
        if (var1) {
            this.Y.l(p2);
        }
        return;
    }

    public void q0(int p0, d0$b p1) {
        boolean var1 = this.a(p0, p1);
        if (var1) {
            this.Y.m();
        }
        return;
    }

    public void r0(int p0, d0$b p1, int p2) {
        boolean var1 = this.a(p0, p1);
        if (var1) {
            this.Y.k(p2);
        }
        return;
    }

    public void t0(int p0, d0$b p1, b0 p2) {
        boolean var1 = this.a(p0, p1);
        if (var1) {
            b0 var2 = this.b(p2, p1);
            this.X.G(var2);
        }
        return;
    }
}
