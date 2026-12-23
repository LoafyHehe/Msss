// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j9.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j9;

import java.io.Serializable;

public class e implements k, Cloneable, Serializable {

    private final String X;
    private final String q;

    public e(String p0, String p1) {
        new Object();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 7]
        }
        new Object().q = p0;
        new Object().X = p1;
        return;
        g.l("Name may not be null");
        throw 0;
    }

    public Object clone() {
        Object var1 = super.clone();
        return var1;
    }

    public boolean equals(Object p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if ((p0 instanceof k) != null && (p0 instanceof k) != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var13 = this.q.equals(p0.q);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 8]
        }
        if (this.X == p0.X) {
            // jump to target [offset 14]
        }
        if (this.X == null || this.X == 0) {
            // jump to target [offset 11]
        }
        boolean var23 = this.X.equals(p0.X);
        if (var23 == null || var23 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public String getName() {
        return this.q;
    }

    public String getValue() {
        return this.X;
    }

    public int hashCode() {
        int var1 = j.d(17, this.q);
        int var2 = j.d(var1, this.X);
        return var2;
    }

    public String toString() {
        if (this.X != null && this.X != 0) {
            // jump to target [offset 3]
        }
        return this.q;
        int var5 = this.q.length();
        int var6 = this.X.length();
        new StringBuilder(var6);
        StringBuilder var8 = new StringBuilder(var6).append(this.q);
        StringBuilder var9 = new StringBuilder(var6).append("=");
        StringBuilder var10 = new StringBuilder(var6).append(this.X);
        String var11 = new StringBuilder(var6).toString();
        return var11;
    }
}
