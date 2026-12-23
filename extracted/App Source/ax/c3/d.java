// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import android.net.Uri;
import ax.j2.h;
import ax.k3.g0;
import ax.k3.n;
import ax.k3.o;
import ax.k3.p;
import ax.k3.r;
import java.util.Map;

public final class d implements q0 {

    private final r a;
    private n b;
    private o c;

    public d(r p0) {
        super();
        this.a = p0;
        return;
    }

    public static String g(n p0) {
        String var1 = d.h(p0);
        return var1;
    }

    private static String h(n p0) {
        n var1 = p0.d();
        Class var2 = var1.getClass();
        String var3 = var2.getSimpleName();
        return var3;
    }

    public void a(long p0, long p1) {
        Object var1 = a.e(this.b);
        var1.a(p0, r3, p1, r5);
        return;
    }

    public int b(g0 p0) {
        Object var1 = a.e(this.b);
        Object var2 = a.e(this.c);
        int var3 = var1.j(var2, p0);
        return var3;
    }

    public void c() {
        if (this.b != null) {
            this.b.c();
            this.b = null;
        }
        this.c = null;
        return;
    }

    public long d() {
        if (this.c != null) {
            long var1 = this.c.getPosition();
            return var1;
        }
        return -1L;
    }

    public void e() {
        if (this.b == null) {
        } else {
            n var1 = this.b.d();
            if ((var1 instanceof d)) {
                var1.m();
            }
        }
        return;
    }

    public void f(h p0, Uri p1, Map p2, long p3, long p4, p p5) {
        j var1 = new j(p0, p3, r4, p4, r6);
        this.c = var1;
        if (this.b != null) {
            return;
        }
        n[] var2 = this.a.h(p1, p2);
        x$a var3 = x.q(var2.length);
        if (var2.length == 1) {
            this.b = var2[0];
        } else {
            if (0 < var2.length) {
                boolean var4 = var2[0].g(var1);
                if (var4) {
                    this.b = var2[0];
                    a.g(true);
                    var1.j();
                } else {
                    List var6 = var2[0].k();
                    x$a var7 = var3.j(var6);
                    if (this.b == null) {
                        long var8 = var1.getPosition();
                        if (this.b == null) {
                        } else {
                        }
                    }
                    a.g(true);
                    var1.j();
                    if (this.b == null) {
                        long var9 = var1.getPosition();
                        if (var2.length != 0) { break; }
                    }
                    a.g(true);
                    var1.j();
                    throw var5;
                }
                if (this.b != null) { continue; }
                long var10 = var1.getPosition();
                if (this.b != null) { continue; }
                continue;
                continue;
            }
            if (this.b == null) { break; }
        }
        this.b.b(p5);
        return;
        StringBuilder var11 = new StringBuilder("None of the available extractors (");
        g var12 = g.g(", ");
        x var13 = x.u(var2);
        c var14 = new c(0);
        List var15 = d0.i(var13, var14);
        String var16 = var12.d(var15);
        var11.append(var16);
        var11.append(") could read the stream.");
        String var17 = var11.toString();
        Object var18 = a.e(p1);
        x var19 = var3.k();
        o1 var20 = new o1(var17, var18, var19);
        throw var20;
    }
}
