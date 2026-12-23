// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.i4 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public enum i4 {

    public static i4 X;
    public static i4 Y;
    public static i4 Z;
    public static i4 n0;
    public static final i4[] o0;
    public final String q;

    static {
        new i4("UNINITIALIZED", 0, "uninitialized");
        i4.X = new i4("UNINITIALIZED", 0, "uninitialized");
        new i4("POLICY", 1, "eu_consent_policy");
        i4.Y = new i4("POLICY", 1, "eu_consent_policy");
        new i4("DENIED", 2, "denied");
        i4.Z = new i4("DENIED", 2, "denied");
        new i4("GRANTED", 3, "granted");
        i4.n0 = new i4("GRANTED", 3, "granted");
        array[idx] = new i4("UNINITIALIZED", 0, "uninitialized");
        array[idx] = new i4("POLICY", 1, "eu_consent_policy");
        array[idx] = new i4("DENIED", 2, "denied");
        array[idx] = new i4("GRANTED", 3, "granted");
        i4.o0 = new i4[4];
        return;
    }

    public i4(String p0, int p1, String p2) {
        new Enum(p0, p1);
        new Enum(p0, p1).q = p2;
        return;
    }

    public static i4[] values() {
        Object var1 = i4.o0.clone();
        return var1;
    }

    public final String toString() {
        return this.q;
    }
}
