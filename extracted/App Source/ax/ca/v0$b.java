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
        if (var1 == m.z0) {
            String var2 = c.i(p0);
            m var3 = p0.i0();
        } else {
            c.h(p0);
            String var4 = a.q(p0);
        }
        if (var4 != null) {
            boolean var5 = "from_lookup".equals(var4);
            if (var5) {
                c.f("from_lookup", p0);
                m0 var6 = m0$b.b.s(p0);
                v0 var7 = v0.h(var6);
            } else {
                boolean var8 = "from_write".equals(var4);
                if (var8) {
                    c.f("from_write", p0);
                    r2 var9 = r2$b.b.s(p0);
                    v0 var10 = v0.i(var9);
                } else {
                    boolean var11 = "to".equals(var4);
                    if (var11) {
                        c.f("to", p0);
                        r2 var12 = r2$b.b.s(p0);
                        v0 var13 = v0.p(var12);
                    } else {
                        boolean var14 = "cant_copy_shared_folder".equals(var4);
                        if (var14) {
                        } else {
                            boolean var15 = "cant_nest_shared_folder".equals(var4);
                            if (var15) {
                            } else {
                                boolean var16 = "cant_move_folder_into_itself".equals(var4);
                                if (!var16) { break; }
                                boolean var17 = "too_many_files".equals(var4);
                                if (!var17) { break; }
                                boolean var18 = "duplicated_or_nested_paths".equals(var4);
                                if (!var18) { break; }
                                boolean var19 = "cant_transfer_ownership".equals(var4);
                                if (!var19) { break; }
                                boolean var20 = "insufficient_quota".equals(var4);
                                if (!var20) { break; }
                                boolean var21 = "internal_error".equals(var4);
                                if (!var21) { break; }
                                boolean var22 = "cant_move_shared_folder".equals(var4);
                                if (!var22) { break; }
                                boolean var23 = "cant_move_into_vault".equals(var4);
                                if (!var23) { break; }
                                c.f("cant_move_into_vault", p0);
                                s0 var24 = s0$b.b.s(p0);
                                v0 var25 = v0.g(var24);
                                boolean var26 = "cant_move_into_family".equals(var4);
                                if (!var26) { break; }
                                c.f("cant_move_into_family", p0);
                                r0 var27 = r0$b.b.s(p0);
                                v0 var28 = v0.f(var27);
                            }
                        }
                    }
                }
            }
            if (0 == 0) {
                c.n(p0);
                c.e(p0);
            }
            return v0.p;
        }
        a0.h(p0, "Required field missing: .tag");
        return null;
    }

    public void t(v0 p0, g p1) {
        v0$c var1 = p0.o();
        int var2 = var1.ordinal();
        switch (v0$a.a[var2]) { /* cases omitted */ }
        p1.v0("other");
        return;
        p1.t0();
        this.r("cant_move_into_family", p1);
        p1.C("cant_move_into_family");
        r0 var3 = v0.e("other");
        r0$b.b.t(var3, p1);
        p1.x();
        return;
        p1.t0();
        this.r("cant_move_into_vault", p1);
        p1.C("cant_move_into_vault");
        s0 var4 = v0.d(var3);
        s0$b.b.t(var4, p1);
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
        r2 var5 = v0.c("cant_copy_shared_folder");
        r2$b.b.t(var5, p1);
        p1.x();
        return;
        p1.t0();
        this.r("from_write", p1);
        p1.C("from_write");
        r2 var6 = v0.b(var5);
        r2$b.b.t(var6, p1);
        p1.x();
        return;
        p1.t0();
        this.r("from_lookup", p1);
        p1.C("from_lookup");
        m0 var7 = v0.a(var6);
        m0$b.b.t(var7, p1);
        p1.x();
        return;
    }
}
