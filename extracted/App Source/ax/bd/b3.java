// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.b3 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class b3 implements Runnable {

    public final Object X;
    public final Object Y;
    public final byte q;

    public b3(Object p0, Object p1, byte p2) {
        this.q = p2;
        this.X = p1;
        this.Y = p0;
        super();
        return;
    }

    public final void run() {
        switch (this.q) { /* cases omitted */ }
        this.Y.i();
        this.Y.j();
        String var1 = this.X.getString("name");
        k.d(var1);
        boolean var2 = this.Y.q.a();
        if (!var2) {
            d3.m(this.Y.q.o0);
            this.Y.q.o0.w0.a("Conditional property not cleared since app measurement is disabled");
        } else {
            f9 var3 = new f9(0L, r8, null, var1, "");
            d3.k(this.Y.q.r0);
            String var4 = this.X.getString("app_id");
            String var5 = this.X.getString("expired_event_name");
            Bundle var6 = this.X.getBundle("expired_event_params");
            long var7 = this.X.getLong("creation_timestamp");
            h0 var8 = this.Y.q.r0.M(var5, var6, "", var7, r12, 1);
            String var9 = this.X.getString("app_id");
            long var10 = this.X.getLong("creation_timestamp");
            boolean var11 = this.X.getBoolean("active");
            String var12 = this.X.getString("trigger_event_name");
            long var13 = this.X.getLong("trigger_timeout");
            long var14 = this.X.getLong("time_to_live");
            h var15 = new h(var9, "", var3, var10, var6, var11, var12, 0, var13, r14, null, var14, r17, var8);
            k7 var16 = this.Y.q.o();
            var16.B(var15);
        }
        return;
        k7 var17 = this.Y.q.e.o();
        var17.i();
        var17.j();
        l9 var18 = var17.y(false);
        w6 var19 = new w6(var17, var18, this.X, 0);
        var17.w(var19);
        return;
    }
}
