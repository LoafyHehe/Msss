// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.x4 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class x4 implements Runnable {

    public final z5 X;
    public final boolean q;

    public x4(z5 p0, boolean p1) {
        super();
        this.q = p1;
        Object var1 = Objects.requireNonNull(p0);
        this.X = p0;
        return;
    }

    public final void run() {
        boolean var1 = this.X.q.a();
        if (this.X.q.H0 != null) {
            boolean var2 = this.X.q.H0.booleanValue();
            if (var2) {
            } else {
            }
        }
        Boolean var3 = Boolean.valueOf(this.q);
        this.X.q.H0 = var3;
        if (0 == this.q) {
            d3.m(this.X.q.o0);
            Boolean var4 = Boolean.valueOf(this.q);
            this.X.q.o0.w0.b(var4, "Default data collection state already set to");
        }
        boolean var5 = this.X.q.a();
        if (var5 != var1) {
            boolean var6 = this.X.q.a();
            if (this.X.q.H0 != null) {
                boolean var7 = this.X.q.H0.booleanValue();
                if (var7) {
                }
            }
            if (var6 == 1) { break; }
        }
        d3.m(this.X.q.o0);
        Boolean var8 = Boolean.valueOf(this.q);
        Boolean var9 = Boolean.valueOf(var1);
        this.X.q.o0.t0.c("Default data collection is different than actual status", var8, var9);
        this.X.z();
        return;
    }
}
