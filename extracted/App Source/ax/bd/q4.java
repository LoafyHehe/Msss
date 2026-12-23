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
        new Object();
        new y(d1.b);
        new Object().q = new y(d1.b);
        return;
        new Object();
        new AtomicBoolean(0);
        new Object().q = new AtomicBoolean(0);
        return;
    }

    public q4(r4 p0, d3 p1) {
        new Object();
        new Object().q = p1;
        return;
    }

    public q4(Object p0) {
        this.q = p0;
        new Object();
        return;
    }

    public Object a() {
        Object var1 = this.q.a();
        new ContextWrapper(var1);
        return new ContextWrapper(var1);
    }

    public String b(Object p0) {
        new StringWriter();
        new e(new StringWriter(), this.q.a, this.q.b, this.q.c, this.q.d);
        e var3 = new e(new StringWriter(), this.q.a, this.q.b, this.q.c, this.q.d).h(p0);
        new e(new StringWriter(), this.q.a, this.q.b, this.q.c, this.q.d).j();
        new e(new StringWriter(), this.q.a, this.q.b, this.q.c, this.q.d).b.flush();
        String var6 = new StringWriter().toString();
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
        new RuntimeException();
        throw new RuntimeException();
    }

    public boolean e() {
        d3.m(this.q.o0);
        String var2 = this.q.o0.o();
        boolean var3 = Log.isLoggable(var2, 3);
        return var3;
    }
}
