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
        super();
        return;
    }

    public final void run() {
        switch (this.q) { /* cases omitted */ }
        this.X.t();
        return;
        if (this.X.p0 == 0) {
            this.X.p0 = 1;
            g var1 = g.e();
            StringBuilder var2 = new StringBuilder("onAllConstraintsMet for ");
            var2.append(this.X.Y);
            String var3 = var2.toString();
            var1.a(d.v0, var3);
            boolean var4 = this.X.Z.Z.j(this.X.u0, null);
            if (var4) {
                g var5 = g.e();
                StringBuilder var6 = new StringBuilder("Starting timer for ");
                var6.append(this.X.Y);
                String var7 = var6.toString();
                var5.a(y.e, var7);
                this.X.Z.Y.a(this.X.Y);
                y$b var8 = new y$b(this.X.Z.Y, this.X.Y);
                Object var9 = this.X.Z.Y.b.put(this.X.Y, var8);
                Object var10 = this.X.Z.Y.c.put(this.X.Y, this.X);
                boolean var11 = this.X.Z.Y.a.a.postDelayed(var8, 600000L, this.X.Y);
                throw var12;
            }
            this.X.b();
        } else {
            g var13 = g.e();
            StringBuilder var14 = new StringBuilder("Already started work for ");
            var14.append(this.X.Y);
            String var15 = var14.toString();
            var13.a(d.v0, var15);
        }
        return;
        r.E(this.X);
        return;
        this.X.e();
        return;
        if (this.X.X != null) {
            this.X.X.run();
            this.X.X = var13;
        }
        return;
        Object var16 = new Object();
        c.b(this.X, var16, c.a, false);
        return;
    }
}
