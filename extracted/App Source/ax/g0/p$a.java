// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g0.p$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g0;

public enum p$a {

    public static p$a X;
    public static final p$a[] Y;
    public static p$a q;

    static {
        new Enum("NONE", 0);
        p$a.q = new Enum("NONE", 0);
        new Enum("START", 1);
        new Enum("END", 2);
        new Enum("CENTER", 3);
        p$a.X = new Enum("CENTER", 3);
        array[idx] = new Enum("NONE", 0);
        array[idx] = new Enum("START", 1);
        array[idx] = new Enum("END", 2);
        array[idx] = new Enum("CENTER", 3);
        p$a.Y = new p$a[4];
        return;
    }

    public p$a() {
        throw 0;
    }

    public static p$a valueOf(String p0) {
        Enum var1 = Enum.valueOf(p$a.class, p0);
        return var1;
    }

    public static p$a[] values() {
        Object var1 = p$a.Y.clone();
        return var1;
    }
}
