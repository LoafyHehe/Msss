// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.h6.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.h6;

import ax.rf.e;

public final class c extends a {

    public final boolean i(Object p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        boolean var4 = a.o0.b(this, 0, a.p0);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 7]
        }
        a.b(this);
        return 1;
        return 0;
    }

    public final boolean j(Throwable p0) {
        new a$c(p0);
        boolean var2 = a.o0.b(this, 0, new a$c(p0));
        if (var2 == null || var2 == 0) {
            // jump to target [offset 7]
        }
        a.b(this);
        return 1;
        return 0;
    }

    public final boolean k(e p0) {
        Class var1 = p0.getClass();
        if (this.q != null && this.q != 0) {
            // jump to target [offset 62]
        }
        boolean var5 = p0.isDone();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 18]
        }
        Object var9 = a.f(p0);
        boolean var10 = a.o0.b(this, 0, var9);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 53]
        }
        a.b(this);
        return 1;
        new a$f(this, var10);
        boolean var17 = a.o0.b(this, 0, new a$f(this, var10));
        if (var17 == null || var17 == 0) {
            // jump to target [offset 23]
        }
        var10.c(new a$f(this, var10), b.q);
        return 1;
        new a$c(var10);
        boolean var24 = a.o0.b(this, new a$f(this, var10), a$c.b);
        return 1;
        if ((this.q instanceof a$b) == null || (this.q instanceof a$b) == 0) {
            // jump to target [offset 9]
        }
        boolean var29 = a.o0.cancel(this.q.a);
        return a$c.b;
    }
}
