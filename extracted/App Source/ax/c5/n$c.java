// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c5.n$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c5;

class n$c implements Comparable {

    public int X;
    public int q;

    public n$c(int p0, int p1) {
        super();
        this.q = p0;
        this.X = p1;
        return;
    }

    public int c(n$c p0) {
        return (this.q - p0.q);
    }

    public int compareTo(Object p0) {
        int var1 = this.c(p0);
        return var1;
    }

    public boolean equals(Object p0) {
        if (!(p0 instanceof n$c)) {
            return false;
        }
        if (p0.q == this.q) {
            if (p0.X == this.X) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.q ^ this.X);
    }

    public String toString() {
        StringBuilder var1 = new StringBuilder("(");
        var1.append(this.q);
        var1.append(", ");
        String var2 = y5.l(var1, this.X, ")");
        return var2;
    }
}
