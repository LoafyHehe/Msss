// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k3.k$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k3;

import java.util.concurrent.atomic.AtomicBoolean;

final class k$a {

    private final k$a$a a;
    private final AtomicBoolean b;
    private Constructor c;

    public k$a(k$a$a p0) {
        new Object();
        new Object().a = p0;
        new AtomicBoolean(0);
        new Object().b = new AtomicBoolean(0);
        return;
    }

    private Constructor b() {
        boolean var1 = this.b.get();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 8]
        }
        return this.c;
        Constructor var6 = this.a.c();
        return var6;
        new RuntimeException("Error instantiating extension", var6);
        throw new RuntimeException("Error instantiating extension", var6);
        this.b.set(1);
        return this.c;
        throw this.c;
    }

    public n a(Object[] p0) {
        Constructor var1 = this.b();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        Object var6 = var1.newInstance(p0);
        return var6;
        d.o("Unexpected error creating extractor", var6);
        return 0;
    }
}
