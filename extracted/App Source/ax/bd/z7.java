// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.z7 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public enum z7 {

    public static z7 X;
    public static final z7[] Y;
    public static z7 q;

    static {
        Enum var1 = new Enum("CONSENT", 0);
        z7.q = var1;
        Enum var3 = new Enum("LEGITIMATE_INTEREST", 1);
        Enum var4 = new Enum("FLEXIBLE_CONSENT", 2);
        Enum var5 = new Enum("FLEXIBLE_LEGITIMATE_INTEREST", 3);
        z7.X = var5;
        new z7[4][0] = var1;
        new z7[4][1] = var3;
        new z7[4][2] = var4;
        new z7[4][3] = var5;
        z7.Y = new z7[4];
        return;
    }

    public static z7[] values() {
        Object var1 = z7.Y.clone();
        return var1;
    }
}
