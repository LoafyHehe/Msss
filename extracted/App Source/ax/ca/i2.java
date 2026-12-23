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
        new i2("CONCURRENT_SESSION_DATA_NOT_ALLOWED", 0);
        i2.q = new i2("CONCURRENT_SESSION_DATA_NOT_ALLOWED", 0);
        new i2("CONCURRENT_SESSION_CLOSE_NOT_ALLOWED", 1);
        i2.X = new i2("CONCURRENT_SESSION_CLOSE_NOT_ALLOWED", 1);
        new i2("PAYLOAD_TOO_LARGE", 2);
        i2.Y = new i2("PAYLOAD_TOO_LARGE", 2);
        new i2("CONTENT_HASH_MISMATCH", 3);
        i2.Z = new i2("CONTENT_HASH_MISMATCH", 3);
        new i2("OTHER", 4);
        i2.n0 = new i2("OTHER", 4);
        array[idx] = new i2("CONCURRENT_SESSION_DATA_NOT_ALLOWED", 0);
        array[idx] = new i2("CONCURRENT_SESSION_CLOSE_NOT_ALLOWED", 1);
        array[idx] = new i2("PAYLOAD_TOO_LARGE", 2);
        array[idx] = new i2("CONTENT_HASH_MISMATCH", 3);
        array[idx] = new i2("OTHER", 4);
        i2.o0 = new i2[5];
        return;
    }

    private i2(String p0, int p1) {
        new Enum(p0, p1);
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
