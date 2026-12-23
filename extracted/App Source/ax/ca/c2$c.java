// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.c2$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public enum c2$c {

    public static c2$c X;
    public static c2$c Y;
    public static c2$c Z;
    public static c2$c n0;
    public static c2$c o0;
    public static c2$c p0;
    public static c2$c q;
    public static c2$c q0;
    public static c2$c r0;
    public static c2$c s0;
    public static c2$c t0;
    private static final c2$c[] u0;

    static {
        c2$c var1 = new c2$c("LOOKUP_FAILED", 0);
        c2$c.q = var1;
        c2$c var3 = new c2$c("PATH", 1);
        c2$c.X = var3;
        c2$c var5 = new c2$c("PROPERTIES_ERROR", 2);
        c2$c.Y = var5;
        c2$c var7 = new c2$c("TOO_MANY_SHARED_FOLDER_TARGETS", 3);
        c2$c.Z = var7;
        c2$c var9 = new c2$c("TOO_MANY_WRITE_OPERATIONS", 4);
        c2$c.n0 = var9;
        c2$c var11 = new c2$c("CONCURRENT_SESSION_DATA_NOT_ALLOWED", 5);
        c2$c.o0 = var11;
        c2$c var13 = new c2$c("CONCURRENT_SESSION_NOT_CLOSED", 6);
        c2$c.p0 = var13;
        c2$c var15 = new c2$c("CONCURRENT_SESSION_MISSING_DATA", 7);
        c2$c.q0 = var15;
        c2$c var17 = new c2$c("PAYLOAD_TOO_LARGE", 8);
        c2$c.r0 = var17;
        c2$c var19 = new c2$c("CONTENT_HASH_MISMATCH", 9);
        c2$c.s0 = var19;
        c2$c var21 = new c2$c("OTHER", 10);
        c2$c.t0 = var21;
        new c2$c[11][0] = var1;
        new c2$c[11][1] = var3;
        new c2$c[11][2] = var5;
        new c2$c[11][3] = var7;
        new c2$c[11][4] = var9;
        new c2$c[11][5] = var11;
        new c2$c[11][6] = var13;
        new c2$c[11][7] = var15;
        new c2$c[11][8] = var17;
        new c2$c[11][9] = var19;
        new c2$c[11][10] = var21;
        c2$c.u0 = new c2$c[11];
        return;
    }

    private c2$c(String p0, int p1) {
        super(p0, p1);
        return;
    }

    public static c2$c valueOf(String p0) {
        Enum var1 = Enum.valueOf(c2$c.class, p0);
        return var1;
    }

    public static c2$c[] values() {
        Object var1 = c2$c.u0.clone();
        return var1;
    }
}
