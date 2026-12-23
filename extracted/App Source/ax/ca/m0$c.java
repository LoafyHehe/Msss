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
        m0$c var2 = new m0$c("NOT_FOUND", 1);
        m0$c.X = var2;
        m0$c var3 = new m0$c("NOT_FILE", 2);
        m0$c.Y = var3;
        m0$c var4 = new m0$c("NOT_FOLDER", 3);
        m0$c.Z = var4;
        m0$c var5 = new m0$c("RESTRICTED_CONTENT", 4);
        m0$c.n0 = var5;
        m0$c var6 = new m0$c("UNSUPPORTED_CONTENT_TYPE", 5);
        m0$c.o0 = var6;
        m0$c var7 = new m0$c("LOCKED", 6);
        m0$c.p0 = var7;
        m0$c var8 = new m0$c("OTHER", 7);
        m0$c.q0 = var8;
        new m0$c[8][0] = var1;
        new m0$c[8][1] = var2;
        new m0$c[8][2] = var3;
        new m0$c[8][3] = var4;
        new m0$c[8][4] = var5;
        new m0$c[8][5] = var6;
        new m0$c[8][6] = var7;
        new m0$c[8][7] = var8;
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
