// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.x1$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public enum x1$c {

    public static x1$c X;
    public static x1$c Y;
    public static x1$c Z;
    public static x1$c n0;
    public static x1$c o0;
    public static x1$c p0;
    public static x1$c q;
    public static x1$c q0;
    public static x1$c r0;
    public static x1$c s0;
    private static final x1$c[] t0;

    static {
        x1$c var1 = new x1$c("NOT_FOUND", 0);
        x1$c.q = var1;
        x1$c var2 = new x1$c("INCORRECT_OFFSET", 1);
        x1$c.X = var2;
        x1$c var3 = new x1$c("CLOSED", 2);
        x1$c.Y = var3;
        x1$c var4 = new x1$c("NOT_CLOSED", 3);
        x1$c.Z = var4;
        x1$c var5 = new x1$c("TOO_LARGE", 4);
        x1$c.n0 = var5;
        x1$c var6 = new x1$c("CONCURRENT_SESSION_INVALID_OFFSET", 5);
        x1$c.o0 = var6;
        x1$c var7 = new x1$c("CONCURRENT_SESSION_INVALID_DATA_SIZE", 6);
        x1$c.p0 = var7;
        x1$c var8 = new x1$c("PAYLOAD_TOO_LARGE", 7);
        x1$c.q0 = var8;
        x1$c var9 = new x1$c("OTHER", 8);
        x1$c.r0 = var9;
        x1$c var10 = new x1$c("CONTENT_HASH_MISMATCH", 9);
        x1$c.s0 = var10;
        new x1$c[10][0] = var1;
        new x1$c[10][1] = var2;
        new x1$c[10][2] = var3;
        new x1$c[10][3] = var4;
        new x1$c[10][4] = var5;
        new x1$c[10][5] = var6;
        new x1$c[10][6] = var7;
        new x1$c[10][7] = var8;
        new x1$c[10][8] = var9;
        new x1$c[10][9] = var10;
        x1$c.t0 = new x1$c[10];
        return;
    }

    private x1$c(String p0, int p1) {
        super(p0, p1);
        return;
    }

    public static x1$c valueOf(String p0) {
        Enum var1 = Enum.valueOf(x1$c.class, p0);
        return var1;
    }

    public static x1$c[] values() {
        Object var1 = x1$c.t0.clone();
        return var1;
    }
}
