// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.i2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public enum i2 {

    public static i2 X;
    public static i2 Y;
    public static i2 Z;
    public static i2 n0;
    private static final i2[] o0;
    public static i2 q;

    static {
        i2 var1 = new i2("CONCURRENT_SESSION_DATA_NOT_ALLOWED", 0);
        i2.q = var1;
        i2 var2 = new i2("CONCURRENT_SESSION_CLOSE_NOT_ALLOWED", 1);
        i2.X = var2;
        i2 var3 = new i2("PAYLOAD_TOO_LARGE", 2);
        i2.Y = var3;
        i2 var4 = new i2("CONTENT_HASH_MISMATCH", 3);
        i2.Z = var4;
        i2 var5 = new i2("OTHER", 4);
        i2.n0 = var5;
        new i2[5][0] = var1;
        new i2[5][1] = var2;
        new i2[5][2] = var3;
        new i2[5][3] = var4;
        new i2[5][4] = var5;
        i2.o0 = new i2[5];
        return;
    }

    private i2(String p0, int p1) {
        super(p0, p1);
        return;
    }

    public static i2 valueOf(String p0) {
        Enum var1 = Enum.valueOf(i2.class, p0);
        return var1;
    }

    public static i2[] values() {
        Object var1 = i2.o0.clone();
        return var1;
    }
}
