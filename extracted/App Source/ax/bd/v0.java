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
        new f4(p0);
        new a();
        new f4(p0).Y = new a();
        new a();
        new f4(p0).X = new a();
        return;
    }

    public final void j(long p0, String p1) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 23]
        }
        int var4 = p1.length();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        d3.m(this.q.p0);
        new a(this, p1, p0, r4);
        this.q.p0.r(new a(this, p1, p0, r4));
        return;
        d3.m(this.q.p0.o0);
        this.q.p0.o0.o0.a("Ad unit id must be a non-empty string");
        return;
    }

    public final void k(long p0, String p1) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 23]
        }
        int var4 = p1.length();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        d3.m(this.q.p0);
        new a0(this, p1, p0, r4);
        this.q.p0.r(new a0(this, p1, p0, r4));
        return;
        d3.m(this.q.p0.o0);
        this.q.p0.o0.o0.a("Ad unit id must be a non-empty string");
        return;
    }

    public final void l(long p0) {
        d3.l(this.q.u0);
        j6 var2 = this.q.u0.o(0);
        Set var3 = this.X.keySet();
        Iterator var4 = var3.iterator();
        boolean var5 = var4.hasNext();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 24]
        }
        Object var9 = var4.next();
        Object var10 = this.X.get(var9);
        long var11 = var10.longValue();
        this.n(var9, var11, r5, var2);
        boolean var13 = this.X.isEmpty();
        if (var13 != null && var13 != 0) {
            // jump to target [offset 9]
        }
        this.m(this.Z, var4, var2);
        this.o(p0, r8);
        return;
    }

    public final void m(long p0, j6 p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 15]
        }
        d3.m(this.q.o0);
        this.q.o0.w0.a("Not logging ad exposure. No active activity");
        return;
        if (r3 >= 0) {
            // jump to target [offset 19]
        }
        d3.m(this.q.o0);
        Long var11 = Long.valueOf(this.q.o0.w0, "Not logging ad exposure. No active activity");
        this.q.o0.w0.b(var11, "Not logging ad exposure. Less than 1000 ms. exposure");
        return;
        new Bundle();
        new Bundle().putLong("_xt", var11, "Not logging ad exposure. No active activity");
        j9.b0(this.q.o0.w0, new Bundle(), 1);
        d3.l("Not logging ad exposure. Less than 1000 ms. exposure".v0);
        "Not logging ad exposure. Less than 1000 ms. exposure".v0.p("am", "_xa", new Bundle());
        return;
    }

    public final void n(String p0, long p1, j6 p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 15]
        }
        d3.m(this.q.o0);
        this.q.o0.w0.a("Not logging ad unit exposure. No active activity");
        return;
        if (r3 >= 0) {
            // jump to target [offset 19]
        }
        d3.m(this.q.o0);
        Long var11 = Long.valueOf("Not logging ad unit exposure. No active activity", r7);
        this.q.o0.w0.b(var11, "Not logging ad unit exposure. Less than 1000 ms. exposure");
        return;
        new Bundle();
        new Bundle().putString("_ai", this.q.o0.w0);
        new Bundle().putLong("_xt", var11, r7);
        j9.b0("Not logging ad unit exposure. Less than 1000 ms. exposure", new Bundle(), 1);
        d3.l(this.q.v0);
        this.q.v0.p("am", "_xu", new Bundle());
        return;
    }

    public final void o(long p0) {
        Set var1 = this.X.keySet();
        Iterator var2 = var1.iterator();
        boolean var3 = var2.hasNext();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 16]
        }
        Object var7 = var2.next();
        Long var8 = Long.valueOf(p0, r6);
        Object var9 = this.X.put(var7, var8);
        boolean var10 = this.X.isEmpty();
        if (var10 != null && var10 != 0) {
            // jump to target [offset 4]
        }
        this.Z = p0;
        return;
    }
}
