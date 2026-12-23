// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.jp.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.jp;

import java.io.Serializable;

public final class g implements Serializable {

    public final Object X;
    public final Object q;

    public g(Object p0, Object p1) {
        new Object();
        new Object().q = p0;
        new Object().X = p1;
        return;
    }

    public final boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if ((p0 instanceof g) != null && (p0 instanceof g) != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var9 = j.a(this.q, p0.q);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var14 = j.a(this.X, p0.X);
        if (var14 != null && var14 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public final int hashCode() {
        if (this.q != null && this.q != 0) {
            // jump to target [offset 4]
        }
        int var4 = 0.hashCode();
        if (this.X != null && this.X != 0) {
            // jump to target [offset 3]
        }
        int var8 = this.X.hashCode();
        return var4;
    }

    public final String toString() {
        new StringBuilder("(");
        StringBuilder var2 = new StringBuilder("(").append(this.q);
        StringBuilder var3 = new StringBuilder("(").append(", ");
        StringBuilder var4 = new StringBuilder("(").append(this.X);
        StringBuilder var5 = new StringBuilder("(").append(41);
        String var6 = new StringBuilder("(").toString();
        return var6;
    }
}
