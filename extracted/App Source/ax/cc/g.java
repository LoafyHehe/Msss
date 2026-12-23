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
        Object var1 = new Object();
        var1.a = Boolean.FALSE;
        g var2 = new g(var1);
        g.Y = var2;
        return;
    }

    public g(f p0) {
        super();
        boolean var1 = p0.a.booleanValue();
        this.q = var1;
        this.X = p0.b;
        return;
    }

    public final boolean equals(Object p0) {
        if (p0 == this) {
            return true;
        }
        if (!(p0 instanceof g)) {
            return false;
        }
        boolean var1 = j.a(null, null);
        if (var1) {
            if (this.q == p0.q) {
                boolean var2 = j.a(this.X, p0.X);
                if (var2) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Boolean var1 = Boolean.valueOf(this.q);
        new Object[3][0] = 0;
        new Object[3][1] = var1;
        new Object[3][2] = this.X;
        int var2 = Arrays.hashCode(new Object[3]);
        return var2;
    }
}
