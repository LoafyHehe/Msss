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
        q2 var1 = new q2("FILE", 0);
        q2.q = var1;
        q2 var3 = new q2("FOLDER", 1);
        q2.X = var3;
        q2 var5 = new q2("FILE_ANCESTOR", 2);
        q2.Y = var5;
        q2 var7 = new q2("OTHER", 3);
        q2.Z = var7;
        new q2[4][0] = var1;
        new q2[4][1] = var3;
        new q2[4][2] = var5;
        new q2[4][3] = var7;
        q2.n0 = new q2[4];
        return;
    }

    private q2(String p0, int p1) {
        super(p0, p1);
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
