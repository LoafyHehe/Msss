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
        new w("ACTIVE", 0);
        w.q = new w("ACTIVE", 0);
        new w("DELETED", 1);
        w.X = new w("DELETED", 1);
        new w("OTHER", 2);
        w.Y = new w("OTHER", 2);
        array[idx] = new w("ACTIVE", 0);
        array[idx] = new w("DELETED", 1);
        array[idx] = new w("OTHER", 2);
        w.Z = new w[3];
        return;
    }

    private w(String p0, int p1) {
        new Enum(p0, p1);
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
