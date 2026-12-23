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
        super();
        n$c var1 = new n$c(p1, p1);
        int var2 = Collections.binarySearch(p0, var1);
        if (var2 >= 0) {
            this.q = 3;
            Object var3 = p0.get(var2);
            this.X = var3;
            return;
        }
        if ((~var2) == 0) {
            this.q = 1;
            Object var4 = p0.get(0);
            this.Z = var4;
            return;
        }
        int var5 = p0.size();
        if ((~var2) == var5) {
            int var6 = p0.size();
            Object var7 = p0.get((var6 - 1));
            if (var7.q <= p1) {
                if (p1 <= var7.X) {
                    this.q = 3;
                    this.X = var7;
                    return;
                }
            }
            this.q = 0;
            this.n0 = var7;
            return;
        }
        Object var8 = p0.get(((~var2) + -1));
        if (var8.q <= p1) {
            if (p1 <= var8.X) {
                this.q = 3;
                Object var9 = p0.get(((~var2) + -1));
                this.X = var9;
                return;
            }
        }
        this.q = 2;
        Object var10 = p0.get(((~var2) + -1));
        this.X = var10;
        Object var11 = p0.get((~var2));
        this.Y = var11;
        return;
    }

    public int c(n$d p0) {
        int var1 = this.f();
        int var2 = p0.f();
        return (var1 - var2);
    }

    public int compareTo(Object p0) {
        int var1 = this.c(p0);
        return var1;
    }

    public boolean equals(Object p0) {
        if (!(p0 instanceof n$d)) {
            return false;
        }
        int var1 = this.f();
        int var2 = p0.f();
        if (var1 == var2) {
            return true;
        }
        return false;
    }

    public int f() {
        if (this.q == 1) {
            return (this.Z.q - 1);
        }
        if (this.q == 0) {
            return (this.n0.X + 1);
        }
        if (this.q == 2) {
            return (this.X.X + 1);
        }
        return this.X.q;
    }

    public int hashCode() {
        return (((this.Z.q ^ this.n0.X) ^ this.X.X) ^ this.X.q);
    }
}
