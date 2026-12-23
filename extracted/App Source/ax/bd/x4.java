// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.x4 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class x4 implements Runnable {

    public final z5 X;
    public final boolean q;

    public x4(z5 p0, boolean p1) {
        new Object();
        new Object().q = p1;
        Object var3 = Objects.requireNonNull(p0);
        new Object().X = p0;
        return;
    }

    public final void run() {
        boolean var1 = this.X.q.a();
        if (this.X.q.H0 == null || this.X.q.H0 == 0) {
            // jump to target [offset 12]
        }
        boolean var5 = this.X.q.H0.booleanValue();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 4]
        }
        Boolean var9 = Boolean.valueOf(this.q);
        this.X.q.H0 = var9;
        if (0 != this.q) {
            // jump to target [offset 18]
        }
        d3.m(this.X.q.o0);
        Boolean var15 = Boolean.valueOf(this.q);
        this.X.q.o0.w0.b(var15, "Default data collection state already set to");
        boolean var17 = this.X.q.a();
        if (var17 == var1) {
            // jump to target [offset 21]
        }
        boolean var21 = this.X.q.a();
        if (this.X.q.H0 == null || this.X.q.H0 == 0) {
            // jump to target [offset 11]
        }
        boolean var25 = this.X.q.H0.booleanValue();
        if (var25 == null || var25 == 0) {
            // jump to target [offset 3]
        }
        if (var21 == 1) {
            // jump to target [offset 22]
        }
        d3.m(this.X.q.o0);
        Boolean var33 = Boolean.valueOf(this.q);
        Boolean var34 = Boolean.valueOf(var1);
        this.X.q.o0.t0.c("Default data collection is different than actual status", var33, var34);
        this.X.z();
        return;
    }
}
