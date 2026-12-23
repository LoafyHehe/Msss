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
        new Object();
        return;
    }

    public final void run() {
        new s0(4, "Web view timed out.");
        Object var2 = this.X.i.getAndSet(0);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 3]
        }
        e var6 = new s0(4, "Web view timed out.").a();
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
        new Bundle();
        new Bundle().putString("source", "(not set)");
        new Bundle().putString("medium", "(not set)");
        new Bundle().putString("_cis", "intent");
        new Bundle().putLong("_cc", 1L, "intent");
        d3.l(this.X.i.A0.a.v0);
        this.X.i.A0.a.v0.p("auto", "_cmpx", new Bundle());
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
        new Bundle();
        String var39 = var37.getPath();
        new Pair(var39, new Bundle());
        Set var41 = var37.getQueryParameterNames();
        Iterator var42 = var41.iterator();
        boolean var43 = var42.hasNext();
        if (var43 == null || var43 == 0) {
            // jump to target [offset 16]
        }
        Object var47 = var42.next();
        String var48 = var37.getQueryParameter(var47);
        new Bundle().putString(var47, var48);
        new Pair(var39, new Bundle()).second.putLong("Cache still valid but referrer not found", var36, r8);
        if (new Pair(var39, new Bundle()).first != null && new Pair(var39, new Bundle()).first != 0) {
            // jump to target [offset 5]
        }
        d3.l(this.X.i.A0.a.v0);
        this.X.i.A0.a.v0.p("app", "_cmp", new Pair(var39, new Bundle()).second);
        this.X.i.A0.a.n0.F0.b("auto");
        d3.k(this.X.i.A0.a.n0);
        this.X.i.A0.a.n0.G0.b(0L, "app");
        return;
    }
}
