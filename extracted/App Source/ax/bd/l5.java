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
        new Object();
        new Object().X = p0;
        new Object().Y = p1;
        return;
    }

    public l5(Object p0, Object p1, byte p2) {
        this.q = p2;
        this.X = p1;
        this.Y = p0;
        new Object();
        return;
    }

    public final void run() {
        if ((this.Y.y0.q instanceof a$b) == null || (this.Y.y0.q instanceof a$b) == 0) {
            // jump to target [offset 3]
        }
        Object var4 = this.X.get();
        g var5 = g.e();
        new StringBuilder("Starting work for ");
        StringBuilder var7 = new StringBuilder("Starting work for ").append(this.Y.Z.c);
        String var8 = new StringBuilder("Starting work for ").toString();
        var5.a(b0.A0, var8);
        c var10 = this.Y.n0.c();
        boolean var11 = this.Y.y0.k(var10);
        boolean var12 = this.Y.y0.j(var10);
        return;
        if (e.d == null || e.d == 0) {
            // jump to target [offset 23]
        }
        array[idx] = this.Y;
        array[idx] = Boolean.FALSE;
        array[idx] = "AppCompat recreation";
        Object var20 = e.d.invoke(this.X, new Object[3]);
        array[idx] = "AppCompat recreation";
        array[idx] = Boolean.FALSE;
        Object var23 = e.e.invoke(this.X, new Object[2]);
        int var24 = Log.e("ActivityRecreator", "Exception while invoking performStopActivity", Boolean.FALSE);
        Class var25 = Boolean.FALSE.getClass();
        if (var25 != RuntimeException.class) {
            // jump to target [offset 22]
        }
        String var29 = Boolean.FALSE.getMessage();
        if (var29 == null || var29 == 0) {
            // jump to target [offset 16]
        }
        String var33 = Boolean.FALSE.getMessage();
        boolean var34 = var33.startsWith("Unable to stop");
        if (var34 != null && var34 != 0) {
            // jump to target [offset 3]
        }
        throw Boolean.FALSE;
        return;
        boolean var40 = this.X.j();
        if (var40 == null || var40 == 0) {
            // jump to target [offset 6]
        }
        this.Y.Y.p();
        Object var45 = this.Y.X.c(this.X);
        this.Y.Y.o(var45);
        this.Y.Y.n(var45);
        Throwable var48 = var45.getCause();
        if ((var48 instanceof Exception) == null || (var48 instanceof Exception) == 0) {
            // jump to target [offset 12]
        }
        Throwable var52 = var45.getCause();
        this.Y.Y.n(var52);
        this.Y.Y.n(var52);
        return;
        this.Y.Y.t(this.X);
        return;
        d3.k(this.Y.q.n0);
        this.Y.q.n0.i();
        this.Y.q.n0.i();
        SharedPreferences var61 = this.Y.q.n0.m();
        String var62 = var61.getString("dma_consent_settings", 0);
        z var63 = z.b(var62);
        boolean var64 = l4.l(this.X.a, var63.a);
        if (var64 == null || var64 == 0) {
            // jump to target [offset 86]
        }
        SharedPreferences var68 = this.Y.q.n0.m();
        SharedPreferences$Editor var69 = var68.edit();
        SharedPreferences$Editor var70 = var69.putString("dma_consent_settings", this.X.b);
        var69.apply();
        d3.m(this.Y.q.o0);
        this.Y.q.o0.w0.b(this.X, "Setting DMA consent(FE)");
        k7 var74 = this.Y.q.o();
        boolean var75 = var74.s();
        if (var75 == null || var75 == 0) {
            // jump to target [offset 21]
        }
        k7 var79 = this.Y.q.o();
        var79.i();
        var79.j();
        new m6(var79);
        var79.w(new m6(var79));
        k7 var84 = var79.o();
        var84.i();
        var84.j();
        boolean var87 = var84.r();
        if (var87 == null || var87 == 0) {
            // jump to target [offset 29]
        }
        l9 var91 = var84.y(new m6(var79));
        new f3(var84, var91);
        var84.w(new f3(var84, var91));
        d3.m("Setting DMA consent(FE)");
        Integer var95 = Integer.valueOf(this.X.a);
        "Setting DMA consent(FE)".u0.b(var95, "Lower precedence consent source ignored, proposed source");
        return;
    }
}
