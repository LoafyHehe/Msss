// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.hc.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.hc;

import ax.gc.a;

public final class a {

    public final int a;
    public final a b;
    public final a$d c;
    public final String d;

    public a(a p0, a$d p1, String p2) {
        new Object();
        new Object().b = p0;
        new Object().c = p1;
        new Object().d = p2;
        array[idx] = p0;
        array[idx] = p1;
        array[idx] = p2;
        int var8 = Arrays.hashCode(new Object[3]);
        new Object().a = var8;
        return;
    }

    public final boolean equals(Object p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        if (p0 != this) {
            // jump to target [offset 3]
        }
        if ((p0 instanceof a) != null && (p0 instanceof a) != 0) {
            // jump to target [offset 3]
        }
        boolean var10 = j.a(this.b, p0.b);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 24]
        }
        boolean var14 = j.a(this.c, p0.c);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 14]
        }
        boolean var18 = j.a(this.d, p0.d);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public final int hashCode() {
        return this.a;
    }
}
