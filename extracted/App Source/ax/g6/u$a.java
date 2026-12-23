// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g6.u$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g6;

import ax.h6.c;

public final class u$a implements Runnable {

    public final u X;
    public final c q;

    public u$a(u p0, c p1) {
        new Object();
        new Object().X = p0;
        new Object().q = p1;
        return;
    }

    public final void run() {
        if ((this.X.q.q instanceof a$b) == null || (this.X.q.q instanceof a$b) == 0) {
            // jump to target [offset 3]
        }
        return;
        Object var5 = this.q.get();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 64]
        }
        g var9 = g.e();
        new StringBuilder("Updating notification for ");
        StringBuilder var11 = new StringBuilder("Updating notification for ").append(this.X.Y.c);
        String var12 = new StringBuilder("Updating notification for ").toString();
        var9.a(u.p0, var12);
        new a();
        new v(this.X.n0, new a(), this.X.Z.X.a, var5, this.X.X);
        this.X.n0.a.a(new v(this.X.n0, new a(), this.X.Z.X.a, var5, this.X.X));
        boolean var17 = this.X.q.k(new a());
        return;
        new StringBuilder(this.X.q);
        StringBuilder var20 = new StringBuilder(this.X.q).append(this.X.Y.c);
        StringBuilder var21 = new StringBuilder(this.X.q).append(") but did not provide ForegroundInfo");
        String var22 = new StringBuilder(this.X.q).toString();
        new IllegalStateException(var22);
        throw new IllegalStateException(var22);
        boolean var25 = this.X.q.j(var22);
        return;
    }
}
