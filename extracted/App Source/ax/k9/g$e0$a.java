// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k9.g$e0$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k9;

public enum g$e0$a {

    public static g$e0$a X;
    private static final g$e0$a[] Y;
    public static g$e0$a q;

    static {
        new g$e0$a("NonZero", 0);
        g$e0$a.q = new g$e0$a("NonZero", 0);
        new g$e0$a("EvenOdd", 1);
        g$e0$a.X = new g$e0$a("EvenOdd", 1);
        array[idx] = new g$e0$a("NonZero", 0);
        array[idx] = new g$e0$a("EvenOdd", 1);
        g$e0$a.Y = new g$e0$a[2];
        return;
    }

    private g$e0$a(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static g$e0$a valueOf(String p0) {
        Enum var1 = Enum.valueOf(g$e0$a.class, p0);
        return var1;
    }

    public static g$e0$a[] values() {
        Object var1 = g$e0$a.Y.clone();
        return var1;
    }
}
