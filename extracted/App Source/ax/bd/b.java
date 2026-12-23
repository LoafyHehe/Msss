// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import ax.xc.c3;
import ax.xc.k5;

public final class b extends c {

    public final c3 g;
    public final e h;

    public b(e p0, String p1, int p2, c3 p3) {
        this.h = p0;
        new c(p1, p2);
        new c(p1, p2).g = p3;
        return;
    }

    public final int a() {
        int var1 = this.g.r();
        return var1;
    }

    public final boolean c() {
        boolean var1 = this.g.w();
        return var1;
    }

    public final boolean g(Long p0, Long p1, k5 p2, long p3, d0 p4, boolean p5) {
        jc.a();
        boolean var2 = this.h.q.Z.s(this.a, a1.G0);
        boolean var3 = this.g.B();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 7]
        }
        d3.m(this.h.q.o0);
        String var8 = this.h.q.o0.o();
        boolean var9 = Log.isLoggable(var8, 2);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 200]
        }
        d3.m(this.h.q.o0);
        Integer var14 = Integer.valueOf(this.b);
        boolean var15 = this.g.q();
        if (var15 == null || var15 == 0) {
            // jump to target [offset 13]
        }
        int var19 = this.g.r();
        Integer var20 = Integer.valueOf(var19);
        String var21 = this.g.s();
        String var22 = this.h.q.s0.a(var21);
        this.h.q.o0.w0.d("Evaluating filter. audience, filter, event", var14, 0, var22);
        d3.m(this.h.q.o0);
        b9.T(this.h.X.p0);
        new StringBuilder();
        StringBuilder var27 = new StringBuilder().append("\nevent_filter {\n");
        boolean var28 = this.g.q();
        if (var28 == null || var28 == 0) {
            // jump to target [offset 17]
        }
        int var32 = this.g.r();
        Integer var33 = Integer.valueOf(var32);
        e9.A(new StringBuilder(), 0, "filter_id", var33);
        String var35 = this.g.s();
        String var36 = this.h.X.p0.q.s0.a(var35);
        e9.A(new StringBuilder(), 0, "event_name", var36);
        boolean var38 = this.g.y();
        boolean var39 = this.g.z();
        boolean var40 = this.g.B();
        String var41 = e9.w(var38, var39, var40);
        boolean var42 = var41.isEmpty();
        if (var42 != null && var42 != 0) {
            // jump to target [offset 8]
        }
        e9.A(new StringBuilder(), 0, "filter_type", var41);
        boolean var47 = this.g.w();
        if (var47 == null || var47 == 0) {
            // jump to target [offset 12]
        }
        h3 var51 = this.g.x();
        e9.B(new StringBuilder(), 1, "event_count_filter", var51);
        int var53 = this.g.u();
        if (var53 <= 0) {
            // jump to target [offset 32]
        }
        StringBuilder var57 = new StringBuilder().append("  filters {\n");
        List var58 = this.g.t();
        Iterator var59 = var58.iterator();
        boolean var60 = var59.hasNext();
        if (var60 == null || var60 == 0) {
            // jump to target [offset 13]
        }
        Object var64 = var59.next();
        this.h.X.p0.t(new StringBuilder(), 2, var64);
        e9.u(new StringBuilder(), 1);
        StringBuilder var67 = new StringBuilder().append("}\n}\n");
        String var68 = new StringBuilder().toString();
        this.h.q.o0.w0.b(var68, "Filter definition");
        boolean var70 = this.g.q();
        if (var70 == null || var70 == 0) {
            // jump to target [offset 10]
        }
        int var74 = this.g.r();
        if (var74 <= 256) {
            // jump to target [offset 6]
        }
        boolean var78 = this.g.y();
        boolean var79 = this.g.z();
        boolean var80 = this.g.B();
        if (var78 != null && var78 != 0) {
            // jump to target [offset 6]
        }
        if (var79 != null && var79 != 0) {
            // jump to target [offset 4]
        }
        if (var80 == null || var80 == 0) {
            // jump to target [offset 4]
        }
        if (p5 == null || p5 == 0) {
            // jump to target [offset 34]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 32]
        }
        d3.m(this.h.q.o0);
        Integer var97 = Integer.valueOf(this.b);
        boolean var98 = this.g.q();
        if (var98 == null || var98 == 0) {
            // jump to target [offset 10]
        }
        int var102 = this.g.r();
        Integer var103 = Integer.valueOf(var102);
        this.h.q.o0.w0.c("Event filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", var97, var103);
        return 1;
        String var106 = p2.t();
        boolean var107 = this.g.w();
        if (var107 == null || var107 == 0) {
            // jump to target [offset 36]
        }
        h3 var111 = this.g.x();
        new BigDecimal(p3, r8);
        Boolean var113 = c.f(new BigDecimal(p3, r8), var111, 0L, this.b);
        if (var103 != null && var103 != 0) {
            // jump to target [offset 8]
        }
        boolean var117 = var103.booleanValue();
        if (var117 != null && var117 != 0) {
            // jump to target [offset 5]
        }
        // ... (360 additional opcodes)
    }
}
