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
        new i6("GOOGLE_ANALYTICS", 0, 0);
        i6.X = new i6("GOOGLE_ANALYTICS", 0, 0);
        new i6("GOOGLE_SIGNAL", 1, 1);
        i6.Y = new i6("GOOGLE_SIGNAL", 1, 1);
        new i6("SGTM", 2, 2);
        i6.Z = new i6("SGTM", 2, 2);
        new i6("SGTM_CLIENT", 3, 3);
        i6.n0 = new i6("SGTM_CLIENT", 3, 3);
        new i6("GOOGLE_SIGNAL_PENDING", 4, 4);
        i6.o0 = new i6("GOOGLE_SIGNAL_PENDING", 4, 4);
        new i6("UNKNOWN", 5, 99);
        i6.p0 = new i6("UNKNOWN", 5, 99);
        array[idx] = new i6("GOOGLE_ANALYTICS", 0, 0);
        array[idx] = new i6("GOOGLE_SIGNAL", 1, 1);
        array[idx] = new i6("SGTM", 2, 2);
        array[idx] = new i6("SGTM_CLIENT", 3, 3);
        array[idx] = new i6("GOOGLE_SIGNAL_PENDING", 4, 4);
        array[idx] = new i6("UNKNOWN", 5, 99);
        i6.q0 = new i6[6];
        return;
    }

    public i6(String p0, int p1, int p2) {
        new Enum(p0, p1);
        new Enum(p0, p1).q = p2;
        return;
    }

    public static i6[] values() {
        Object var1 = i6.q0.clone();
        return var1;
    }
}
