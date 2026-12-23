// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a0.u (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a0;

public final class u {

    public static final Object a;

    static {
        Object var1 = new Object();
        u.a = var1;
        return;
    }

    public static final Object a(t p0, int p1) {
        Class var1 = p0.getClass();
        int var2 = a.a(p0.Z, p1, p0.X);
        if (var2 >= 0) {
            if (p0.Y[var2] == u.a) {
            } else {
                return p0.Y[var2];
            }
        }
        return null;
    }

    public static final void b(t p0) {
        if (0 < p0.Z) {
            if (p0.Y[0] != u.a) {
                if (0 != 0) {
                    p0.X[0] = p0.X[0];
                    p0.Y[0] = p0.Y[0];
                    p0.Y[0] = 0;
                }
            }
            continue;
        }
        p0.q = false;
        p0.Z = 0;
        return;
    }
}
