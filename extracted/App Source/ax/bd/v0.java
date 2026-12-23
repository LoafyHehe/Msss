// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.v0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import ax.a0.a;

public final class v0 extends x0 {

    public final a X;
    public final a Y;
    public long Z;

    public v0(d3 p0) {
        super(p0);
        a var1 = new a();
        this.Y = var1;
        a var2 = new a();
        this.X = var2;
        return;
    }

    public final void j(long p0, String p1) {
        if (p1 != null) {
            int var1 = p1.length();
            if (var1 == 0) {
            } else {
                d3.m(this.q.p0);
                a var2 = new a(this, p1, p0, r4);
                this.q.p0.r(var2);
                return;
            }
        }
        d3.m(this.q.o0);
        this.q.o0.o0.a("Ad unit id must be a non-empty string");
        return;
    }

    public final void k(long p0, String p1) {
        if (p1 != null) {
            int var1 = p1.length();
            if (var1 == 0) {
            } else {
                d3.m(this.q.p0);
                a0 var2 = new a0(this, p1, p0, r4);
                this.q.p0.r(var2);
                return;
            }
        }
        d3.m(this.q.o0);
        this.q.o0.o0.a("Ad unit id must be a non-empty string");
        return;
    }

    public final void l(long p0) {
        d3.l(this.q.u0);
        j6 var1 = this.q.u0.o(false);
        Set var2 = this.X.keySet();
        Iterator var3 = var2.iterator();
        boolean var4 = var3.hasNext();
        if (var4) {
            Object var5 = var3.next();
            Object var6 = this.X.get(var5);
            long var7 = var6.longValue();
            this.n(var5, (p0 - var7), r5, var1);
            continue;
        }
        boolean var8 = this.X.isEmpty();
        if (!var8) {
            this.m((p0 - this.Z), var3, var1);
        }
        this.o(p0, r8);
        return;
    }

    public final void m(long p0, j6 p1) {
        if (p1 == null) {
            d3.m(this.q.o0);
            this.q.o0.w0.a("Not logging ad exposure. No active activity");
            return;
        }
        if (r3 < 0) {
            d3.m(this.q.o0);
            Long var1 = Long.valueOf(p0, r6);
            this.q.o0.w0.b(var1, "Not logging ad exposure. Less than 1000 ms. exposure");
            return;
        }
        Bundle var2 = new Bundle();
        var2.putLong("_xt", p0, r6);
        j9.b0(p1, var2, true);
        d3.l(this.q.v0);
        this.q.v0.p("am", "_xa", var2);
        return;
    }

    public final void n(String p0, long p1, j6 p2) {
        if (p2 == null) {
            d3.m(this.q.o0);
            this.q.o0.w0.a("Not logging ad unit exposure. No active activity");
            return;
        }
        if (r3 < 0) {
            d3.m(this.q.o0);
            Long var1 = Long.valueOf(p1, r7);
            this.q.o0.w0.b(var1, "Not logging ad unit exposure. Less than 1000 ms. exposure");
            return;
        }
        Bundle var2 = new Bundle();
        var2.putString("_ai", p0);
        var2.putLong("_xt", p1, r7);
        j9.b0(p2, var2, true);
        d3.l(this.q.v0);
        this.q.v0.p("am", "_xu", var2);
        return;
    }

    public final void o(long p0) {
        Set var1 = this.X.keySet();
        Iterator var2 = var1.iterator();
        boolean var3 = var2.hasNext();
        if (var3) {
            Object var4 = var2.next();
            Long var5 = Long.valueOf(p0, r6);
            Object var6 = this.X.put(var4, var5);
            continue;
        }
        boolean var7 = this.X.isEmpty();
        if (!var7) {
            this.Z = p0;
        }
        return;
    }
}
