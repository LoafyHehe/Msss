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
        AtomicReference var2 = new AtomicReference();
        this.a = var2;
        a var4 = new a();
        this.b = var4;
        return;
    }

    public List a(Class p0, Class p1) {
        Object var1 = this.a.getAndSet(0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 8]
        }
        g var5 = new g(p0, p1);
        var5.a(p0, p1);
        Object var7 = this.b.get(var5);
        this.a.set(var5);
        return var7;
        throw var7;
    }

    public void b(Class p0, Class p1, List p2) {
        g var1 = new g(p0, p1);
        Object var2 = this.b.put(var1, p2);
        return;
        throw p0;
    }
}
