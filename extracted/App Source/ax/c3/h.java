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
        super();
        HashMap var1 = new HashMap();
        this.h = var1;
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
        Handler var1 = l0.A();
        this.i = var1;
        return;
    }

    public void C() {
        Collection var1 = this.h.values();
        Iterator var2 = var1.iterator();
        boolean var3 = var2.hasNext();
        if (var3) {
            Object var4 = var2.next();
            var4.a.m(var4.b);
            var4.a.g(var4.c);
            var4.a.c(var4.c);
            continue;
        }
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
        a.a((var1 ^ var1));
        g var2 = new g(this, p0);
        h$a var3 = new h$a(this, p0);
        h$b var4 = new h$b(p1, var2, var3);
        Object var5 = this.h.put(p0, var4);
        Object var6 = a.e(this.i);
        p1.d(var6, var3);
        Object var7 = a.e(this.i);
        p1.j(var7, var3);
        a1 var8 = this.x();
        p1.l(var2, this.j, var8);
        boolean var9 = this.y();
        if (!var9) {
            p1.a(var2);
        }
        return;
    }

    public void h() {
        Collection var1 = this.h.values();
        Iterator var2 = var1.iterator();
        boolean var3 = var2.hasNext();
        if (var3) {
            Object var4 = var2.next();
            var4.a.h();
            continue;
        }
        return;
    }

    public void v() {
        Collection var1 = this.h.values();
        Iterator var2 = var1.iterator();
        boolean var3 = var2.hasNext();
        if (var3) {
            Object var4 = var2.next();
            var4.a.a(var4.b);
            continue;
        }
        return;
    }

    public void w() {
        Collection var1 = this.h.values();
        Iterator var2 = var1.iterator();
        boolean var3 = var2.hasNext();
        if (var3) {
            Object var4 = var2.next();
            var4.a.i(var4.b);
            continue;
        }
        return;
    }
}
