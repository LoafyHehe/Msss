// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ag.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ag;

import ax.vn.i;
import ax.y6.j;

public final class a implements f, g$b, r$a, r$a, c$c, ax.nl.p, MainActivity$i0 {

    public final Object q;

    public a(Object p0) {
        this.q = p0;
        super();
        return;
    }

    public void a(long p0, long p1) {
        c0.n0(this.q, p0, r3, p1, r5);
        return;
    }

    public void b(j p0) {
        j.N2(this.q, p0);
        return;
    }

    public ax.i5.c c(c$b p0) {
        Class var1 = p0.c.getClass();
        if (p0.b != null) {
            int var2 = p0.b.length();
            if (var2 != 0) {
                ax.j5.c var3 = new ax.j5.c(this.q, p0.b, p0.c, true, true);
                return var3;
            }
        }
        g.l("Must set a non-null database name to a configuration that uses the no backup directory.");
        return null;
    }

    public Object d(b0 p0) {
        return this.q;
    }

    public void e(int p0, i p1, ax.wn.c p2) {
        r.a(this.q, p0, p1, p2);
        return;
    }

    public void g(ax.cn.p p0) {
        ax.jo.c.d(this.q, p0);
        return;
    }

    public void invoke(Object p0) {
        p0.s1(this.q, p0);
        return;
    }
}
