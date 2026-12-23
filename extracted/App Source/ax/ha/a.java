// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ha.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ha;

public enum a {

    public static a X;
    private static final a[] Y;
    public static a q;

    static {
        new a("ADMINS_AND_MEMBERS", 0);
        a.q = new a("ADMINS_AND_MEMBERS", 0);
        new a("ADMINS_ONLY", 1);
        a.X = new a("ADMINS_ONLY", 1);
        array[idx] = new a("ADMINS_AND_MEMBERS", 0);
        array[idx] = new a("ADMINS_ONLY", 1);
        a.Y = new a[2];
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
        Object var1 = a.Y.clone();
        return var1;
    }
}
