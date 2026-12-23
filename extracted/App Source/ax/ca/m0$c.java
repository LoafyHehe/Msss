// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.m0$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public enum m0$c {

    public static m0$c X;
    public static m0$c Y;
    public static m0$c Z;
    public static m0$c n0;
    public static m0$c o0;
    public static m0$c p0;
    public static m0$c q;
    public static m0$c q0;
    private static final m0$c[] r0;

    static {
        m0$c var1 = new m0$c("MALFORMED_PATH", 0);
        m0$c.q = var1;
        m0$c var3 = new m0$c("NOT_FOUND", 1);
        m0$c.X = var3;
        m0$c var5 = new m0$c("NOT_FILE", 2);
        m0$c.Y = var5;
        m0$c var7 = new m0$c("NOT_FOLDER", 3);
        m0$c.Z = var7;
        m0$c var9 = new m0$c("RESTRICTED_CONTENT", 4);
        m0$c.n0 = var9;
        m0$c var11 = new m0$c("UNSUPPORTED_CONTENT_TYPE", 5);
        m0$c.o0 = var11;
        m0$c var13 = new m0$c("LOCKED", 6);
        m0$c.p0 = var13;
        m0$c var15 = new m0$c("OTHER", 7);
        m0$c.q0 = var15;
        new m0$c[8][0] = var1;
        new m0$c[8][1] = var3;
        new m0$c[8][2] = var5;
        new m0$c[8][3] = var7;
        new m0$c[8][4] = var9;
        new m0$c[8][5] = var11;
        new m0$c[8][6] = var13;
        new m0$c[8][7] = var15;
        m0$c.r0 = new m0$c[8];
        return;
    }

    private m0$c(String p0, int p1) {
        super(p0, p1);
        return;
    }

    public static m0$c valueOf(String p0) {
        Enum var1 = Enum.valueOf(m0$c.class, p0);
        return var1;
    }

    public static m0$c[] values() {
        Object var1 = m0$c.r0.clone();
        return var1;
    }
}
