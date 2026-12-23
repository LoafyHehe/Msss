// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.w (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public enum w {

    public static w X;
    public static w Y;
    private static final w[] Z;
    public static w q;

    static {
        w var1 = new w("ACTIVE", 0);
        w.q = var1;
        w var3 = new w("DELETED", 1);
        w.X = var3;
        w var5 = new w("OTHER", 2);
        w.Y = var5;
        new w[3][0] = var1;
        new w[3][1] = var3;
        new w[3][2] = var5;
        w.Z = new w[3];
        return;
    }

    private w(String p0, int p1) {
        super(p0, p1);
        return;
    }

    public static w valueOf(String p0) {
        Enum var1 = Enum.valueOf(w.class, p0);
        return var1;
    }

    public static w[] values() {
        Object var1 = w.Z.clone();
        return var1;
    }
}
