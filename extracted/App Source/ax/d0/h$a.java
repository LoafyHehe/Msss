// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d0.h$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d0;

public enum h$a {

    public static h$a X;
    public static h$a Y;
    public static h$a Z;
    public static final h$a[] n0;
    public static h$a q;

    static {
        Enum var1 = new Enum("UNRESTRICTED", 0);
        h$a.q = var1;
        Enum var2 = new Enum("CONSTANT", 1);
        Enum var3 = new Enum("SLACK", 2);
        h$a.X = var3;
        Enum var4 = new Enum("ERROR", 3);
        h$a.Y = var4;
        Enum var5 = new Enum("UNKNOWN", 4);
        h$a.Z = var5;
        new h$a[5][0] = var1;
        new h$a[5][1] = var2;
        new h$a[5][2] = var3;
        new h$a[5][3] = var4;
        new h$a[5][4] = var5;
        h$a.n0 = new h$a[5];
        return;
    }

    public h$a() {
        throw 0;
    }

    public static h$a valueOf(String p0) {
        Enum var1 = Enum.valueOf(h$a.class, p0);
        return var1;
    }

    public static h$a[] values() {
        Object var1 = h$a.n0.clone();
        return var1;
    }
}
