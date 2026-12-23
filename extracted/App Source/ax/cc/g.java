// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.cc.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.cc;

@Deprecated
public final class g implements a$d {

    public static final g Y;
    public final String X;
    public final boolean q;

    static {
        new Object();
        new Object().a = Boolean.FALSE;
        new g(new Object());
        g.Y = new g(new Object());
        return;
    }

    public g(f p0) {
        new Object();
        boolean var2 = p0.a.booleanValue();
        new Object().q = var2;
        new Object().X = p0.b;
        return;
    }

    public final boolean equals(Object p0) {
        if (p0 != this) {
            // jump to target [offset 3]
        }
        return 1;
        if ((p0 instanceof g) != null && (p0 instanceof g) != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var9 = j.a(0, 0);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 19]
        }
        if (this.q != p0.q) {
            // jump to target [offset 13]
        }
        boolean var16 = j.a(this.X, p0.X);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public final int hashCode() {
        Boolean var1 = Boolean.valueOf(this.q);
        array[idx] = 0;
        array[idx] = var1;
        array[idx] = this.X;
        int var5 = Arrays.hashCode(new Object[3]);
        return var5;
    }
}
