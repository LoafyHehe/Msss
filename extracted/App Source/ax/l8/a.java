// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l8.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l8;

import ax.i8.h;
import java.io.File;
import java.util.List;

class a implements d, b$a {

    private final e X;
    private final d$a Y;
    private int Z;
    private h n0;
    private List o0;
    private int p0;
    private List q;
    private m$a q0;
    private File r0;

    public a(e p0, d$a p1) {
        List var1 = p0.b();
        new a(var1, p0, p1);
        return;
    }

    public a(List p0, e p1, d$a p2) {
        new Object();
        new Object().Z = -1;
        new Object().q = p0;
        new Object().X = p1;
        new Object().Y = p2;
        return;
    }

    private boolean b() {
        int var1 = this.o0.size();
        if (this.p0 >= var1) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean a() {
        if (this.o0 == null || this.o0 == 0) {
            // jump to target [offset 96]
        }
        boolean var4 = this.b();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        this.q0 = 0;
        if (0 != null && 0 != 0) {
            // jump to target [offset 83]
        }
        boolean var12 = this.b();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 77]
        }
        this.p0 = r4;
        Object var17 = this.o0.get(this.p0);
        int var18 = this.X.p();
        int var19 = this.X.e();
        j var20 = this.X.i();
        m$a var21 = var17.b(this.r0, var18, var19, var20);
        this.q0 = var21;
        if (this.q0 == null || this.q0 == 0) {
            // jump to target [offset -50]
        }
        Class var26 = this.q0.c.a();
        boolean var27 = this.X.q(var26);
        if (var27 == null || var27 == 0) {
            // jump to target [offset -66]
        }
        g var31 = this.X.j();
        this.q0.c.e(var31, this);
        return 1;
        this.Z = this.Z;
        int var35 = this.q.size();
        if (this.Z < var35) {
            // jump to target [offset 3]
        }
        return 1;
        Object var40 = this.q.get(this.Z);
        h var41 = this.X.m();
        new b(var40, var41);
        a var43 = this.X.c();
        File var44 = var43.a(new b(var40, var41));
        this.r0 = var44;
        if (var44 == null || var44 == 0) {
            // jump to target [offset -147]
        }
        this.n0 = var40;
        List var50 = this.X.h(var44);
        this.o0 = var50;
        this.p0 = 1;
    }

    public void c(Exception p0) {
        this.Y.g(this.n0, p0, this.q0.c, a.Y);
        return;
    }

    public void cancel() {
        if (this.q0 == null || this.q0 == 0) {
            // jump to target [offset 7]
        }
        this.q0.c.cancel();
        return;
    }

    public void i(Object p0) {
        this.Y.f(this.n0, p0, this.q0.c, a.Y, this.n0);
        return;
    }
}
