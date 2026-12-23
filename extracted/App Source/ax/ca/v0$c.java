// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.v0$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public enum v0$c {

    public static v0$c X;
    public static v0$c Y;
    public static v0$c Z;
    public static v0$c n0;
    public static v0$c o0;
    public static v0$c p0;
    public static v0$c q;
    public static v0$c q0;
    public static v0$c r0;
    public static v0$c s0;
    public static v0$c t0;
    public static v0$c u0;
    public static v0$c v0;
    public static v0$c w0;
    public static v0$c x0;
    private static final v0$c[] y0;

    static {
        v0$c var1 = new v0$c("FROM_LOOKUP", 0);
        v0$c.q = var1;
        v0$c var2 = new v0$c("FROM_WRITE", 1);
        v0$c.X = var2;
        v0$c var3 = new v0$c("TO", 2);
        v0$c.Y = var3;
        v0$c var4 = new v0$c("CANT_COPY_SHARED_FOLDER", 3);
        v0$c.Z = var4;
        v0$c var5 = new v0$c("CANT_NEST_SHARED_FOLDER", 4);
        v0$c.n0 = var5;
        v0$c var6 = new v0$c("CANT_MOVE_FOLDER_INTO_ITSELF", 5);
        v0$c.o0 = var6;
        v0$c var7 = new v0$c("TOO_MANY_FILES", 6);
        v0$c.p0 = var7;
        v0$c var8 = new v0$c("DUPLICATED_OR_NESTED_PATHS", 7);
        v0$c.q0 = var8;
        v0$c var9 = new v0$c("CANT_TRANSFER_OWNERSHIP", 8);
        v0$c.r0 = var9;
        v0$c var10 = new v0$c("INSUFFICIENT_QUOTA", 9);
        v0$c.s0 = var10;
        v0$c var11 = new v0$c("INTERNAL_ERROR", 10);
        v0$c.t0 = var11;
        v0$c var12 = new v0$c("CANT_MOVE_SHARED_FOLDER", 11);
        v0$c.u0 = var12;
        v0$c var13 = new v0$c("CANT_MOVE_INTO_VAULT", 12);
        v0$c.v0 = var13;
        v0$c var14 = new v0$c("CANT_MOVE_INTO_FAMILY", 13);
        v0$c.w0 = var14;
        v0$c var15 = new v0$c("OTHER", 14);
        v0$c.x0 = var15;
        new v0$c[15][0] = var1;
        new v0$c[15][1] = var2;
        new v0$c[15][2] = var3;
        new v0$c[15][3] = var4;
        new v0$c[15][4] = var5;
        new v0$c[15][5] = var6;
        new v0$c[15][6] = var7;
        new v0$c[15][7] = var8;
        new v0$c[15][8] = var9;
        new v0$c[15][9] = var10;
        new v0$c[15][10] = var11;
        new v0$c[15][11] = var12;
        new v0$c[15][12] = var13;
        new v0$c[15][13] = var14;
        new v0$c[15][14] = var15;
        v0$c.y0 = new v0$c[15];
        return;
    }

    private v0$c(String p0, int p1) {
        super(p0, p1);
        return;
    }

    public static v0$c valueOf(String p0) {
        Enum var1 = Enum.valueOf(v0$c.class, p0);
        return var1;
    }

    public static v0$c[] values() {
        Object var1 = v0$c.y0.clone();
        return var1;
    }
}
