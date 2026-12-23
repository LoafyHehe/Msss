// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l8.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l8;

import ax.i8.h;
import java.security.MessageDigest;

final class b implements h {

    private final h b;
    private final h c;

    public b(h p0, h p1) {
        new Object();
        new Object().b = p0;
        new Object().c = p1;
        return;
    }

    public void a(MessageDigest p0) {
        this.b.a(p0);
        this.c.a(p0);
        return;
    }

    public boolean equals(Object p0) {
        if ((p0 instanceof b) == null || (p0 instanceof b) == 0) {
            // jump to target [offset 26]
        }
        boolean var4 = this.b.equals(p0.b);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 14]
        }
        boolean var8 = this.c.equals(p0.c);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        int var1 = this.b.hashCode();
        int var2 = this.c.hashCode();
        return var2;
    }

    public String toString() {
        new StringBuilder("DataCacheKey{sourceKey=");
        StringBuilder var2 = new StringBuilder("DataCacheKey{sourceKey=").append(this.b);
        StringBuilder var3 = new StringBuilder("DataCacheKey{sourceKey=").append(", signature=");
        StringBuilder var4 = new StringBuilder("DataCacheKey{sourceKey=").append(this.c);
        StringBuilder var5 = new StringBuilder("DataCacheKey{sourceKey=").append(125);
        String var6 = new StringBuilder("DataCacheKey{sourceKey=").toString();
        return var6;
    }
}
