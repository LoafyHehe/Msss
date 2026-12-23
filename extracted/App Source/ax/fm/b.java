// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fm.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fm;

import java.io.Serializable;

public final class b implements Serializable {

    public final String X;
    public final c q;

    public b(c p0, String p1) {
        new Object();
        new Object().q = p0;
        new Object().X = p1;
        return;
    }

    public boolean equals(Object p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (p0 != this) {
            // jump to target [offset 3]
        }
        return 1;
        Class var9 = p0.getClass();
        boolean var10 = b.class.equals(var9);
        if (var10 != null && var10 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var15 = this.q.equals(p0.q);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 13]
        }
        boolean var19 = this.X.equals(p0.X);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        int var1 = this.q.hashCode();
        int var2 = this.X.hashCode();
        return var2;
    }

    public String toString() {
        new StringBuilder("SkuId(type=");
        StringBuilder var2 = new StringBuilder("SkuId(type=").append(this.q);
        StringBuilder var3 = new StringBuilder("SkuId(type=").append(" id=");
        StringBuilder var4 = new StringBuilder("SkuId(type=").append(this.X);
        StringBuilder var5 = new StringBuilder("SkuId(type=").append(")");
        String var6 = new StringBuilder("SkuId(type=").toString();
        return var6;
    }
}
