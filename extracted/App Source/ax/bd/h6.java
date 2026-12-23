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
        h6 var1 = new h6("UNKNOWN", 0, 0);
        h6.X = var1;
        h6 var3 = new h6("SUCCESS", 1, 1);
        h6.Y = var3;
        h6 var5 = new h6("FAILURE", 2, 2);
        h6.Z = var5;
        h6 var7 = new h6("BACKOFF", 3, 3);
        h6.n0 = var7;
        new h6[4][0] = var1;
        new h6[4][1] = var3;
        new h6[4][2] = var5;
        new h6[4][3] = var7;
        h6.o0 = new h6[4];
        return;
    }

    public h6(String p0, int p1, int p2) {
        super(p0, p1);
        this.q = p2;
        return;
    }

    public static h6[] values() {
        Object var1 = h6.o0.clone();
        return var1;
    }
}
