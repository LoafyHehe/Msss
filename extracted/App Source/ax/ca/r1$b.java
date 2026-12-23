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
        if (var1 != m.z0) {
            // jump to target [offset 11]
        }
        String var5 = c.i(p0);
        m var6 = p0.i0();
        c.h(p0);
        String var8 = a.q(p0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 119]
        }
        boolean var12 = "w32h32".equals(var8);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 5]
        }
        boolean var16 = "w64h64".equals(r1.q);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 5]
        }
        boolean var20 = "w128h128".equals(r1.X);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 5]
        }
        boolean var24 = "w256h256".equals(r1.Y);
        if (var24 == null || var24 == 0) {
            // jump to target [offset 5]
        }
        boolean var28 = "w480h320".equals(r1.Z);
        if (var28 == null || var28 == 0) {
            // jump to target [offset 5]
        }
        boolean var32 = "w640h480".equals(r1.n0);
        if (var32 == null || var32 == 0) {
            // jump to target [offset 5]
        }
        boolean var36 = "w960h640".equals(r1.o0);
        if (var36 == null || var36 == 0) {
            // jump to target [offset 5]
        }
        boolean var40 = "w1024h768".equals(r1.p0);
        if (var40 == null || var40 == 0) {
            // jump to target [offset 5]
        }
        boolean var44 = "w2048h1536".equals(r1.q0);
        if (var44 == null || var44 == 0) {
            // jump to target [offset 13]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 8]
        }
        c.n(p0);
        c.e(p0);
        return r1.r0;
        String var54 = "Unknown tag: ".concat(r1.r0);
        a0.h(p0, var54);
        return 0;
        a0.h(p0, "Required field missing: .tag");
        return 0;
    }

    public void t(r1 p0, g p1) {
        int var1 = p0.ordinal();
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
