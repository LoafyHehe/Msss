// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import android.os.Handler;
import ax.j2.i0;
import ax.o2.y;
import java.util.HashMap;

public abstract class h extends a {

    private final HashMap h;
    private Handler i;
    private y j;

    public h() {
        new a();
        new HashMap();
        new a().h = new HashMap();
        return;
    }

    public static void D(h p0, Object p1, d0 p2, i0 p3) {
        p0.H(p1, p2, p3);
        return;
    }

    private void H(Object p0, d0 p1, i0 p2) {
        this.I(p0, p1, p2);
        return;
    }

    public void A(y p0) {
        this.j = p0;
        Handler var2 = l0.A();
        this.i = var2;
        return;
    }

    public void C() {
        Collection var1 = this.h.values();
        Iterator var2 = var1.iterator();
        boolean var3 = var2.hasNext();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 30]
        }
        Object var7 = var2.next();
        var7.a.m(var7.b);
        var7.a.g(var7.c);
        var7.a.c(var7.c);
        this.h.clear();
        return;
    }

    public abstract d0$b E(Object p0, d0$b p1);

    public long F(Object p0, long p1, d0$b p2) {
        return p1;
    }

    public int G(Object p0, int p1) {
        return p1;
    }

    public abstract void I(Object p0, d0 p1, i0 p2);

    public final void J(Object p0, d0 p1) {
        boolean var1 = this.h.containsKey(p0);
        a.a(var1);
        new g(this, p0);
        new h$a(this, p0);
        new h$b(p1, new g(this, p0), new h$a(this, p0));
        Object var6 = this.h.put(p0, new h$b(p1, new g(this, p0), new h$a(this, p0)));
        Object var7 = a.e(this.i);
        p1.d(var7, new h$a(this, p0));
        Object var9 = a.e(this.i);
        p1.j(var9, new h$a(this, p0));
        a1 var11 = this.x();
        p1.l(new g(this, p0), this.j, var11);
        boolean var13 = this.y();
        if (var13 != null && var13 != 0) {
            // jump to target [offset 5]
        }
        p1.a(new g(this, p0));
        return;
    }

    public void h() {
        Collection var1 = this.h.values();
        Iterator var2 = var1.iterator();
        boolean var3 = var2.hasNext();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 14]
        }
        Object var7 = var2.next();
        var7.a.h();
        return;
    }

    public void v() {
        Collection var1 = this.h.values();
        Iterator var2 = var1.iterator();
        boolean var3 = var2.hasNext();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 16]
        }
        Object var7 = var2.next();
        var7.a.a(var7.b);
        return;
    }

    public void w() {
        Collection var1 = this.h.values();
        Iterator var2 = var1.iterator();
        boolean var3 = var2.hasNext();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 16]
        }
        Object var7 = var2.next();
        var7.a.i(var7.b);
        return;
    }
}
