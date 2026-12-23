// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k9.g$k (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k9;

enum g$k {

    public static g$k X;
    public static g$k Y;
    private static final g$k[] Z;
    public static g$k q;

    static {
        new g$k("pad", 0);
        g$k.q = new g$k("pad", 0);
        new g$k("reflect", 1);
        g$k.X = new g$k("reflect", 1);
        new g$k("repeat", 2);
        g$k.Y = new g$k("repeat", 2);
        array[idx] = new g$k("pad", 0);
        array[idx] = new g$k("reflect", 1);
        array[idx] = new g$k("repeat", 2);
        g$k.Z = new g$k[3];
        return;
    }

    private g$k(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static g$k valueOf(String p0) {
        Enum var1 = Enum.valueOf(g$k.class, p0);
        return var1;
    }

    public static g$k[] values() {
        Object var1 = g$k.Z.clone();
        return var1;
    }
}
