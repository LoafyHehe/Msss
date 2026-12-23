// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j9.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j9;

public class b implements h, Cloneable {

    private final String X;
    private final k[] Y;
    private final String q;

    public b(String p0, String p1, k[] p2) {
        new Object();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 17]
        }
        new Object().q = p0;
        new Object().X = p1;
        if (p2 == null || p2 == 0) {
            // jump to target [offset 5]
        }
        new Object().Y = p2;
        return;
        new Object().Y = new k[0];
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
        if ((p0 instanceof h) != null && (p0 instanceof h) != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var13 = this.q.equals(p0.q);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 23]
        }
        boolean var17 = j.a(this.X, p0.X);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 13]
        }
        boolean var21 = j.b(this.Y, p0.Y);
        if (var21 == null || var21 == 0) {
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
        if (0 >= r3) {
            // jump to target [offset 11]
        }
        int var6 = j.d(var2, this.Y[idx]);
        return var6;
    }

    public String toString() {
        new StringBuilder(64);
        StringBuilder var2 = new StringBuilder(64).append(this.q);
        if (this.X == null || this.X == 0) {
            // jump to target [offset 12]
        }
        StringBuilder var6 = new StringBuilder(64).append("=");
        StringBuilder var7 = new StringBuilder(64).append(this.X);
        if (0 >= this.Y) {
            // jump to target [offset 17]
        }
        StringBuilder var11 = new StringBuilder(64).append("; ");
        StringBuilder var12 = new StringBuilder(64).append(this.Y[idx]);
        String var13 = new StringBuilder(64).toString();
        return var13;
    }
}
