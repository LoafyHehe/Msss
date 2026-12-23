// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c2.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c2;

import ax.b2.q;

public final class b implements r$b {

    public final d[] a;

    public b(d[] p0) {
        new Object();
        new Object().a = p0;
        return;
    }

    public final q a(Class p0) {
        new UnsupportedOperationException("Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method.");
        throw new UnsupportedOperationException("Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method.");
    }

    public final q b(Class p0, c p1) {
        if (0 >= r1) {
            // jump to target [offset 29]
        }
        boolean var4 = this.a[idx].a.equals(p0);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 16]
        }
        Object var8 = this.a[idx].b.invoke(p1);
        if ((var8 instanceof q) == null || (var8 instanceof q) == 0) {
            // jump to target [offset 5]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var16 = p0.getName();
        String var17 = "No initializer set for given class ".concat(var16);
        g.l(var17);
        return 0;
    }
}
