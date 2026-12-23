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
        switch (p0) { /* cases omitted */ }
        super();
        y var1 = new y(d1.b);
        this.q = var1;
        return;
        super();
        AtomicBoolean var2 = new AtomicBoolean(false);
        this.q = var2;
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
        String var4 = var1.toString();
        return var4;
    }

    public a1 c() {
        Object var1 = this.q.b();
        return var1;
    }

    public void d(a1 p0) {
        Class var1 = p0.getClass();
        Object var2 = this.q.b();
        if ((var2 instanceof q0)) {
        } else {
            boolean var3 = j.a(var2, d1.b);
        }
        if (var3) {
        } else {
            if (!(var2 instanceof c)) { break; }
            if (p0.a <= var2.a) { break; }
        }
        if ((var2 instanceof m0)) {
            if (var2 == null) {
            }
            if (var2 == null) {
            }
            boolean var4 = this.q.f(m.a, m.a);
            if (!var4) { continue; }
            return;
        }
        RuntimeException var5 = new RuntimeException();
        throw var5;
    }

    public boolean e() {
        d3.m(this.q.o0);
        String var1 = this.q.o0.o();
        boolean var2 = Log.isLoggable(var1, 3);
        return var2;
    }
}
