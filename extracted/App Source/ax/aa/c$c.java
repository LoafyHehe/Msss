// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.aa.c$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.aa;

public enum c$c {

    public static c$c X;
    public static c$c Y;
    public static c$c Z;
    public static c$c n0;
    public static c$c o0;
    private static final c$c[] p0;
    public static c$c q;

    static {
        new c$c("MALFORMED_PATH", 0);
        c$c.q = new c$c("MALFORMED_PATH", 0);
        new c$c("NOT_FOUND", 1);
        c$c.X = new c$c("NOT_FOUND", 1);
        new c$c("NOT_FILE", 2);
        c$c.Y = new c$c("NOT_FILE", 2);
        new c$c("NOT_FOLDER", 3);
        c$c.Z = new c$c("NOT_FOLDER", 3);
        new c$c("RESTRICTED_CONTENT", 4);
        c$c.n0 = new c$c("RESTRICTED_CONTENT", 4);
        new c$c("OTHER", 5);
        c$c.o0 = new c$c("OTHER", 5);
        array[idx] = new c$c("MALFORMED_PATH", 0);
        array[idx] = new c$c("NOT_FOUND", 1);
        array[idx] = new c$c("NOT_FILE", 2);
        array[idx] = new c$c("NOT_FOLDER", 3);
        array[idx] = new c$c("RESTRICTED_CONTENT", 4);
        array[idx] = new c$c("OTHER", 5);
        c$c.p0 = new c$c[6];
        return;
    }

    private c$c(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static c$c valueOf(String p0) {
        Enum var1 = Enum.valueOf(c$c.class, p0);
        return var1;
    }

    public static c$c[] values() {
        Object var1 = c$c.p0.clone();
        return var1;
    }
}
