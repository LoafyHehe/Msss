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
        new Object();
        new Object().a = p0;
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
        if (this.b == null || this.b == 0) {
            // jump to target [offset 7]
        }
        this.b.c();
        this.b = 0;
        this.c = 0;
        return;
    }

    public long d() {
        if (this.c == null || this.c == 0) {
            // jump to target [offset 7]
        }
        long var4 = this.c.getPosition();
        return var4;
        return -1L;
    }

    public void e() {
        if (this.b != null && this.b != 0) {
            // jump to target [offset 3]
        }
        n var4 = this.b.d();
        if ((var4 instanceof d) == null || (var4 instanceof d) == 0) {
            // jump to target [offset 7]
        }
        var4.m();
        return;
    }

    public void f(h p0, Uri p1, Map p2, long p3, long p4, p p5) {
        new j(p0, p3, r4, p4, r6);
        this.c = new j(p0, p3, r4, p4, r6);
        if (this.b == null || this.b == 0) {
            // jump to target [offset 3]
        }
        return;
        n[] var7 = this.a.h(p1, p2);
        x$a var8 = x.q(p2);
        if (p3 != 1) {
            // jump to target [offset 8]
        }
        this.b = var7[idx];
        if (0 >= p3) {
            // jump to target [offset 90]
        }
        boolean var16 = var7[idx][idx].g(new j(p0, p3, r4, p4, r6));
        if (var16 == null || var16 == 0) {
            // jump to target [offset 16]
        }
        this.b = var7[idx][idx];
        a.g(1);
        new j(p0, p3, r4, p4, r6).j();
        List var23 = var7[idx][idx].k();
        x$a var24 = var8.j(var23);
        if (this.b != null && this.b != 0) {
            // jump to target [offset 13]
        }
        long var28 = new j(p0, p3, r4, p4, r6).getPosition();
        if (this.b != null && this.b != 0) {
            // jump to target [offset 3]
        }
        a.g(1);
        new j(p0, p3, r4, p4, r6).j();
        if (this.b != null && this.b != 0) {
            // jump to target [offset 10]
        }
        long var37 = new j(p0, p3, r4, p4, r6).getPosition();
        if (p3 != null && p3 != 0) {
            // jump to target [offset 3]
        }
        a.g(1);
        new j(p0, p3, r4, p4, r6).j();
        throw var7[idx][idx];
        if (this.b != null && this.b != 0) {
            // jump to target [offset -30]
        }
        long var47 = new j(p0, p3, r4, p4, r6).getPosition();
        if (this.b != null && this.b != 0) {
            // jump to target [offset -40]
        }
        if (this.b == null || this.b == 0) {
            // jump to target [offset 7]
        }
        this.b.b(p5);
        return;
        new StringBuilder("None of the available extractors (");
        g var57 = g.g(", ");
        x var58 = x.u(this.b);
        new c(1);
        List var60 = d0.i(var58, new c(1));
        String var61 = var57.d(var60);
        StringBuilder var62 = new StringBuilder("None of the available extractors (").append(var61);
        StringBuilder var63 = new StringBuilder("None of the available extractors (").append(") could read the stream.");
        String var64 = new StringBuilder("None of the available extractors (").toString();
        Object var65 = a.e(var37);
        x var66 = var8.k();
        new o1(var64, var65, var66);
        throw new o1(var64, var65, var66);
    }
}
