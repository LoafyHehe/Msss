// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k9.g$e0$f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k9;

public enum g$e0$f {

    public static g$e0$f X;
    public static g$e0$f Y;
    private static final g$e0$f[] Z;
    public static g$e0$f q;

    static {
        new g$e0$f("Start", 0);
        g$e0$f.q = new g$e0$f("Start", 0);
        new g$e0$f("Middle", 1);
        g$e0$f.X = new g$e0$f("Middle", 1);
        new g$e0$f("End", 2);
        g$e0$f.Y = new g$e0$f("End", 2);
        array[idx] = new g$e0$f("Start", 0);
        array[idx] = new g$e0$f("Middle", 1);
        array[idx] = new g$e0$f("End", 2);
        g$e0$f.Z = new g$e0$f[3];
        return;
    }

    private g$e0$f(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static g$e0$f valueOf(String p0) {
        Enum var1 = Enum.valueOf(g$e0$f.class, p0);
        return var1;
    }

    public static g$e0$f[] values() {
        Object var1 = g$e0$f.Z.clone();
        return var1;
    }
}
