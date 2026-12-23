// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ha.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ha;

public enum b {

    public static b X;
    public static b Y;
    private static final b[] Z;
    public static b q;

    static {
        new b("DISABLED", 0);
        b.q = new b("DISABLED", 0);
        new b("ENABLED", 1);
        b.X = new b("ENABLED", 1);
        new b("OTHER", 2);
        b.Y = new b("OTHER", 2);
        array[idx] = new b("DISABLED", 0);
        array[idx] = new b("ENABLED", 1);
        array[idx] = new b("OTHER", 2);
        b.Z = new b[3];
        return;
    }

    private b(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static b valueOf(String p0) {
        Enum var1 = Enum.valueOf(b.class, p0);
        return var1;
    }

    public static b[] values() {
        Object var1 = b.Z.clone();
        return var1;
    }
}
