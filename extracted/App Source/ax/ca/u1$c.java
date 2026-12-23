// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.u1$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public enum u1$c {

    public static u1$c X;
    public static u1$c Y;
    public static u1$c Z;
    public static u1$c n0;
    private static final u1$c[] o0;
    public static u1$c q;

    static {
        u1$c var1 = new u1$c("PATH", 0);
        u1$c.q = var1;
        u1$c var2 = new u1$c("PROPERTIES_ERROR", 1);
        u1$c.X = var2;
        u1$c var3 = new u1$c("PAYLOAD_TOO_LARGE", 2);
        u1$c.Y = var3;
        u1$c var4 = new u1$c("CONTENT_HASH_MISMATCH", 3);
        u1$c.Z = var4;
        u1$c var5 = new u1$c("OTHER", 4);
        u1$c.n0 = var5;
        new u1$c[5][0] = var1;
        new u1$c[5][1] = var2;
        new u1$c[5][2] = var3;
        new u1$c[5][3] = var4;
        new u1$c[5][4] = var5;
        u1$c.o0 = new u1$c[5];
        return;
    }

    private u1$c(String p0, int p1) {
        super(p0, p1);
        return;
    }

    public static u1$c valueOf(String p0) {
        Enum var1 = Enum.valueOf(u1$c.class, p0);
        return var1;
    }

    public static u1$c[] values() {
        Object var1 = u1$c.o0.clone();
        return var1;
    }
}
