// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.i6 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public enum i6 {

    public static i6 X;
    public static i6 Y;
    public static i6 Z;
    public static i6 n0;
    public static i6 o0;
    public static i6 p0;
    public static final i6[] q0;
    public final byte q;

    static {
        i6 var1 = new i6("GOOGLE_ANALYTICS", 0, 0);
        i6.X = var1;
        i6 var3 = new i6("GOOGLE_SIGNAL", 1, 1);
        i6.Y = var3;
        i6 var5 = new i6("SGTM", 2, 2);
        i6.Z = var5;
        i6 var7 = new i6("SGTM_CLIENT", 3, 3);
        i6.n0 = var7;
        i6 var9 = new i6("GOOGLE_SIGNAL_PENDING", 4, 4);
        i6.o0 = var9;
        i6 var11 = new i6("UNKNOWN", 5, 99);
        i6.p0 = var11;
        new i6[6][0] = var1;
        new i6[6][1] = var3;
        new i6[6][2] = var5;
        new i6[6][3] = var7;
        new i6[6][4] = var9;
        new i6[6][5] = var11;
        i6.q0 = new i6[6];
        return;
    }

    public i6(String p0, int p1, int p2) {
        super(p0, p1);
        this.q = p2;
        return;
    }

    public static i6[] values() {
        Object var1 = i6.q0.clone();
        return var1;
    }
}
