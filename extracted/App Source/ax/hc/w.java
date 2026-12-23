// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.hc.w (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.hc;

import ax.fc.e;

public final class w {

    public final a a;
    public final e b;

    public w(a p0, e p1) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        return;
    }

    public final boolean equals(Object p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 30]
        }
        if ((p0 instanceof w) == null || (p0 instanceof w) == 0) {
            // jump to target [offset 26]
        }
        boolean var7 = j.a(this.a, p0.a);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 14]
        }
        boolean var11 = j.a(this.b, p0.b);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public final int hashCode() {
        array[idx] = this.a;
        array[idx] = this.b;
        int var3 = Arrays.hashCode(new Object[2]);
        return var3;
    }

    public final String toString() {
        new j$a(this);
        new j$a(this).a(this.a, "key");
        new j$a(this).a(this.b, "feature");
        String var4 = new j$a(this).toString();
        return var4;
    }
}
