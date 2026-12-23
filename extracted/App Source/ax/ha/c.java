// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ha.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ha;

public enum c {

    public static c X;
    public static c Y;
    private static final c[] Z;
    public static c q;

    static {
        new c("MEMBERS", 0);
        c.q = new c("MEMBERS", 0);
        new c("ANYONE", 1);
        c.X = new c("ANYONE", 1);
        new c("OTHER", 2);
        c.Y = new c("OTHER", 2);
        array[idx] = new c("MEMBERS", 0);
        array[idx] = new c("ANYONE", 1);
        array[idx] = new c("OTHER", 2);
        c.Z = new c[3];
        return;
    }

    private c(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static c valueOf(String p0) {
        Enum var1 = Enum.valueOf(c.class, p0);
        return var1;
    }

    public static c[] values() {
        Object var1 = c.Z.clone();
        return var1;
    }
}
