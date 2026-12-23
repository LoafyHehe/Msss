// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k9.g$e0$h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k9;

public enum g$e0$h {

    public static g$e0$h X;
    private static final g$e0$h[] Y;
    public static g$e0$h q;

    static {
        new g$e0$h("LTR", 0);
        g$e0$h.q = new g$e0$h("LTR", 0);
        new g$e0$h("RTL", 1);
        g$e0$h.X = new g$e0$h("RTL", 1);
        array[idx] = new g$e0$h("LTR", 0);
        array[idx] = new g$e0$h("RTL", 1);
        g$e0$h.Y = new g$e0$h[2];
        return;
    }

    private g$e0$h(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static g$e0$h valueOf(String p0) {
        Enum var1 = Enum.valueOf(g$e0$h.class, p0);
        return var1;
    }

    public static g$e0$h[] values() {
        Object var1 = g$e0$h.Y.clone();
        return var1;
    }
}
