// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.q4 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import ax.i1.a1;
import ax.sg.a;
import ax.wc.q0;

public final class q4 implements a, q0 {

    public final Object q;

    public q4(byte p0) {
        super();
        y var2 = new y(d1.b);
        this.q = var2;
        return;
        super();
        AtomicBoolean var6 = new AtomicBoolean(0);
        this.q = var6;
        return;
    }

    public q4(r4 p0, d3 p1) {
        super();
        this.q = p1;
        return;
    }

    public q4(Object p0) {
        this.q = p0;
        super();
        return;
    }

    public Object a() {
        Object var1 = this.q.a();
        ContextWrapper var2 = new ContextWrapper(var1);
        return var2;
    }

    public String b(Object p0) {
        StringWriter var1 = new StringWriter();
        e var2 = new e(var1, this.q.a, this.q.b, this.q.c, this.q.d);
        e var3 = var2.h(p0);
        var2.j();
        var2.b.flush();
        String var6 = var1.toString();
        return var6;
    }

    public a1 c() {
        Object var1 = this.q.b();
        return var1;
    }

    public void d(a1 p0) {
        Class var1 = p0.getClass();
        Object var2 = this.q.b();
        if ((var2 instanceof q0) == null || (var2 instanceof q0) == 0) {
            // jump to target [offset 4]
        }
        boolean var6 = j.a(var2, d1.b);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        if ((var2 instanceof c) == null || (var2 instanceof c) == 0) {
            // jump to target [offset 10]
        }
        if (p0.a <= var2.a) {
            // jump to target [offset 8]
        }
        if ((p0 instanceof m0) == null || (p0 instanceof m0) == 0) {
            // jump to target [offset 17]
        }
        if (var2 != null && var2 != 0) {
            // jump to target [offset 3]
        }
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        boolean var25 = this.q.f(m.a, m.a);
        if (var25 == null || var25 == 0) {
            // jump to target [offset -50]
        }
        return;
        RuntimeException var30 = new RuntimeException();
        throw var30;
    }

    public boolean e() {
        d3.m(this.q.o0);
        String var2 = this.q.o0.o();
        boolean var3 = Log.isLoggable(var2, 3);
        return var3;
    }
}
