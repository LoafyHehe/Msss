// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l8.u (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l8;

import ax.g9.e;
import ax.i8.h;
import ax.i8.j;
import ax.i8.m;
import java.security.MessageDigest;

final class u implements h {

    private static final e i;
    private final h b;
    private final h c;
    private final int d;
    private final int e;
    private final Class f;
    private final j g;
    private final m h;

    static {
        new e(50);
        u.i = new e(50);
        return;
    }

    public u(h p0, h p1, int p2, int p3, m p4, Class p5, j p6) {
        new Object();
        new Object().b = p0;
        new Object().c = p1;
        new Object().d = p2;
        new Object().e = p3;
        new Object().h = p4;
        new Object().f = p5;
        new Object().g = p6;
        return;
    }

    private byte[] c() {
        Object var1 = u.i.g(this.f);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 19]
        }
        String var5 = this.f.getName();
        byte[] var6 = var5.getBytes(h.a);
        Object var7 = u.i.k(this.f, var6);
        return var6;
    }

    public void a(MessageDigest p0) {
        ByteBuffer var1 = ByteBuffer.allocate(8);
        ByteBuffer var2 = var1.putInt(this.d);
        ByteBuffer var3 = var2.putInt(this.e);
        byte[] var4 = var3.array();
        this.c.a(p0);
        this.b.a(p0);
        p0.update(var4);
        if (this.h == null || this.h == 0) {
            // jump to target [offset 5]
        }
        this.h.a(p0);
        this.g.a(p0);
        byte[] var13 = this.c();
        p0.update(var13);
        return;
    }

    public boolean equals(Object p0) {
        if ((p0 instanceof u) == null || (p0 instanceof u) == 0) {
            // jump to target [offset 68]
        }
        if (this.e != p0.e) {
            // jump to target [offset 60]
        }
        if (this.d != p0.d) {
            // jump to target [offset 54]
        }
        boolean var10 = i.c(this.h, p0.h);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 44]
        }
        boolean var14 = this.f.equals(p0.f);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 34]
        }
        boolean var18 = this.b.equals(p0.b);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 24]
        }
        boolean var22 = this.c.equals(p0.c);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 14]
        }
        boolean var26 = this.g.equals(p0.g);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        int var1 = this.b.hashCode();
        int var2 = this.c.hashCode();
        if (this.h == null || this.h == 0) {
            // jump to target [offset 9]
        }
        int var6 = this.h.hashCode();
        int var7 = this.f.hashCode();
        int var8 = this.g.hashCode();
        return var8;
    }

    public String toString() {
        new StringBuilder("ResourceCacheKey{sourceKey=");
        StringBuilder var2 = new StringBuilder("ResourceCacheKey{sourceKey=").append(this.b);
        StringBuilder var3 = new StringBuilder("ResourceCacheKey{sourceKey=").append(", signature=");
        StringBuilder var4 = new StringBuilder("ResourceCacheKey{sourceKey=").append(this.c);
        StringBuilder var5 = new StringBuilder("ResourceCacheKey{sourceKey=").append(", width=");
        StringBuilder var6 = new StringBuilder("ResourceCacheKey{sourceKey=").append(this.d);
        StringBuilder var7 = new StringBuilder("ResourceCacheKey{sourceKey=").append(", height=");
        StringBuilder var8 = new StringBuilder("ResourceCacheKey{sourceKey=").append(this.e);
        StringBuilder var9 = new StringBuilder("ResourceCacheKey{sourceKey=").append(", decodedResourceClass=");
        StringBuilder var10 = new StringBuilder("ResourceCacheKey{sourceKey=").append(this.f);
        StringBuilder var11 = new StringBuilder("ResourceCacheKey{sourceKey=").append(", transformation='");
        StringBuilder var12 = new StringBuilder("ResourceCacheKey{sourceKey=").append(this.h);
        StringBuilder var13 = new StringBuilder("ResourceCacheKey{sourceKey=").append("', options=");
        StringBuilder var14 = new StringBuilder("ResourceCacheKey{sourceKey=").append(this.g);
        StringBuilder var15 = new StringBuilder("ResourceCacheKey{sourceKey=").append(125);
        String var16 = new StringBuilder("ResourceCacheKey{sourceKey=").toString();
        return var16;
    }
}
