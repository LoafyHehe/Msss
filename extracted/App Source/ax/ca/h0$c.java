// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.h0$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public enum h0$c {

    public static h0$c X;
    public static h0$c Y;
    private static final h0$c[] Z;
    public static h0$c q;

    static {
        new h0$c("PATH", 0);
        h0$c.q = new h0$c("PATH", 0);
        new h0$c("RESET", 1);
        h0$c.X = new h0$c("RESET", 1);
        new h0$c("OTHER", 2);
        h0$c.Y = new h0$c("OTHER", 2);
        array[idx] = new h0$c("PATH", 0);
        array[idx] = new h0$c("RESET", 1);
        array[idx] = new h0$c("OTHER", 2);
        h0$c.Z = new h0$c[3];
        return;
    }

    private h0$c(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static h0$c valueOf(String p0) {
        Enum var1 = Enum.valueOf(h0$c.class, p0);
        return var1;
    }

    public static h0$c[] values() {
        Object var1 = h0$c.Z.clone();
        return var1;
    }
}
