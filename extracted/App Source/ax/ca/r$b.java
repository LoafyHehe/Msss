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
        if (var1 == m.z0) {
            String var2 = c.i(p0);
            m var3 = p0.i0();
        } else {
            c.h(p0);
            String var4 = a.q(p0);
        }
        if (var4 != null) {
            boolean var5 = "image".equals(var4);
            if (var5) {
            } else {
                boolean var6 = "document".equals(var4);
                if (var6) {
                } else {
                    boolean var7 = "pdf".equals(var4);
                    if (var7) {
                    } else {
                        boolean var8 = "spreadsheet".equals(var4);
                        if (var8) {
                        } else {
                            boolean var9 = "presentation".equals(var4);
                            if (var9) {
                            } else {
                                boolean var10 = "audio".equals(var4);
                                if (!var10) { break; }
                                boolean var11 = "video".equals(var4);
                                if (!var11) { break; }
                                boolean var12 = "folder".equals(var4);
                                if (!var12) { break; }
                                boolean var13 = "paper".equals(var4);
                                if (!var13) { break; }
                                boolean var14 = "others".equals(var4);
                                if (!var14) { break; }
                            }
                        }
                    }
                }
            }
            if (0 == 0) {
                c.n(p0);
                c.e(p0);
            }
            return r.t0;
        }
        a0.h(p0, "Required field missing: .tag");
        return null;
    }

    public void t(r p0, g p1) {
        int var1 = p0.ordinal();
        switch (r$a.a[var1]) { /* cases omitted */ }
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
