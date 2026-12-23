// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.q1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public enum q1 {

    public static q1 X;
    public static q1 Y;
    private static final q1[] Z;
    public static q1 q;

    static {
        new q1("STRICT", 0);
        q1.q = new q1("STRICT", 0);
        new q1("BESTFIT", 1);
        q1.X = new q1("BESTFIT", 1);
        new q1("FITONE_BESTFIT", 2);
        q1.Y = new q1("FITONE_BESTFIT", 2);
        array[idx] = new q1("STRICT", 0);
        array[idx] = new q1("BESTFIT", 1);
        array[idx] = new q1("FITONE_BESTFIT", 2);
        q1.Z = new q1[3];
        return;
    }

    private q1(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static q1 valueOf(String p0) {
        Enum var1 = Enum.valueOf(q1.class, p0);
        return var1;
    }

    public static q1[] values() {
        Object var1 = q1.Z.clone();
        return var1;
    }
}
