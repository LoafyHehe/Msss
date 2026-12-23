// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.b9.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.b9;

import ax.a0.a;
import ax.g9.g;
import ax.l8.q;
import java.util.concurrent.atomic.AtomicReference;

public class c {

    private final a a;
    private final AtomicReference b;

    public c() {
        new Object();
        new a();
        new Object().a = new a();
        new AtomicReference();
        new Object().b = new AtomicReference();
        return;
    }

    private g c(Class p0, Class p1, Class p2) {
        Object var1 = this.b.getAndSet(0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 7]
        }
        new g();
        new g().b(p0, p1, p2);
        return new g();
    }

    public boolean a(Class p0, Class p1, Class p2) {
        g var1 = this.c(p0, p1, p2);
        boolean var2 = this.a.containsKey(var1);
        this.b.set(var1);
        return var2;
        throw var1;
    }

    public q b(Class p0, Class p1, Class p2) {
        g var1 = this.c(p0, p1, p2);
        Object var2 = this.a.get(var1);
        this.b.set(var1);
        return var2;
        throw var1;
    }

    public void d(Class p0, Class p1, Class p2, q p3) {
        new g(p0, p1, p2);
        Object var2 = this.a.put(new g(p0, p1, p2), p3);
        return;
        throw p0;
    }
}
