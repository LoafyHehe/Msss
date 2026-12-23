// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.m2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public enum m2 {

    public static m2 X;
    public static m2 Y;
    private static final m2[] Z;
    public static m2 q;

    static {
        new m2("SEQUENTIAL", 0);
        m2.q = new m2("SEQUENTIAL", 0);
        new m2("CONCURRENT", 1);
        m2.X = new m2("CONCURRENT", 1);
        new m2("OTHER", 2);
        m2.Y = new m2("OTHER", 2);
        array[idx] = new m2("SEQUENTIAL", 0);
        array[idx] = new m2("CONCURRENT", 1);
        array[idx] = new m2("OTHER", 2);
        m2.Z = new m2[3];
        return;
    }

    private m2(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static m2 valueOf(String p0) {
        Enum var1 = Enum.valueOf(m2.class, p0);
        return var1;
    }

    public static m2[] values() {
        Object var1 = m2.Z.clone();
        return var1;
    }
}
