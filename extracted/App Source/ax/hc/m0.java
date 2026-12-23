// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.hc.m0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.hc;

import ax.bd.o0;
import ax.fc.e;
import ax.fd.j;
import com.google.android.gms.common.api.Status;

public final class m0 extends b0 {

    public final i0 b;
    public final j c;
    public final o0 d;

    public m0(int p0, i0 p1, j p2, o0 p3) {
        new o0(p0);
        new o0(p0).c = p2;
        new o0(p0).b = p1;
        new o0(p0).d = p3;
        if (p0 != 2) {
            // jump to target [offset 14]
        }
        if (p1.b != null && p1.b != 0) {
            // jump to target [offset 3]
        }
        g.l("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        throw 0;
        return;
    }

    public final void a(Status p0) {
        Class var1 = this.d.getClass();
        if (p0.Y == null || p0.Y == 0) {
            // jump to target [offset 8]
        }
        new b(p0);
        new b(p0);
        boolean var7 = this.c.a(new b(p0));
        return;
    }

    public final void b(Exception p0) {
        boolean var1 = this.c.a(p0);
        return;
    }

    public final void c(v p0) {
        this.b.d.a.accept(p0.f, this.c);
        return;
        boolean var3 = this.c.a(p0.f);
        return;
        Status var5 = o0.e(p0.f);
        this.a(var5);
        return;
        throw var5;
    }

    public final void d(m p0, boolean p1) {
        Boolean var1 = Boolean.valueOf(p1);
        Object var2 = p0.b.put(this.c, var1);
        new k0(p0, this.c);
        this.c.a.b(new k0(p0, this.c));
        return;
    }

    public final boolean f(v p0) {
        return this.b.b;
    }

    public final e[] g(v p0) {
        return this.b.a;
    }
}
