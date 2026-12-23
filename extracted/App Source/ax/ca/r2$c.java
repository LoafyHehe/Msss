// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.r2$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public enum r2$c {

    public static r2$c X;
    public static r2$c Y;
    public static r2$c Z;
    public static r2$c n0;
    public static r2$c o0;
    public static r2$c p0;
    public static r2$c q;
    public static r2$c q0;
    public static r2$c r0;
    private static final r2$c[] s0;

    static {
        r2$c var1 = new r2$c("MALFORMED_PATH", 0);
        r2$c.q = var1;
        r2$c var3 = new r2$c("CONFLICT", 1);
        r2$c.X = var3;
        r2$c var5 = new r2$c("NO_WRITE_PERMISSION", 2);
        r2$c.Y = var5;
        r2$c var7 = new r2$c("INSUFFICIENT_SPACE", 3);
        r2$c.Z = var7;
        r2$c var9 = new r2$c("DISALLOWED_NAME", 4);
        r2$c.n0 = var9;
        r2$c var11 = new r2$c("TEAM_FOLDER", 5);
        r2$c.o0 = var11;
        r2$c var13 = new r2$c("OPERATION_SUPPRESSED", 6);
        r2$c.p0 = var13;
        r2$c var15 = new r2$c("TOO_MANY_WRITE_OPERATIONS", 7);
        r2$c.q0 = var15;
        r2$c var17 = new r2$c("OTHER", 8);
        r2$c.r0 = var17;
        new r2$c[9][0] = var1;
        new r2$c[9][1] = var3;
        new r2$c[9][2] = var5;
        new r2$c[9][3] = var7;
        new r2$c[9][4] = var9;
        new r2$c[9][5] = var11;
        new r2$c[9][6] = var13;
        new r2$c[9][7] = var15;
        new r2$c[9][8] = var17;
        r2$c.s0 = new r2$c[9];
        return;
    }

    private r2$c(String p0, int p1) {
        super(p0, p1);
        return;
    }

    public static r2$c valueOf(String p0) {
        Enum var1 = Enum.valueOf(r2$c.class, p0);
        return var1;
    }

    public static r2$c[] values() {
        Object var1 = r2$c.s0.clone();
        return var1;
    }
}
