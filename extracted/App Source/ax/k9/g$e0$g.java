// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k9.g$e0$g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k9;

public enum g$e0$g {

    public static g$e0$g X;
    public static g$e0$g Y;
    public static g$e0$g Z;
    public static g$e0$g n0;
    private static final g$e0$g[] o0;
    public static g$e0$g q;

    static {
        new g$e0$g("None", 0);
        g$e0$g.q = new g$e0$g("None", 0);
        new g$e0$g("Underline", 1);
        g$e0$g.X = new g$e0$g("Underline", 1);
        new g$e0$g("Overline", 2);
        g$e0$g.Y = new g$e0$g("Overline", 2);
        new g$e0$g("LineThrough", 3);
        g$e0$g.Z = new g$e0$g("LineThrough", 3);
        new g$e0$g("Blink", 4);
        g$e0$g.n0 = new g$e0$g("Blink", 4);
        array[idx] = new g$e0$g("None", 0);
        array[idx] = new g$e0$g("Underline", 1);
        array[idx] = new g$e0$g("Overline", 2);
        array[idx] = new g$e0$g("LineThrough", 3);
        array[idx] = new g$e0$g("Blink", 4);
        g$e0$g.o0 = new g$e0$g[5];
        return;
    }

    private g$e0$g(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static g$e0$g valueOf(String p0) {
        Enum var1 = Enum.valueOf(g$e0$g.class, p0);
        return var1;
    }

    public static g$e0$g[] values() {
        Object var1 = g$e0$g.o0.clone();
        return var1;
    }
}
