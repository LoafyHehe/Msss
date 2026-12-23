// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k9.g$e0$e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k9;

public enum g$e0$e {

    public static g$e0$e X;
    public static g$e0$e Y;
    private static final g$e0$e[] Z;
    public static g$e0$e q;

    static {
        new g$e0$e("auto", 0);
        g$e0$e.q = new g$e0$e("auto", 0);
        new g$e0$e("optimizeQuality", 1);
        g$e0$e.X = new g$e0$e("optimizeQuality", 1);
        new g$e0$e("optimizeSpeed", 2);
        g$e0$e.Y = new g$e0$e("optimizeSpeed", 2);
        array[idx] = new g$e0$e("auto", 0);
        array[idx] = new g$e0$e("optimizeQuality", 1);
        array[idx] = new g$e0$e("optimizeSpeed", 2);
        g$e0$e.Z = new g$e0$e[3];
        return;
    }

    private g$e0$e(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static g$e0$e valueOf(String p0) {
        Enum var1 = Enum.valueOf(g$e0$e.class, p0);
        return var1;
    }

    public static g$e0$e[] values() {
        Object var1 = g$e0$e.Z.clone();
        return var1;
    }
}
