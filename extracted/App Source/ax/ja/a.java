// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ja.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ja;

public enum a {

    public static a X;
    public static a Y;
    private static final a[] Z;
    public static a q;

    static {
        new a("BASIC", 0);
        a.q = new a("BASIC", 0);
        new a("PRO", 1);
        a.X = new a("PRO", 1);
        new a("BUSINESS", 2);
        a.Y = new a("BUSINESS", 2);
        array[idx] = new a("BASIC", 0);
        array[idx] = new a("PRO", 1);
        array[idx] = new a("BUSINESS", 2);
        a.Z = new a[3];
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
        Object var1 = a.Z.clone();
        return var1;
    }
}
