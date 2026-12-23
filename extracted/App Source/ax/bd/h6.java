// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.h6 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public enum h6 {

    public static h6 X;
    public static h6 Y;
    public static h6 Z;
    public static h6 n0;
    public static final h6[] o0;
    public final byte q;

    static {
        new h6("UNKNOWN", 0, 0);
        h6.X = new h6("UNKNOWN", 0, 0);
        new h6("SUCCESS", 1, 1);
        h6.Y = new h6("SUCCESS", 1, 1);
        new h6("FAILURE", 2, 2);
        h6.Z = new h6("FAILURE", 2, 2);
        new h6("BACKOFF", 3, 3);
        h6.n0 = new h6("BACKOFF", 3, 3);
        array[idx] = new h6("UNKNOWN", 0, 0);
        array[idx] = new h6("SUCCESS", 1, 1);
        array[idx] = new h6("FAILURE", 2, 2);
        array[idx] = new h6("BACKOFF", 3, 3);
        h6.o0 = new h6[4];
        return;
    }

    public h6(String p0, int p1, int p2) {
        new Enum(p0, p1);
        new Enum(p0, p1).q = p2;
        return;
    }

    public static h6[] values() {
        Object var1 = h6.o0.clone();
        return var1;
    }
}
