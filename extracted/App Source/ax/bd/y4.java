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
        switch (this.q) { /* cases omitted */ }
        s0 var1 = new s0(4, "Web view timed out.");
        Object var2 = this.X.i.getAndSet(null);
        if (var2 == null) {
        } else {
            e var3 = var1.a();
            var2.a(var3);
        }
        return;
        d3.m(this.X.i.A0.a.p0);
        this.X.i.A0.a.p0.i();
        boolean var4 = this.X.i.A0.c();
        if (!var4) {
        } else {
            boolean var5 = this.X.i.A0.b();
            if (var5) {
                d3.k(this.X.i.A0.a.n0);
                this.X.i.A0.a.n0.F0.b(var2);
                Bundle var6 = new Bundle();
                var6.putString("source", "(not set)");
                var6.putString("medium", "(not set)");
                var6.putString("_cis", "intent");
                var6.putLong("_cc", 1L, "intent");
                d3.l(this.X.i.A0.a.v0);
                this.X.i.A0.a.v0.p("auto", "_cmpx", var6);
            } else {
                d3.k(this.X.i.A0.a.n0);
                String var7 = this.X.i.A0.a.n0.F0.a();
                boolean var8 = TextUtils.isEmpty(var7);
                if (var8) {
                    d3.m(this.X.i.A0.a.o0);
                    this.X.i.A0.a.o0.p0.a("Cache still valid but referrer not found");
                } else {
                    long var9 = this.X.i.A0.a.n0.G0.a();
                    Uri var10 = Uri.parse(var7);
                    Bundle var11 = new Bundle();
                    String var12 = var10.getPath();
                    Pair var13 = new Pair(var12, var11);
                    Set var14 = var10.getQueryParameterNames();
                    Iterator var15 = var14.iterator();
                    boolean var16 = var15.hasNext();
                    if (var16) {
                        Object var17 = var15.next();
                        String var18 = var10.getQueryParameter(var17);
                        var11.putString(var17, var18);
                        continue;
                    }
                    var13.second.putLong("_cc", (((var9 / 3600000L) + -1L) * 3600000L), r8);
                    if (var13.first == null) {
                    } else {
                    }
                    d3.l(this.X.i.A0.a.v0);
                    this.X.i.A0.a.v0.p(var13.first, "_cmp", var13.second);
                }
                this.X.i.A0.a.n0.F0.b(var2);
            }
            d3.k(this.X.i.A0.a.n0);
            this.X.i.A0.a.n0.G0.b(0L, var13.first);
        }
        return;
    }
}
