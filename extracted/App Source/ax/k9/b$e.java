// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k9.b$e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k9;

enum b$e {

    public static b$e X;
    public static b$e Y;
    private static final b$e[] Z;
    public static b$e q;

    static {
        new b$e("DESCENDANT", 0);
        b$e.q = new b$e("DESCENDANT", 0);
        new b$e("CHILD", 1);
        b$e.X = new b$e("CHILD", 1);
        new b$e("FOLLOWS", 2);
        b$e.Y = new b$e("FOLLOWS", 2);
        array[idx] = new b$e("DESCENDANT", 0);
        array[idx] = new b$e("CHILD", 1);
        array[idx] = new b$e("FOLLOWS", 2);
        b$e.Z = new b$e[3];
        return;
    }

    private b$e(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static b$e valueOf(String p0) {
        Enum var1 = Enum.valueOf(b$e.class, p0);
        return var1;
    }

    public static b$e[] values() {
        Object var1 = b$e.Z.clone();
        return var1;
    }
}
