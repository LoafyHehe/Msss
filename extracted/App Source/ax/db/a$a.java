// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.db.a$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.db;

public enum a$a {

    public static a$a X;
    public static a$a Y;
    private static final a$a[] Z;
    public static a$a q;

    static {
        new a$a("IN", 0);
        a$a.q = new a$a("IN", 0);
        new a$a("OUT", 1);
        a$a.X = new a$a("OUT", 1);
        new a$a("NONE", 2);
        a$a.Y = new a$a("NONE", 2);
        a$a[] var7 = a$a.c();
        a$a.Z = var7;
        return;
    }

    private a$a(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    private static a$a[] c() {
        array[idx] = a$a.q;
        array[idx] = a$a.X;
        array[idx] = a$a.Y;
        return new a$a[3];
    }

    public static a$a valueOf(String p0) {
        Enum var1 = Enum.valueOf(a$a.class, p0);
        return var1;
    }

    public static a$a[] values() {
        Object var1 = a$a.Z.clone();
        return var1;
    }
}
