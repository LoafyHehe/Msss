// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f8.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f8;

public enum g {

    public static g X;
    public static g Y;
    public static g Z;
    private static final g[] n0;
    public static g q;

    static {
        new g("IMMEDIATE", 0);
        g.q = new g("IMMEDIATE", 0);
        new g("HIGH", 1);
        g.X = new g("HIGH", 1);
        new g("NORMAL", 2);
        g.Y = new g("NORMAL", 2);
        new g("LOW", 3);
        g.Z = new g("LOW", 3);
        array[idx] = new g("IMMEDIATE", 0);
        array[idx] = new g("HIGH", 1);
        array[idx] = new g("NORMAL", 2);
        array[idx] = new g("LOW", 3);
        g.n0 = new g[4];
        return;
    }

    private g(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static g valueOf(String p0) {
        Enum var1 = Enum.valueOf(g.class, p0);
        return var1;
    }

    public static g[] values() {
        Object var1 = g.n0.clone();
        return var1;
    }
}
