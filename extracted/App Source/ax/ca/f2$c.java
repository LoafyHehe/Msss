// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.f2$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public enum f2$c {

    public static f2$c X;
    public static f2$c Y;
    public static f2$c Z;
    public static f2$c n0;
    public static f2$c o0;
    public static f2$c p0;
    public static f2$c q;
    public static f2$c q0;
    public static f2$c r0;
    private static final f2$c[] s0;

    static {
        f2$c var1 = new f2$c("NOT_FOUND", 0);
        f2$c.q = var1;
        f2$c var3 = new f2$c("INCORRECT_OFFSET", 1);
        f2$c.X = var3;
        f2$c var5 = new f2$c("CLOSED", 2);
        f2$c.Y = var5;
        f2$c var7 = new f2$c("NOT_CLOSED", 3);
        f2$c.Z = var7;
        f2$c var9 = new f2$c("TOO_LARGE", 4);
        f2$c.n0 = var9;
        f2$c var11 = new f2$c("CONCURRENT_SESSION_INVALID_OFFSET", 5);
        f2$c.o0 = var11;
        f2$c var13 = new f2$c("CONCURRENT_SESSION_INVALID_DATA_SIZE", 6);
        f2$c.p0 = var13;
        f2$c var15 = new f2$c("PAYLOAD_TOO_LARGE", 7);
        f2$c.q0 = var15;
        f2$c var17 = new f2$c("OTHER", 8);
        f2$c.r0 = var17;
        new f2$c[9][0] = var1;
        new f2$c[9][1] = var3;
        new f2$c[9][2] = var5;
        new f2$c[9][3] = var7;
        new f2$c[9][4] = var9;
        new f2$c[9][5] = var11;
        new f2$c[9][6] = var13;
        new f2$c[9][7] = var15;
        new f2$c[9][8] = var17;
        f2$c.s0 = new f2$c[9];
        return;
    }

    private f2$c(String p0, int p1) {
        super(p0, p1);
        return;
    }

    public static f2$c valueOf(String p0) {
        Enum var1 = Enum.valueOf(f2$c.class, p0);
        return var1;
    }

    public static f2$c[] values() {
        Object var1 = f2$c.s0.clone();
        return var1;
    }
}
