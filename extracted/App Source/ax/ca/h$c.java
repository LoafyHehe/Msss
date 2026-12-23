// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.h$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public enum h$c {

    public static h$c X;
    public static h$c Y;
    public static h$c Z;
    public static h$c n0;
    private static final h$c[] o0;
    public static h$c q;

    static {
        h$c var1 = new h$c("PATH_LOOKUP", 0);
        h$c.q = var1;
        h$c var2 = new h$c("PATH_WRITE", 1);
        h$c.X = var2;
        h$c var3 = new h$c("TOO_MANY_WRITE_OPERATIONS", 2);
        h$c.Y = var3;
        h$c var4 = new h$c("TOO_MANY_FILES", 3);
        h$c.Z = var4;
        h$c var5 = new h$c("OTHER", 4);
        h$c.n0 = var5;
        new h$c[5][0] = var1;
        new h$c[5][1] = var2;
        new h$c[5][2] = var3;
        new h$c[5][3] = var4;
        new h$c[5][4] = var5;
        h$c.o0 = new h$c[5];
        return;
    }

    private h$c(String p0, int p1) {
        super(p0, p1);
        return;
    }

    public static h$c valueOf(String p0) {
        Enum var1 = Enum.valueOf(h$c.class, p0);
        return var1;
    }

    public static h$c[] values() {
        Object var1 = h$c.o0.clone();
        return var1;
    }
}
