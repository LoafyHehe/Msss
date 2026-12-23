// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k9.g$e0$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k9;

public enum g$e0$c {

    public static g$e0$c X;
    public static g$e0$c Y;
    private static final g$e0$c[] Z;
    public static g$e0$c q;

    static {
        new g$e0$c("Butt", 0);
        g$e0$c.q = new g$e0$c("Butt", 0);
        new g$e0$c("Round", 1);
        g$e0$c.X = new g$e0$c("Round", 1);
        new g$e0$c("Square", 2);
        g$e0$c.Y = new g$e0$c("Square", 2);
        array[idx] = new g$e0$c("Butt", 0);
        array[idx] = new g$e0$c("Round", 1);
        array[idx] = new g$e0$c("Square", 2);
        g$e0$c.Z = new g$e0$c[3];
        return;
    }

    private g$e0$c(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static g$e0$c valueOf(String p0) {
        Enum var1 = Enum.valueOf(g$e0$c.class, p0);
        return var1;
    }

    public static g$e0$c[] values() {
        Object var1 = g$e0$c.Z.clone();
        return var1;
    }
}
