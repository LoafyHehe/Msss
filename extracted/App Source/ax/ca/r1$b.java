// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.r1$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

class r1$b extends f {

    public static final r1$b b;

    static {
        r1$b var1 = new r1$b();
        r1$b.b = var1;
        return;
    }

    public r1$b() {
        super();
        return;
    }

    public Object a(j p0) {
        r1 var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public r1 s(j p0) {
        m var1 = p0.v();
        if (var1 == m.z0) {
            String var2 = c.i(p0);
            m var3 = p0.i0();
        } else {
            c.h(p0);
            String var4 = a.q(p0);
        }
        if (var4 != null) {
            boolean var5 = "w32h32".equals(var4);
            if (var5) {
            } else {
                boolean var6 = "w64h64".equals(var4);
                if (var6) {
                } else {
                    boolean var7 = "w128h128".equals(var4);
                    if (var7) {
                    } else {
                        boolean var8 = "w256h256".equals(var4);
                        if (var8) {
                        } else {
                            boolean var9 = "w480h320".equals(var4);
                            if (var9) {
                            } else {
                                boolean var10 = "w640h480".equals(var4);
                                if (!var10) { break; }
                                boolean var11 = "w960h640".equals(var4);
                                if (!var11) { break; }
                                boolean var12 = "w1024h768".equals(var4);
                                if (!var12) { break; }
                                boolean var13 = "w2048h1536".equals(var4);
                                if (!var13) { break; }
                            }
                        }
                    }
                }
            }
            if (0 == 0) {
                c.n(p0);
                c.e(p0);
            }
            return r1.r0;
            String var14 = "Unknown tag: ".concat(var4);
            a0.h(p0, var14);
            return null;
        }
        a0.h(p0, "Required field missing: .tag");
        return null;
    }

    public void t(r1 p0, g p1) {
        int var1 = p0.ordinal();
        switch (r1$a.a[var1]) { /* cases omitted */ }
        u.o(p0, "Unrecognized tag: ");
        return;
        "Unrecognized tag: ".v0("w2048h1536");
        return;
        "Unrecognized tag: ".v0("w1024h768");
        return;
        "Unrecognized tag: ".v0("w960h640");
        return;
        "Unrecognized tag: ".v0("w640h480");
        return;
        "Unrecognized tag: ".v0("w480h320");
        return;
        "Unrecognized tag: ".v0("w256h256");
        return;
        "Unrecognized tag: ".v0("w128h128");
        return;
        "Unrecognized tag: ".v0("w64h64");
        return;
        "Unrecognized tag: ".v0("w32h32");
        return;
    }
}
