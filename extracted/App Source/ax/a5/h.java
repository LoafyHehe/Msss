// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a5.h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a5;

public final class h implements Runnable {

    public final Object X;
    public final byte q;

    public h(Object p0, byte p1) {
        this.q = p1;
        this.X = p0;
        new Object();
        return;
    }

    public final void run() {
        this.X.t();
        return;
        if (this.X.p0 != null && this.X.p0 != 0) {
            // jump to target [offset 113]
        }
        this.X.p0 = 1;
        g var7 = g.e();
        new StringBuilder("onAllConstraintsMet for ");
        StringBuilder var9 = new StringBuilder("onAllConstraintsMet for ").append(this.X.Y);
        String var10 = new StringBuilder("onAllConstraintsMet for ").toString();
        var7.a(d.v0, var10);
        boolean var12 = this.X.Z.Z.j(this.X.u0, 0);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 69]
        }
        g var16 = g.e();
        new StringBuilder("Starting timer for ");
        StringBuilder var18 = new StringBuilder("Starting timer for ").append(this.X.Y);
        String var19 = new StringBuilder("Starting timer for ").toString();
        var16.a(y.e, var19);
        this.X.Z.Y.a(this.X.Y);
        new y$b(this.X.Z.Y, this.X.Y);
        Object var23 = this.X.Z.Y.b.put(this.X.Y, new y$b(this.X.Z.Y, this.X.Y));
        Object var24 = this.X.Z.Y.c.put(this.X.Y, this.X);
        boolean var25 = this.X.Z.Y.a.a.postDelayed(new y$b(this.X.Z.Y, this.X.Y), 600000L, this.X.Y);
        throw this.X.Z.Y.a.a;
        this.X.Z.Y.a.a.b();
        g var28 = g.e();
        new StringBuilder("Already started work for ");
        StringBuilder var30 = new StringBuilder("Already started work for ").append(this.X.Z.Y.a.a.Y);
        String var31 = new StringBuilder("Already started work for ").toString();
        var28.a(d.v0, var31);
        return;
        r.E(this.X);
        return;
        this.X.e();
        return;
        if (this.X.X == null || this.X.X == 0) {
            // jump to target [offset 7]
        }
        this.X.X.run();
        this.X.X = var28;
        return;
        new Object();
        c.b(this.X, new Object(), c.a, 0);
        return;
    }
}
