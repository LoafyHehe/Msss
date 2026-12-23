// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.z0$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public enum z0$c {

    public static z0$c X;
    public static z0$c Y;
    public static z0$c Z;
    private static final z0$c[] n0;
    public static z0$c q;

    static {
        new z0$c("PATH", 0);
        z0$c.q = new z0$c("PATH", 0);
        new z0$c("INVALID_ARGUMENT", 1);
        z0$c.X = new z0$c("INVALID_ARGUMENT", 1);
        new z0$c("INTERNAL_ERROR", 2);
        z0$c.Y = new z0$c("INTERNAL_ERROR", 2);
        new z0$c("OTHER", 3);
        z0$c.Z = new z0$c("OTHER", 3);
        array[idx] = new z0$c("PATH", 0);
        array[idx] = new z0$c("INVALID_ARGUMENT", 1);
        array[idx] = new z0$c("INTERNAL_ERROR", 2);
        array[idx] = new z0$c("OTHER", 3);
        z0$c.n0 = new z0$c[4];
        return;
    }

    private z0$c(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static z0$c valueOf(String p0) {
        Enum var1 = Enum.valueOf(z0$c.class, p0);
        return var1;
    }

    public static z0$c[] values() {
        Object var1 = z0$c.n0.clone();
        return var1;
    }
}
