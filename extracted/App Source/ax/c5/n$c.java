// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c5.n$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c5;

class n$c implements Comparable {

    public int X;
    public int q;

    public n$c(int p0, int p1) {
        new Object();
        new Object().q = p0;
        new Object().X = p1;
        return;
    }

    public int c(n$c p0) {
        return this.q;
    }

    public int compareTo(Object p0) {
        int var1 = this.c(p0);
        return var1;
    }

    public boolean equals(Object p0) {
        if ((p0 instanceof n$c) != null && (p0 instanceof n$c) != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (p0.q != this.q) {
            // jump to target [offset 10]
        }
        if (p0.X != this.X) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        return this.q;
    }

    public String toString() {
        new StringBuilder("(");
        StringBuilder var2 = new StringBuilder("(").append(this.q);
        StringBuilder var3 = new StringBuilder("(").append(", ");
        String var4 = y5.l(new StringBuilder("("), this.X, ")");
        return var4;
    }
}
