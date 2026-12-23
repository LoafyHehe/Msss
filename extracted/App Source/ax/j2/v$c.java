// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j2.v$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j2;

import android.net.Uri;
import ax.nf.x;
import java.util.List;

public final class v$c {

    private String a;
    private Uri b;
    private String c;
    private v$d$a d;
    private v$f$a e;
    private List f;
    private String g;
    private x h;
    private Object i;
    private long j;
    private x k;
    private v$g$a l;
    private v$i m;

    public v$c() {
        new Object();
        new v$d$a();
        new Object().d = new v$d$a();
        new v$f$a(0);
        new Object().e = new v$f$a(0);
        new Object().f = Collections.EMPTY_LIST;
        x var7 = x.z();
        new Object().h = var7;
        new v$g$a();
        new Object().l = new v$g$a();
        new Object().m = v$i.d;
        new Object().j = -9223372036854775807L;
        return;
    }

    private v$c(v p0) {
        new v$c();
        v$d$a var2 = p0.f.a();
        new v$c().d = var2;
        new v$c().a = p0.a;
        new v$c().k = p0.e;
        v$g$a var6 = p0.d.a();
        new v$c().l = var6;
        new v$c().m = p0.h;
        if (p0.b == null || p0.b == 0) {
            // jump to target [offset 47]
        }
        new v$c().g = p0.b.e;
        new v$c().c = p0.b.b;
        new v$c().b = p0.b.a;
        new v$c().f = p0.b.d;
        new v$c().h = p0.b.f;
        new v$c().i = p0.b.h;
        if (p0.b.c == null || p0.b.c == 0) {
            // jump to target [offset 7]
        }
        v$f$a var21 = p0.b.c.b();
        new v$f$a(0);
        new v$c().e = new v$f$a(0);
        new v$c().j = p0.b.i;
        return;
    }

    public v$c(v p0, v$a p1) {
        new v$c(p0);
        return;
    }

    public v a() {
        Uri var1 = v$f$a.e(this.e);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 13]
        }
        UUID var5 = v$f$a.f(this.e);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        a.g(1);
        if (this.b == null || this.b == 0) {
            // jump to target [offset 38]
        }
        UUID var13 = v$f$a.f(this.e);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 8]
        }
        v$f var17 = this.e.i();
        new v$h(this.b, this.c, var17, 0, this.f, this.g, this.h, this.i, this.j, r11, 0);
        if (this.a == null || this.a == 0) {
            // jump to target [offset 4]
        }
        v$e var22 = this.d.h();
        v$g var23 = this.l.f();
        if (this.k == null || this.k == 0) {
            // jump to target [offset 4]
        }
        new v(this.a, var22, var17, var23, this.k, this.m, 0);
        return new v(this.a, var22, var17, var23, this.k, this.m, 0);
    }

    public v$c b(v$g p0) {
        v$g$a var1 = p0.a();
        this.l = var1;
        return this;
    }

    public v$c c(String p0) {
        Object var1 = a.e(p0);
        this.a = var1;
        return this;
    }

    public v$c d(List p0) {
        x var1 = x.t(p0);
        this.h = var1;
        return this;
    }

    public v$c e(Object p0) {
        this.i = p0;
        return this;
    }

    public v$c f(Uri p0) {
        this.b = p0;
        return this;
    }

    public v$c g(String p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        Uri var4 = Uri.parse(0);
        v$c var5 = this.f(var4);
        return var5;
    }
}
