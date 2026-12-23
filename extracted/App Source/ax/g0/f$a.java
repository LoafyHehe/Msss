// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g0.f$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g0;

public enum f$a {

    public static f$a X;
    public static f$a Y;
    public static f$a Z;
    public static f$a n0;
    public static f$a o0;
    public static f$a p0;
    public static f$a q;
    public static f$a q0;
    public static final f$a[] r0;

    static {
        new Enum("UNKNOWN", 0);
        f$a.q = new Enum("UNKNOWN", 0);
        new Enum("HORIZONTAL_DIMENSION", 1);
        f$a.X = new Enum("HORIZONTAL_DIMENSION", 1);
        new Enum("VERTICAL_DIMENSION", 2);
        f$a.Y = new Enum("VERTICAL_DIMENSION", 2);
        new Enum("LEFT", 3);
        f$a.Z = new Enum("LEFT", 3);
        new Enum("RIGHT", 4);
        f$a.n0 = new Enum("RIGHT", 4);
        new Enum("TOP", 5);
        f$a.o0 = new Enum("TOP", 5);
        new Enum("BOTTOM", 6);
        f$a.p0 = new Enum("BOTTOM", 6);
        new Enum("BASELINE", 7);
        f$a.q0 = new Enum("BASELINE", 7);
        array[idx] = new Enum("UNKNOWN", 0);
        array[idx] = new Enum("HORIZONTAL_DIMENSION", 1);
        array[idx] = new Enum("VERTICAL_DIMENSION", 2);
        array[idx] = new Enum("LEFT", 3);
        array[idx] = new Enum("RIGHT", 4);
        array[idx] = new Enum("TOP", 5);
        array[idx] = new Enum("BOTTOM", 6);
        array[idx] = new Enum("BASELINE", 7);
        f$a.r0 = new f$a[8];
        return;
    }

    public f$a() {
        throw 0;
    }

    public static f$a valueOf(String p0) {
        Enum var1 = Enum.valueOf(f$a.class, p0);
        return var1;
    }

    public static f$a[] values() {
        Object var1 = f$a.r0.clone();
        return var1;
    }
}
