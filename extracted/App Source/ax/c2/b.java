// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c2.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c2;

import ax.b2.q;

public final class b implements r$b {

    public final d[] a;

    public b(d[] p0) {
        super();
        this.a = p0;
        return;
    }

    public final q a(Class p0) {
        UnsupportedOperationException var1 = new UnsupportedOperationException("Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method.");
        throw var1;
    }

    public final q b(Class p0, c p1) {
        if (0 < this.a.length) {
            boolean var1 = this.a[0].a.equals(p0);
            if (var1) {
                Object var2 = this.a[0].b.invoke(p1);
                if ((var2 instanceof q)) {
                } else {
                }
            }
            continue;
        }
        if (0 != 0) {
            return null;
        }
        String var3 = p0.getName();
        String var4 = "No initializer set for given class ".concat(var3);
        g.l(var4);
        return null;
    }
}
