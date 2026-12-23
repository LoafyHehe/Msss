// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.v0$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

class v0$b extends f {

    public static final v0$b b;

    static {
        v0$b var1 = new v0$b();
        v0$b.b = var1;
        return;
    }

    public v0$b() {
        super();
        return;
    }

    public Object a(j p0) {
        v0 var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public v0 s(j p0) {
        m var1 = p0.v();
        if (var1 != m.z0) {
            // jump to target [offset 11]
        }
        String var5 = c.i(p0);
        m var6 = p0.i0();
        c.h(p0);
        String var8 = a.q(p0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 228]
        }
        boolean var12 = "from_lookup".equals(var8);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 17]
        }
        c.f("from_lookup", p0);
        m0 var17 = m0$b.b.s(p0);
        v0 var18 = v0.h(var17);
        boolean var19 = "from_write".equals(var18);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 17]
        }
        c.f("from_write", p0);
        r2 var24 = r2$b.b.s(p0);
        v0 var25 = v0.i(var24);
        boolean var26 = "to".equals(var25);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 17]
        }
        c.f("to", p0);
        r2 var31 = r2$b.b.s(p0);
        v0 var32 = v0.p(var31);
        boolean var33 = "cant_copy_shared_folder".equals(var32);
        if (var33 == null || var33 == 0) {
            // jump to target [offset 6]
        }
        boolean var37 = "cant_nest_shared_folder".equals(v0.g);
        if (var37 == null || var37 == 0) {
            // jump to target [offset 6]
        }
        boolean var41 = "cant_move_folder_into_itself".equals(v0.h);
        if (var41 == null || var41 == 0) {
            // jump to target [offset 6]
        }
        boolean var45 = "too_many_files".equals(v0.i);
        if (var45 == null || var45 == 0) {
            // jump to target [offset 5]
        }
        boolean var49 = "duplicated_or_nested_paths".equals(v0.j);
        if (var49 == null || var49 == 0) {
            // jump to target [offset 5]
        }
        boolean var53 = "cant_transfer_ownership".equals(v0.k);
        if (var53 == null || var53 == 0) {
            // jump to target [offset 5]
        }
        boolean var57 = "insufficient_quota".equals(v0.l);
        if (var57 == null || var57 == 0) {
            // jump to target [offset 5]
        }
        boolean var61 = "internal_error".equals(v0.m);
        if (var61 == null || var61 == 0) {
            // jump to target [offset 5]
        }
        boolean var65 = "cant_move_shared_folder".equals(v0.n);
        if (var65 == null || var65 == 0) {
            // jump to target [offset 5]
        }
        boolean var69 = "cant_move_into_vault".equals(v0.o);
        if (var69 == null || var69 == 0) {
            // jump to target [offset 16]
        }
        c.f("cant_move_into_vault", p0);
        s0 var74 = s0$b.b.s(p0);
        v0 var75 = v0.g(var74);
        boolean var76 = "cant_move_into_family".equals(var75);
        if (var76 == null || var76 == 0) {
            // jump to target [offset 16]
        }
        c.f("cant_move_into_family", p0);
        r0 var81 = r0$b.b.s(p0);
        v0 var82 = v0.f(var81);
        if (0 != null && 0 != 0) {
            // jump to target [offset 8]
        }
        c.n(p0);
        c.e(p0);
        return v0.p;
        a0.h(p0, "Required field missing: .tag");
        return 0;
    }

    public void t(v0 p0, g p1) {
        v0$c var1 = p0.o();
        int var2 = var1.ordinal();
        p1.v0("other");
        return;
        p1.t0();
        this.r("cant_move_into_family", p1);
        p1.C("cant_move_into_family");
        r0 var8 = v0.e("other");
        r0$b.b.t(var8, p1);
        p1.x();
        return;
        p1.t0();
        this.r("cant_move_into_vault", p1);
        p1.C("cant_move_into_vault");
        s0 var15 = v0.d(var8);
        s0$b.b.t(var15, p1);
        p1.x();
        return;
        p1.v0("cant_move_shared_folder");
        return;
        p1.v0("internal_error");
        return;
        p1.v0("insufficient_quota");
        return;
        p1.v0("cant_transfer_ownership");
        return;
        p1.v0("duplicated_or_nested_paths");
        return;
        p1.v0("too_many_files");
        return;
        p1.v0("cant_move_folder_into_itself");
        return;
        p1.v0("cant_nest_shared_folder");
        return;
        p1.v0("cant_copy_shared_folder");
        return;
        p1.t0();
        this.r("to", p1);
        p1.C("to");
        r2 var40 = v0.c("cant_copy_shared_folder");
        r2$b.b.t(var40, p1);
        p1.x();
        return;
        p1.t0();
        this.r("from_write", p1);
        p1.C("from_write");
        r2 var47 = v0.b(var40);
        r2$b.b.t(var47, p1);
        p1.x();
        return;
        p1.t0();
        this.r("from_lookup", p1);
        p1.C("from_lookup");
        m0 var54 = v0.a(var47);
        m0$b.b.t(var54, p1);
        p1.x();
        return;
    }
}
