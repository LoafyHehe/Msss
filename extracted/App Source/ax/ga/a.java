// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ga.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ga;

public enum a {

    public static a X;
    public static a Y;
    public static a Z;
    private static final a[] n0;
    public static a q;

    static {
        new a("OFF", 0);
        a.q = new a("OFF", 0);
        new a("ALERT_ONLY", 1);
        a.X = new a("ALERT_ONLY", 1);
        new a("STOP_SYNC", 2);
        a.Y = new a("STOP_SYNC", 2);
        new a("OTHER", 3);
        a.Z = new a("OTHER", 3);
        array[idx] = new a("OFF", 0);
        array[idx] = new a("ALERT_ONLY", 1);
        array[idx] = new a("STOP_SYNC", 2);
        array[idx] = new a("OTHER", 3);
        a.n0 = new a[4];
        return;
    }

    private a(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static a valueOf(String p0) {
        Enum var1 = Enum.valueOf(a.class, p0);
        return var1;
    }

    public static a[] values() {
        Object var1 = a.n0.clone();
        return var1;
    }
}
