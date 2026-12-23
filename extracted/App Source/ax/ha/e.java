// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ha.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ha;

public enum e {

    public static e X;
    public static e Y;
    private static final e[] Z;
    public static e q;

    static {
        new e("TEAM", 0);
        e.q = new e("TEAM", 0);
        new e("ANYONE", 1);
        e.X = new e("ANYONE", 1);
        new e("OTHER", 2);
        e.Y = new e("OTHER", 2);
        array[idx] = new e("TEAM", 0);
        array[idx] = new e("ANYONE", 1);
        array[idx] = new e("OTHER", 2);
        e.Z = new e[3];
        return;
    }

    private e(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static e valueOf(String p0) {
        Enum var1 = Enum.valueOf(e.class, p0);
        return var1;
    }

    public static e[] values() {
        Object var1 = e.Z.clone();
        return var1;
    }
}
