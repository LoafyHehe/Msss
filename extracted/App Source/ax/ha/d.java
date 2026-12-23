// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ha.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ha;

public enum d {

    public static d X;
    public static d Y;
    private static final d[] Z;
    public static d q;

    static {
        new d("FROM_TEAM_ONLY", 0);
        d.q = new d("FROM_TEAM_ONLY", 0);
        new d("FROM_ANYONE", 1);
        d.X = new d("FROM_ANYONE", 1);
        new d("OTHER", 2);
        d.Y = new d("OTHER", 2);
        array[idx] = new d("FROM_TEAM_ONLY", 0);
        array[idx] = new d("FROM_ANYONE", 1);
        array[idx] = new d("OTHER", 2);
        d.Z = new d[3];
        return;
    }

    private d(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static d valueOf(String p0) {
        Enum var1 = Enum.valueOf(d.class, p0);
        return var1;
    }

    public static d[] values() {
        Object var1 = d.Z.clone();
        return var1;
    }
}
