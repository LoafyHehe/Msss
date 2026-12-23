// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.r (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public enum r {

    public static r X;
    public static r Y;
    public static r Z;
    public static r n0;
    public static r o0;
    public static r p0;
    public static r q;
    public static r q0;
    public static r r0;
    public static r s0;
    public static r t0;
    private static final r[] u0;

    static {
        r var1 = new r("IMAGE", 0);
        r.q = var1;
        r var3 = new r("DOCUMENT", 1);
        r.X = var3;
        r var5 = new r("PDF", 2);
        r.Y = var5;
        r var7 = new r("SPREADSHEET", 3);
        r.Z = var7;
        r var9 = new r("PRESENTATION", 4);
        r.n0 = var9;
        r var11 = new r("AUDIO", 5);
        r.o0 = var11;
        r var13 = new r("VIDEO", 6);
        r.p0 = var13;
        r var15 = new r("FOLDER", 7);
        r.q0 = var15;
        r var17 = new r("PAPER", 8);
        r.r0 = var17;
        r var19 = new r("OTHERS", 9);
        r.s0 = var19;
        r var21 = new r("OTHER", 10);
        r.t0 = var21;
        new r[11][0] = var1;
        new r[11][1] = var3;
        new r[11][2] = var5;
        new r[11][3] = var7;
        new r[11][4] = var9;
        new r[11][5] = var11;
        new r[11][6] = var13;
        new r[11][7] = var15;
        new r[11][8] = var17;
        new r[11][9] = var19;
        new r[11][10] = var21;
        r.u0 = new r[11];
        return;
    }

    private r(String p0, int p1) {
        super(p0, p1);
        return;
    }

    public static r valueOf(String p0) {
        Enum var1 = Enum.valueOf(r.class, p0);
        return var1;
    }

    public static r[] values() {
        Object var1 = r.u0.clone();
        return var1;
    }
}
