// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.a0$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import ax.j2.i0;
import ax.j2.v;

final class a0$a extends w {

    public static final Object h;
    private final Object f;
    private final Object g;

    static {
        new Object();
        a0$a.h = new Object();
        return;
    }

    private a0$a(i0 p0, Object p1, Object p2) {
        new w(p0);
        new w(p0).f = p1;
        new w(p0).g = p2;
        return;
    }

    public static Object s(a0$a p0) {
        return p0.g;
    }

    public static a0$a u(v p0) {
        new a0$b(p0);
        new a0$a(new a0$b(p0), i0$c.q, a0$a.h);
        return new a0$a(new a0$b(p0), i0$c.q, a0$a.h);
    }

    public static a0$a v(i0 p0, Object p1, Object p2) {
        new a0$a(p0, p1, p2);
        return new a0$a(p0, p1, p2);
    }

    public int b(Object p0) {
        boolean var1 = a0$a.h.equals(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        if (this.g == null || this.g == 0) {
            // jump to target [offset 3]
        }
        int var8 = this.e.b(this.g);
        return var8;
    }

    public i0$b g(int p0, i0$b p1, boolean p2) {
        i0$b var1 = this.e.g(p0, p1, p2);
        boolean var2 = Objects.equals(p1.b, this.g);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 8]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 6]
        }
        p1.b = a0$a.h;
        return p1;
    }

    public Object m(int p0) {
        Object var1 = this.e.m(p0);
        boolean var2 = Objects.equals(var1, this.g);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 4]
        }
        return a0$a.h;
    }

    public i0$c o(int p0, i0$c p1, long p2) {
        i0$c var1 = this.e.o(p0, p1, p2, r5);
        boolean var2 = Objects.equals(p1.a, this.f);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 6]
        }
        p1.a = i0$c.q;
        return p1;
    }

    public a0$a t(i0 p0) {
        new a0$a(p0, this.f, this.g);
        return new a0$a(p0, this.f, this.g);
    }
}
