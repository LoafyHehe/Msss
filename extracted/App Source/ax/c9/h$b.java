// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c9.h$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c9;

enum h$b {

    public static h$b X;
    public static h$b Y;
    public static h$b Z;
    public static h$b n0;
    public static h$b o0;
    public static h$b p0;
    public static h$b q;
    public static h$b q0;
    private static final h$b[] r0;

    static {
        h$b var1 = new h$b("PENDING", 0);
        h$b.q = var1;
        h$b var3 = new h$b("RUNNING", 1);
        h$b.X = var3;
        h$b var5 = new h$b("WAITING_FOR_SIZE", 2);
        h$b.Y = var5;
        h$b var7 = new h$b("COMPLETE", 3);
        h$b.Z = var7;
        h$b var9 = new h$b("FAILED", 4);
        h$b.n0 = var9;
        h$b var11 = new h$b("CANCELLED", 5);
        h$b.o0 = var11;
        h$b var13 = new h$b("CLEARED", 6);
        h$b.p0 = var13;
        h$b var15 = new h$b("PAUSED", 7);
        h$b.q0 = var15;
        new h$b[8][0] = var1;
        new h$b[8][1] = var3;
        new h$b[8][2] = var5;
        new h$b[8][3] = var7;
        new h$b[8][4] = var9;
        new h$b[8][5] = var11;
        new h$b[8][6] = var13;
        new h$b[8][7] = var15;
        h$b.r0 = new h$b[8];
        return;
    }

    private h$b(String p0, int p1) {
        super(p0, p1);
        return;
    }

    public static h$b valueOf(String p0) {
        Enum var1 = Enum.valueOf(h$b.class, p0);
        return var1;
    }

    public static h$b[] values() {
        Object var1 = h$b.r0.clone();
        return var1;
    }
}
