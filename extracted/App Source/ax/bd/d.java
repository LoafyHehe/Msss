// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import ax.xc.i6;
import ax.xc.j3;

public final class d extends c {

    public final j3 g;
    public final e h;

    public d(e p0, String p1, int p2, j3 p3) {
        this.h = p0;
        new c(p1, p2);
        new c(p1, p2).g = p3;
        return;
    }

    public final int a() {
        int var1 = this.g.r();
        return var1;
    }

    public final boolean b() {
        return 1;
    }

    public final boolean g(Long p0, Long p1, i6 p2, boolean p3) {
        jc.a();
        boolean var2 = this.h.q.Z.s(this.a, a1.E0);
        boolean var3 = this.g.u();
        boolean var4 = this.g.v();
        boolean var5 = this.g.x();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 6]
        }
        if (var4 != null && var4 != 0) {
            // jump to target [offset 4]
        }
        if (var5 == null || var5 == 0) {
            // jump to target [offset 4]
        }
        if (p3 == null || p3 == 0) {
            // jump to target [offset 37]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 35]
        }
        d3.m(this.h.q.o0);
        Integer var22 = Integer.valueOf(this.b);
        boolean var23 = this.g.q();
        if (var23 == null || var23 == 0) {
            // jump to target [offset 11]
        }
        int var27 = this.g.r();
        Integer var28 = Integer.valueOf(var27);
        this.h.q.o0.w0.c("Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", var22, 0);
        return 1;
        e3 var31 = this.g.t();
        boolean var32 = var31.v();
        boolean var33 = p2.v();
        if (var33 == null || var33 == 0) {
            // jump to target [offset 56]
        }
        boolean var37 = var31.s();
        if (var37 != null && var37 != 0) {
            // jump to target [offset 24]
        }
        d3.m(this.h.q.o0.w0);
        String var42 = p2.s();
        String var43 = "Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID".c(var42);
        this.h.q.o0.w0.r0.b(var43, "No number filter for long property. property");
        long var45 = p2.w();
        h3 var46 = this.h.q.o0.w0.r0.t();
        new BigDecimal(var45, var5);
        Boolean var48 = c.f(new BigDecimal(var45, var5), var46, 0L, r13);
        Boolean var49 = c.d(0, "No number filter for long property. property");
        boolean var50 = p2.z();
        if (var50 == null || var50 == 0) {
            // jump to target [offset 56]
        }
        boolean var54 = new BigDecimal(var45, var5).s();
        if (var54 != null && var54 != 0) {
            // jump to target [offset 21]
        }
        d3.m(this.h.q.o0.w0);
        String var59 = p2.s();
        String var60 = var46.c(var59);
        this.h.q.o0.w0.r0.b(var60, "No number filter for double property. property");
        double var62 = p2.A();
        h3 var63 = new BigDecimal(var45, var5).t();
        new BigDecimal(var62, "No number filter for double property. property");
        double var65 = Math.ulp(var62, "No number filter for double property. property");
        Boolean var66 = c.f(new BigDecimal(var62, "No number filter for double property. property"), var63, var65, "No number filter for double property. property");
        Boolean var67 = c.d(0, "No number filter for long property. property");
        boolean var68 = p2.t();
        if (var68 == null || var68 == 0) {
            // jump to target [offset 117]
        }
        boolean var72 = new BigDecimal(var62, "No number filter for double property. property").q();
        if (var72 != null && var72 != 0) {
            // jump to target [offset 91]
        }
        boolean var76 = new BigDecimal(var62, "No number filter for double property. property").s();
        if (var76 != null && var76 != 0) {
            // jump to target [offset 21]
        }
        d3.m(this.h.q.o0.w0);
        String var81 = p2.s();
        String var82 = var63.c(var81);
        this.h.q.o0.w0.r0.b(var82, "No string or number filter defined. property");
        String var84 = p2.u();
        boolean var85 = e9.J(var84);
        if (var85 == null || var85 == 0) {
            // jump to target [offset 32]
        }
        String var89 = p2.u();
        h3 var90 = new BigDecimal(var62, "No number filter for double property. property").t();
        boolean var91 = e9.J(var89);
        if (var91 != null && var91 != 0) {
            // jump to target [offset 4]
        }
        new BigDecimal(var89);
        Boolean var96 = c.f(new BigDecimal(var89), 0, 0L, r13);
        Boolean var97 = c.d(var96, "No number filter for long property. property");
        d3.m(this.h.q.o0.w0);
        String var99 = p2.s();
        String var100 = var89.c(var99);
        String var101 = p2.u();
        this.h.q.o0.w0.r0.c("Invalid user property value for Numeric number filter. property, value", var100, var101);
        String var103 = p2.u();
        m3 var104 = "Invalid user property value for Numeric number filter. property, value".r();
        d3.m(this.h.q.o0.w0);
        Boolean var106 = c.e(var103, var104, this.h.q.o0.w0);
        Boolean var107 = c.d(var106, "No number filter for long property. property");
        d3.m(this.h.q.o0.w0);
        String var109 = p2.s();
        String var110 = var106.c(var109);
        this.h.q.o0.w0.r0.b(var110, "User property has no value, property");
        d3.m(this.h.q.o0.w0);
        if (this.h.q.o0.w0.r0 != null && this.h.q.o0.w0.r0 != 0) {
            // jump to target [offset 5]
        }
        this.h.q.o0.w0.w0.b(this.h.q.o0.w0.r0, "Property filter result");
        if (this.h.q.o0.w0.r0 != null && this.h.q.o0.w0.r0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        // ... (44 additional opcodes)
    }
}
