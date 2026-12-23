// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.aa.g$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.aa;

public enum g$c {

    public static g$c X;
    private static final g$c[] Y;
    public static g$c q;

    static {
        g$c var1 = new g$c("FILTER_SOME", 0);
        g$c.q = var1;
        g$c var2 = new g$c("OTHER", 1);
        g$c.X = var2;
        new g$c[2][0] = var1;
        new g$c[2][1] = var2;
        g$c.Y = new g$c[2];
        return;
    }

    private g$c(String p0, int p1) {
        super(p0, p1);
        return;
    }

    public static g$c valueOf(String p0) {
        Enum var1 = Enum.valueOf(g$c.class, p0);
        return var1;
    }

    public static g$c[] values() {
        Object var1 = g$c.Y.clone();
        return var1;
    }
}
