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
        super();
        AtomicReference var1 = new AtomicReference();
        this.a = var1;
        a var2 = new a();
        this.b = var2;
        return;
    }

    public List a(Class p0, Class p1) {
        Object var1 = this.a.getAndSet(null);
        if (var1 == null) {
            g var2 = new g(p0, p1);
        } else {
            var1.a(p0, p1);
        }
        Object var3 = this.b.get(var1);
        this.a.set(var1);
        return var3;
        throw var4;
    }

    public void b(Class p0, Class p1, List p2) {
        g var1 = new g(p0, p1);
        Object var2 = this.b.put(var1, p2);
        return;
        throw var3;
    }
}
