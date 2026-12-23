// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ia.g$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ia;

public enum g$c {

    public static g$c X;
    public static g$c Y;
    private static final g$c[] Z;
    public static g$c q;

    static {
        new g$c("INDIVIDUAL", 0);
        g$c.q = new g$c("INDIVIDUAL", 0);
        new g$c("TEAM", 1);
        g$c.X = new g$c("TEAM", 1);
        new g$c("OTHER", 2);
        g$c.Y = new g$c("OTHER", 2);
        array[idx] = new g$c("INDIVIDUAL", 0);
        array[idx] = new g$c("TEAM", 1);
        array[idx] = new g$c("OTHER", 2);
        g$c.Z = new g$c[3];
        return;
    }

    private g$c(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static g$c valueOf(String p0) {
        Enum var1 = Enum.valueOf(g$c.class, p0);
        return var1;
    }

    public static g$c[] values() {
        Object var1 = g$c.Z.clone();
        return var1;
    }
}
