// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.c1$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

class c1$b extends f {

    public static final c1$b b;

    static {
        c1$b var1 = new c1$b();
        c1$b.b = var1;
        return;
    }

    public c1$b() {
        super();
        return;
    }

    public Object a(j p0) {
        c1 var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public c1 s(j p0) {
        m var1 = p0.v();
        if (var1 == m.z0) {
            String var2 = c.i(p0);
            m var3 = p0.i0();
        } else {
            c.h(p0);
            String var4 = a.q(p0);
        }
        if (var4 != null) {
            boolean var5 = "filename".equals(var4);
            if (var5) {
            } else {
                boolean var6 = "file_content".equals(var4);
                if (var6) {
                } else {
                    boolean var7 = "filename_and_content".equals(var4);
                    if (var7) {
                    } else {
                        boolean var8 = "image_content".equals(var4);
                        if (var8) {
                        } else {
                        }
                    }
                }
            }
            if (0 == 0) {
                c.n(p0);
                c.e(p0);
            }
            return c1.n0;
        }
        a0.h(p0, "Required field missing: .tag");
        return null;
    }

    public void t(c1 p0, g p1) {
        int var1 = p0.ordinal();
        if (c1$a.a[var1] != 1) {
            if (c1$a.a[var1] != 2) {
                if (c1$a.a[var1] != 3) {
                    if (c1$a.a[var1] != 4) {
                        p1.v0("other");
                        return;
                    }
                    p1.v0("image_content");
                    return;
                }
                p1.v0("filename_and_content");
                return;
            }
            p1.v0("file_content");
            return;
        }
        p1.v0("filename");
        return;
    }
}
