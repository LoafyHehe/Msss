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
        new r("IMAGE", 0);
        r.q = new r("IMAGE", 0);
        new r("DOCUMENT", 1);
        r.X = new r("DOCUMENT", 1);
        new r("PDF", 2);
        r.Y = new r("PDF", 2);
        new r("SPREADSHEET", 3);
        r.Z = new r("SPREADSHEET", 3);
        new r("PRESENTATION", 4);
        r.n0 = new r("PRESENTATION", 4);
        new r("AUDIO", 5);
        r.o0 = new r("AUDIO", 5);
        new r("VIDEO", 6);
        r.p0 = new r("VIDEO", 6);
        new r("FOLDER", 7);
        r.q0 = new r("FOLDER", 7);
        new r("PAPER", 8);
        r.r0 = new r("PAPER", 8);
        new r("OTHERS", 9);
        r.s0 = new r("OTHERS", 9);
        new r("OTHER", 10);
        r.t0 = new r("OTHER", 10);
        array[idx] = new r("IMAGE", 0);
        array[idx] = new r("DOCUMENT", 1);
        array[idx] = new r("PDF", 2);
        array[idx] = new r("SPREADSHEET", 3);
        array[idx] = new r("PRESENTATION", 4);
        array[idx] = new r("AUDIO", 5);
        array[idx] = new r("VIDEO", 6);
        array[idx] = new r("FOLDER", 7);
        array[idx] = new r("PAPER", 8);
        array[idx] = new r("OTHERS", 9);
        array[idx] = new r("OTHER", 10);
        r.u0 = new r[11];
        return;
    }

    private r(String p0, int p1) {
        new Enum(p0, p1);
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
