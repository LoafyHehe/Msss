// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k9.g$e0$d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k9;

public enum g$e0$d {

    public static g$e0$d X;
    public static g$e0$d Y;
    private static final g$e0$d[] Z;
    public static g$e0$d q;

    static {
        new g$e0$d("Miter", 0);
        g$e0$d.q = new g$e0$d("Miter", 0);
        new g$e0$d("Round", 1);
        g$e0$d.X = new g$e0$d("Round", 1);
        new g$e0$d("Bevel", 2);
        g$e0$d.Y = new g$e0$d("Bevel", 2);
        array[idx] = new g$e0$d("Miter", 0);
        array[idx] = new g$e0$d("Round", 1);
        array[idx] = new g$e0$d("Bevel", 2);
        g$e0$d.Z = new g$e0$d[3];
        return;
    }

    private g$e0$d(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static g$e0$d valueOf(String p0) {
        Enum var1 = Enum.valueOf(g$e0$d.class, p0);
        return var1;
    }

    public static g$e0$d[] values() {
        Object var1 = g$e0$d.Z.clone();
        return var1;
    }
}
