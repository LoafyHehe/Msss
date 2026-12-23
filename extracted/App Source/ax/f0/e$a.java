// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f0.e$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f0;

public enum e$a {

    public static e$a X;
    public static e$a Y;
    public static e$a Z;
    public static final e$a[] n0;
    public static e$a q;

    static {
        new Enum("FIXED", 0);
        e$a.q = new Enum("FIXED", 0);
        new Enum("WRAP_CONTENT", 1);
        e$a.X = new Enum("WRAP_CONTENT", 1);
        new Enum("MATCH_CONSTRAINT", 2);
        e$a.Y = new Enum("MATCH_CONSTRAINT", 2);
        new Enum("MATCH_PARENT", 3);
        e$a.Z = new Enum("MATCH_PARENT", 3);
        array[idx] = new Enum("FIXED", 0);
        array[idx] = new Enum("WRAP_CONTENT", 1);
        array[idx] = new Enum("MATCH_CONSTRAINT", 2);
        array[idx] = new Enum("MATCH_PARENT", 3);
        e$a.n0 = new e$a[4];
        return;
    }

    public e$a() {
        throw 0;
    }

    public static e$a valueOf(String p0) {
        Enum var1 = Enum.valueOf(e$a.class, p0);
        return var1;
    }

    public static e$a[] values() {
        Object var1 = e$a.n0.clone();
        return var1;
    }
}
