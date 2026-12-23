// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.l5 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class l5 implements Runnable {

    public final Object X;
    public final Object Y;
    public final byte q;

    public l5(Object p0, Object p1) {
        this.q = 3;
        super();
        this.X = p0;
        this.Y = p1;
        return;
    }

    public l5(Object p0, Object p1, byte p2) {
        this.q = p2;
        this.X = p1;
        this.Y = p0;
        super();
        return;
    }

    public final void run() {
        switch (this.q) { /* cases omitted */ }
        if ((this.Y.y0.q instanceof a$b)) {
        } else {
            Object var1 = this.X.get();
            g var2 = g.e();
            StringBuilder var3 = new StringBuilder("Starting work for ");
            var3.append(this.Y.Z.c);
            String var4 = var3.toString();
            var2.a(b0.A0, var4);
            c var5 = this.Y.n0.c();
            boolean var6 = this.Y.y0.k(var5);
            boolean var8 = this.Y.y0.j(var7);
        }
        return;
        if (e.d != null) {
            new Object[3][(this.Y.y0.q instanceof a$b)] = this.Y;
            new Object[3][1] = Boolean.FALSE;
            new Object[3][2] = "AppCompat recreation";
            Object var9 = e.d.invoke(this.X, new Object[3]);
        } else {
            new Object[2][(this.Y.y0.q instanceof a$b)] = this.Y;
            new Object[2][1] = Boolean.FALSE;
            Object var12 = e.e.invoke(this.X, new Object[2]);
            int var13 = Log.e("ActivityRecreator", "Exception while invoking performStopActivity", var10);
        }
        Class var14 = var11.getClass();
        if (var14 == RuntimeException.class) {
            String var15 = var11.getMessage();
            if (var15 != null) {
                String var16 = var11.getMessage();
                boolean var17 = var16.startsWith("Unable to stop");
                if (!var17) {
                } else {
                    throw var11;
                }
            }
        }
        return;
        boolean var18 = this.X.j();
        if (var18) {
            this.Y.Y.p();
        } else {
            Object var19 = this.Y.X.c(this.X);
            this.Y.Y.o(var19);
            this.Y.Y.n(var20);
            Throwable var22 = var21.getCause();
            if ((var22 instanceof Exception)) {
                Throwable var23 = var21.getCause();
                this.Y.Y.n(var23);
            } else {
                this.Y.Y.n(var21);
            }
        }
        return;
        this.Y.Y.t(this.X);
        return;
        d3.k(this.Y.q.n0);
        this.Y.q.n0.i();
        this.Y.q.n0.i();
        SharedPreferences var24 = this.Y.q.n0.m();
        String var25 = var24.getString("dma_consent_settings", null);
        z var26 = z.b(var25);
        boolean var27 = l4.l(this.X.a, var26.a);
        if (var27) {
            SharedPreferences var28 = this.Y.q.n0.m();
            SharedPreferences$Editor var29 = var28.edit();
            SharedPreferences$Editor var30 = var29.putString("dma_consent_settings", this.X.b);
            var29.apply();
            d3.m(this.Y.q.o0);
            this.Y.q.o0.w0.b(this.X, "Setting DMA consent(FE)");
            k7 var31 = this.Y.q.o();
            boolean var32 = var31.s();
            if (var32) {
                k7 var33 = this.Y.q.o();
                var33.i();
                var33.j();
                m6 var34 = new m6(var33);
                var33.w(var34);
            } else {
                k7 var35 = this.Y.q.o();
                var35.i();
                var35.j();
                boolean var36 = var35.r();
                if (var36) {
                    l9 var37 = var35.y(this.X);
                    f3 var38 = new f3(var35, var37);
                    var35.w(var38);
                    d3.m(this.Y.q.o0);
                    Integer var39 = Integer.valueOf(this.X.a);
                    this.Y.q.o0.u0.b(var39, "Lower precedence consent source ignored, proposed source");
                }
            }
        }
        return;
    }
}
