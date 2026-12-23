// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k9.g$e0$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k9;

public enum g$e0$b {

    public static g$e0$b X;
    public static g$e0$b Y;
    private static final g$e0$b[] Z;
    public static g$e0$b q;

    static {
        new g$e0$b("Normal", 0);
        g$e0$b.q = new g$e0$b("Normal", 0);
        new g$e0$b("Italic", 1);
        g$e0$b.X = new g$e0$b("Italic", 1);
        new g$e0$b("Oblique", 2);
        g$e0$b.Y = new g$e0$b("Oblique", 2);
        array[idx] = new g$e0$b("Normal", 0);
        array[idx] = new g$e0$b("Italic", 1);
        array[idx] = new g$e0$b("Oblique", 2);
        g$e0$b.Z = new g$e0$b[3];
        return;
    }

    private g$e0$b(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static g$e0$b valueOf(String p0) {
        Enum var1 = Enum.valueOf(g$e0$b.class, p0);
        return var1;
    }

    public static g$e0$b[] values() {
        Object var1 = g$e0$b.Z.clone();
        return var1;
    }
}
