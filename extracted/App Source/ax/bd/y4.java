// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.y4 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class y4 implements Runnable {

    public final Object X;
    public final byte q;

    public y4(Object p0, byte p1) {
        this.q = p1;
        this.X = p0;
        super();
        return;
    }

    public final void run() {
        s0 var1 = new s0(4, "Web view timed out.");
        Object var2 = this.X.i.getAndSet(0);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 3]
        }
        e var6 = var1.a();
        var2.a(var6);
        return;
        d3.m(this.X.i.A0.a.p0);
        this.X.i.A0.a.p0.i();
        boolean var11 = this.X.i.A0.c();
        if (var11 != null && var11 != 0) {
            // jump to target [offset 4]
        }
        boolean var15 = this.X.i.A0.b();
        if (var15 == null || var15 == 0) {
            // jump to target [offset 51]
        }
        d3.k(this.X.i.A0.a.n0);
        this.X.i.A0.a.n0.F0.b(var2);
        Bundle var21 = new Bundle();
        var21.putString("source", "(not set)");
        var21.putString("medium", "(not set)");
        var21.putString("_cis", "intent");
        var21.putLong("_cc", 1L, "intent");
        d3.l(this.X.i.A0.a.v0);
        this.X.i.A0.a.v0.p("auto", "_cmpx", var21);
        d3.k(this.X.i.A0.a.n0);
        String var29 = this.X.i.A0.a.n0.F0.a();
        boolean var30 = TextUtils.isEmpty(var29);
        if (var30 == null || var30 == 0) {
            // jump to target [offset 15]
        }
        d3.m("_cmpx".o0);
        "_cmpx".o0.p0.a("Cache still valid but referrer not found");
        long var36 = this.X.i.A0.a.n0.G0.a();
        Uri var37 = Uri.parse(var29);
        Bundle var38 = new Bundle();
        String var39 = var37.getPath();
        Pair var40 = new Pair(var39, var38);
        Set var41 = var37.getQueryParameterNames();
        Iterator var42 = var41.iterator();
        boolean var43 = var42.hasNext();
        if (var43 == null || var43 == 0) {
            // jump to target [offset 16]
        }
        Object var47 = var42.next();
        String var48 = var37.getQueryParameter(var47);
        var38.putString(var47, var48);
        var40.second.putLong("Cache still valid but referrer not found", var36, r8);
        if (var40.first != null && var40.first != 0) {
            // jump to target [offset 5]
        }
        d3.l(this.X.i.A0.a.v0);
        this.X.i.A0.a.v0.p("app", "_cmp", var40.second);
        this.X.i.A0.a.n0.F0.b("auto");
        d3.k(this.X.i.A0.a.n0);
        this.X.i.A0.a.n0.G0.b(0L, "app");
        return;
    }
}
