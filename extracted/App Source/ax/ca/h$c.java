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
        new h$c("PATH_LOOKUP", 0);
        h$c.q = new h$c("PATH_LOOKUP", 0);
        new h$c("PATH_WRITE", 1);
        h$c.X = new h$c("PATH_WRITE", 1);
        new h$c("TOO_MANY_WRITE_OPERATIONS", 2);
        h$c.Y = new h$c("TOO_MANY_WRITE_OPERATIONS", 2);
        new h$c("TOO_MANY_FILES", 3);
        h$c.Z = new h$c("TOO_MANY_FILES", 3);
        new h$c("OTHER", 4);
        h$c.n0 = new h$c("OTHER", 4);
        array[idx] = new h$c("PATH_LOOKUP", 0);
        array[idx] = new h$c("PATH_WRITE", 1);
        array[idx] = new h$c("TOO_MANY_WRITE_OPERATIONS", 2);
        array[idx] = new h$c("TOO_MANY_FILES", 3);
        array[idx] = new h$c("OTHER", 4);
        h$c.o0 = new h$c[5];
        return;
    }

    private h$c(String p0, int p1) {
        new Enum(p0, p1);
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
