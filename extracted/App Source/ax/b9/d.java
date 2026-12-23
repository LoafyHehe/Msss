// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.b9.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.b9;

import ax.a0.a;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

public class d {

    private final AtomicReference a;
    private final a b;

    public d() {
        new Object();
        new AtomicReference();
        new Object().a = new AtomicReference();
        new a();
        new Object().b = new a();
        return;
    }

    public List a(Class p0, Class p1) {
        Object var1 = this.a.getAndSet(0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 8]
        }
        new g(p0, p1);
        new g(p0, p1).a(p0, p1);
        Object var7 = this.b.get(new g(p0, p1));
        this.a.set(new g(p0, p1));
        return var7;
        throw var7;
    }

    public void b(Class p0, Class p1, List p2) {
        new g(p0, p1);
        Object var2 = this.b.put(new g(p0, p1), p2);
        return;
        throw p0;
    }
}
