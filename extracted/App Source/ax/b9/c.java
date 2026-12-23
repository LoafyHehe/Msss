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
        super();
        a var1 = new a();
        this.a = var1;
        AtomicReference var2 = new AtomicReference();
        this.b = var2;
        return;
    }

    private g c(Class p0, Class p1, Class p2) {
        Object var1 = this.b.getAndSet(null);
        if (var1 == null) {
            g var2 = new g();
        }
        var2.b(p0, p1, p2);
        return var2;
    }

    public boolean a(Class p0, Class p1, Class p2) {
        g var1 = this.c(p0, p1, p2);
        boolean var2 = this.a.containsKey(var1);
        this.b.set(var1);
        return var2;
        throw var3;
    }

    public q b(Class p0, Class p1, Class p2) {
        g var1 = this.c(p0, p1, p2);
        Object var2 = this.a.get(var1);
        this.b.set(var1);
        return var2;
        throw var3;
    }

    public void d(Class p0, Class p1, Class p2, q p3) {
        g var1 = new g(p0, p1, p2);
        Object var2 = this.a.put(var1, p3);
        return;
        throw var3;
    }
}
