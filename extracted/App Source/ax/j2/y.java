// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j2.y (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j2;

import java.util.List;

public final class y {

    private final y$a[] a;
    public final long b;

    public y(long p0, List p1) {
        Object[] var1 = p1.toArray(new y$a[0]);
        new y(p0, r3, var1);
        return;
    }

    public y(long p0, y$a[] p1) {
        new Object();
        new Object().b = p0;
        new Object().a = p1;
        return;
    }

    public y(List p0) {
        Object[] var1 = p0.toArray(new y$a[0]);
        new y(var1);
        return;
    }

    public y(y$a[] p0) {
        new y(-9223372036854775807L, r1, p0);
        return;
    }

    public y a(y$a[] p0) {
        if (r0 != null && r0 != 0) {
            // jump to target [offset 3]
        }
        return this;
        Object[] var5 = l0.h1(this.a, p0);
        new y(this.b, r2, var5);
        return new y(this.b, r2, var5);
    }

    public y b(y p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return this;
        y var5 = this.a(p0.a);
        return var5;
    }

    public y c(long p0) {
        if (r2 != null && r2 != 0) {
            // jump to target [offset 3]
        }
        return this;
        new y(p0, r5, this.a);
        return new y(p0, r5, this.a);
    }

    public y$a d(int p0) {
        return this.a[idx];
    }

    public int e() {
        return this.a;
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 32]
        }
        Class var8 = p0.getClass();
        if (y.class == var8) {
            // jump to target [offset 3]
        }
        boolean var12 = Arrays.equals(this.a, p0.a);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 11]
        }
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        int var1 = Arrays.hashCode(this.a);
        int var2 = h.e(this.b, r2);
        return var2;
    }

    public String toString() {
        new StringBuilder("entries=");
        String var2 = Arrays.toString(this.a);
        StringBuilder var3 = new StringBuilder("entries=").append(var2);
        if (r5 != null && r5 != 0) {
            // jump to target [offset 5]
        }
        new StringBuilder(", presentationTimeUs=");
        StringBuilder var8 = new StringBuilder(", presentationTimeUs=").append(this.b, -9223372036854775807L);
        String var9 = new StringBuilder(", presentationTimeUs=").toString();
        StringBuilder var10 = new StringBuilder("entries=").append(var9);
        String var11 = new StringBuilder("entries=").toString();
        return var11;
    }
}
