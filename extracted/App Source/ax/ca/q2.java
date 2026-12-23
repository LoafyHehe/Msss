// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.q2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public enum q2 {

    public static q2 X;
    public static q2 Y;
    public static q2 Z;
    private static final q2[] n0;
    public static q2 q;

    static {
        new q2("FILE", 0);
        q2.q = new q2("FILE", 0);
        new q2("FOLDER", 1);
        q2.X = new q2("FOLDER", 1);
        new q2("FILE_ANCESTOR", 2);
        q2.Y = new q2("FILE_ANCESTOR", 2);
        new q2("OTHER", 3);
        q2.Z = new q2("OTHER", 3);
        array[idx] = new q2("FILE", 0);
        array[idx] = new q2("FOLDER", 1);
        array[idx] = new q2("FILE_ANCESTOR", 2);
        array[idx] = new q2("OTHER", 3);
        q2.n0 = new q2[4];
        return;
    }

    private q2(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static q2 valueOf(String p0) {
        Enum var1 = Enum.valueOf(q2.class, p0);
        return var1;
    }

    public static q2[] values() {
        Object var1 = q2.n0.clone();
        return var1;
    }
}
