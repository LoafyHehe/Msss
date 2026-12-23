// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.r$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

class r$b extends f {

    public static final r$b b;

    static {
        r$b var1 = new r$b();
        r$b.b = var1;
        return;
    }

    public r$b() {
        super();
        return;
    }

    public Object a(j p0) {
        r var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public r s(j p0) {
        m var1 = p0.v();
        if (var1 != m.z0) {
            // jump to target [offset 11]
        }
        String var5 = c.i(p0);
        m var6 = p0.i0();
        c.h(p0);
        String var8 = a.q(p0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 124]
        }
        boolean var12 = "image".equals(var8);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 6]
        }
        boolean var16 = "document".equals(r.q);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 5]
        }
        boolean var20 = "pdf".equals(r.X);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 5]
        }
        boolean var24 = "spreadsheet".equals(r.Y);
        if (var24 == null || var24 == 0) {
            // jump to target [offset 5]
        }
        boolean var28 = "presentation".equals(r.Z);
        if (var28 == null || var28 == 0) {
            // jump to target [offset 5]
        }
        boolean var32 = "audio".equals(r.n0);
        if (var32 == null || var32 == 0) {
            // jump to target [offset 5]
        }
        boolean var36 = "video".equals(r.o0);
        if (var36 == null || var36 == 0) {
            // jump to target [offset 5]
        }
        boolean var40 = "folder".equals(r.p0);
        if (var40 == null || var40 == 0) {
            // jump to target [offset 5]
        }
        boolean var44 = "paper".equals(r.q0);
        if (var44 == null || var44 == 0) {
            // jump to target [offset 5]
        }
        boolean var48 = "others".equals(r.r0);
        if (var48 == null || var48 == 0) {
            // jump to target [offset 5]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 8]
        }
        c.n(p0);
        c.e(p0);
        return r.t0;
        a0.h(p0, "Required field missing: .tag");
        return 0;
    }

    public void t(r p0, g p1) {
        int var1 = p0.ordinal();
        p1.v0("other");
        return;
        p1.v0("others");
        return;
        p1.v0("paper");
        return;
        p1.v0("folder");
        return;
        p1.v0("video");
        return;
        p1.v0("audio");
        return;
        p1.v0("presentation");
        return;
        p1.v0("spreadsheet");
        return;
        p1.v0("pdf");
        return;
        p1.v0("document");
        return;
        p1.v0("image");
        return;
    }
}
