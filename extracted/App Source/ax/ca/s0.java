// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.s0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public enum s0 {

    public static s0 X;
    private static final s0[] Y;
    public static s0 q;

    static {
        s0 var1 = new s0("IS_SHARED_FOLDER", 0);
        s0.q = var1;
        s0 var3 = new s0("OTHER", 1);
        s0.X = var3;
        new s0[2][0] = var1;
        new s0[2][1] = var3;
        s0.Y = new s0[2];
        return;
    }

    private s0(String p0, int p1) {
        super(p0, p1);
        return;
    }

    public static s0 valueOf(String p0) {
        Enum var1 = Enum.valueOf(s0.class, p0);
        return var1;
    }

    public static s0[] values() {
        Object var1 = s0.Y.clone();
        return var1;
    }
}
