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
        new Object();
        return;
    }

    public final void run() {
        this.Y.i();
        this.Y.j();
        String var3 = this.X.getString("name");
        k.d(var3);
        boolean var5 = this.Y.q.a();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 15]
        }
        d3.m(this.Y.q.o0);
        this.Y.q.o0.w0.a("Conditional property not cleared since app measurement is disabled");
        new f9(0L, r8, 0, var3, "");
        d3.k(this.Y.q.r0);
        String var13 = "Conditional property not cleared since app measurement is disabled".getString("app_id");
        String var14 = "Conditional property not cleared since app measurement is disabled".getString("expired_event_name");
        Bundle var15 = "Conditional property not cleared since app measurement is disabled".getBundle("expired_event_params");
        long var16 = "Conditional property not cleared since app measurement is disabled".getLong(this.Y.q.o0.w0);
        h0 var17 = this.Y.q.r0.M(var14, var15, "", var16, r12, 1);
        String var18 = "Conditional property not cleared since app measurement is disabled".getString("app_id");
        long var19 = "Conditional property not cleared since app measurement is disabled".getLong(this.Y.q.o0.w0);
        boolean var20 = "Conditional property not cleared since app measurement is disabled".getBoolean("active");
        String var21 = "Conditional property not cleared since app measurement is disabled".getString("trigger_event_name");
        long var22 = "Conditional property not cleared since app measurement is disabled".getLong("trigger_timeout");
        long var23 = "Conditional property not cleared since app measurement is disabled".getLong("time_to_live");
        new h(var18, "", new f9(0L, r8, 0, var3, ""), var19, var15, var20, var21, 0, var22, r14, 0, var23, r17, var17);
        k7 var25 = this.Y.q.o();
        var25.B(new h(var18, "", new f9(0L, r8, 0, var3, ""), var19, var15, var20, var21, 0, var22, r14, 0, var23, r17, var17));
        return;
        k7 var28 = this.Y.q.e.o();
        var28.i();
        var28.j();
        l9 var31 = var28.y(0);
        new w6(var28, var31, "Conditional property not cleared since app measurement is disabled", 0);
        var28.w(new w6(var28, var31, "Conditional property not cleared since app measurement is disabled", 0));
        return;
    }
}
