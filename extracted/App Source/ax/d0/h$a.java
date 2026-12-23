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
        new Enum("UNRESTRICTED", 0);
        h$a.q = new Enum("UNRESTRICTED", 0);
        new Enum("CONSTANT", 1);
        new Enum("SLACK", 2);
        h$a.X = new Enum("SLACK", 2);
        new Enum("ERROR", 3);
        h$a.Y = new Enum("ERROR", 3);
        new Enum("UNKNOWN", 4);
        h$a.Z = new Enum("UNKNOWN", 4);
        array[idx] = new Enum("UNRESTRICTED", 0);
        array[idx] = new Enum("CONSTANT", 1);
        array[idx] = new Enum("SLACK", 2);
        array[idx] = new Enum("ERROR", 3);
        array[idx] = new Enum("UNKNOWN", 4);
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
