// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l8.t (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l8;

import ax.i8.h;
import java.io.File;
import java.util.List;

class t implements d, b$a {

    private final e X;
    private int Y;
    private int Z;
    private h n0;
    private List o0;
    private int p0;
    private final d$a q;
    private m$a q0;
    private File r0;
    private u s0;

    public t(e p0, d$a p1) {
        new Object();
        new Object().Y = 0;
        new Object().Z = -1;
        new Object().X = p0;
        new Object().q = p1;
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
        List var1 = this.X.b();
        boolean var2 = var1.isEmpty();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        List var7 = this.X.k();
        if (this.o0 == null || this.o0 == 0) {
            // jump to target [offset 96]
        }
        boolean var11 = this.b();
        if (var11 != null && var11 != 0) {
            // jump to target [offset 3]
        }
        this.q0 = 0;
        if (0 != null && 0 != 0) {
            // jump to target [offset 83]
        }
        boolean var19 = this.b();
        if (var19 == null || var19 == 0) {
            // jump to target [offset 77]
        }
        this.p0 = var11;
        Object var24 = this.o0.get(this.p0);
        int var25 = this.X.p();
        int var26 = this.X.e();
        j var27 = this.X.i();
        m$a var28 = var24.b(this.r0, var25, var26, var27);
        this.q0 = var28;
        if (this.q0 == null || this.q0 == 0) {
            // jump to target [offset -50]
        }
        Class var33 = this.q0.c.a();
        boolean var34 = this.X.q(var33);
        if (var34 == null || var34 == 0) {
            // jump to target [offset -66]
        }
        g var38 = this.X.j();
        this.q0.c.e(var38, this);
        return 1;
        this.Z = this.Z;
        int var42 = var38.size();
        if (this.Z < var42) {
            // jump to target [offset 16]
        }
        this.Y = this.Y;
        int var47 = this.q0.c.size();
        if (this.Y < var47) {
            // jump to target [offset 3]
        }
        return 1;
        this.Z = 1;
        Object var53 = this.q0.c.get(this.Y);
        Object var54 = var38.get(this.Z);
        m var55 = this.X.o(var54);
        h var56 = this.X.m();
        int var57 = this.X.p();
        int var58 = this.X.e();
        j var59 = this.X.i();
        new u(var53, var56, var57, var58, var55, var54, var59);
        this.s0 = new u(var53, var56, var57, var58, var55, var54, var59);
        a var62 = this.X.c();
        File var63 = var62.a(this.s0);
        this.r0 = var63;
        if (var63 == null || var63 == 0) {
            // jump to target [offset -193]
        }
        this.n0 = var53;
        List var69 = this.X.h(var63);
        this.o0 = var69;
        this.p0 = 1;
    }

    public void c(Exception p0) {
        this.q.g(this.s0, p0, this.q0.c, a.Z);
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
        this.q.f(this.n0, p0, this.q0.c, a.Z, this.s0);
        return;
    }
}
