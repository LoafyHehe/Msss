// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c5.n$d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c5;

import java.util.List;

class n$d implements Comparable {

    public n$c X;
    public n$c Y;
    public n$c Z;
    public n$c n0;
    public final int q;

    public n$d(List p0, int p1) {
        new Object();
        new n$c(p1, p1);
        int var3 = Collections.binarySearch(p0, new n$c(p1, p1));
        if (var3 < 0) {
            // jump to target [offset 13]
        }
        new Object().q = 3;
        Object var8 = p0.get(var3);
        new Object().X = var8;
        return;
        if (var3 != null && var3 != 0) {
            // jump to target [offset 13]
        }
        new Object().q = 1;
        Object var15 = var8.get(0);
        new Object().Z = var15;
        return;
        int var18 = var15.size();
        if (var3 != var18) {
            // jump to target [offset 31]
        }
        int var22 = var15.size();
        Object var23 = var15.get(var22);
        if (var23.q > p1) {
            // jump to target [offset 11]
        }
        if (p1 > var23.X) {
            // jump to target [offset 7]
        }
        new Object().q = 3;
        new Object().X = var23;
        return;
        new Object().q = 0;
        new Object().n0 = var23;
        return;
        Object var36 = var23.get(0);
        if (var36.q > p1) {
            // jump to target [offset 17]
        }
        if (p1 > var36.X) {
            // jump to target [offset 13]
        }
        new Object().q = 3;
        Object var44 = var23.get(0);
        new Object().X = var44;
        return;
        new Object().q = 2;
        Object var48 = var44.get(0);
        new Object().X = var48;
        Object var50 = var44.get(var23.X);
        new Object().Y = var50;
        return;
    }

    public int c(n$d p0) {
        int var1 = this.f();
        int var2 = p0.f();
        return var1;
    }

    public int compareTo(Object p0) {
        int var1 = this.c(p0);
        return var1;
    }

    public boolean equals(Object p0) {
        if ((p0 instanceof n$d) != null && (p0 instanceof n$d) != 0) {
            // jump to target [offset 3]
        }
        return 0;
        int var5 = this.f();
        int var6 = p0.f();
        if (var5 != var6) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public int f() {
        if (this.q != 1) {
            // jump to target [offset 8]
        }
        return this.Z.q;
        if (this.Z.q != null && this.Z.q != 0) {
            // jump to target [offset 8]
        }
        return this.n0.X;
        if (this.n0.X != 2) {
            // jump to target [offset 6]
        }
        return this.X.X;
        return this.X.q;
    }

    public int hashCode() {
        return this.Z.q;
    }
}
