// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f0.d$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f0;

public enum d$a {

    public static d$a X;
    public static d$a Y;
    public static d$a Z;
    public static d$a n0;
    public static d$a o0;
    public static d$a p0;
    public static d$a q;
    public static d$a q0;
    public static final d$a[] r0;

    static {
        new Enum("NONE", 0);
        new Enum("LEFT", 1);
        d$a.q = new Enum("LEFT", 1);
        new Enum("TOP", 2);
        d$a.X = new Enum("TOP", 2);
        new Enum("RIGHT", 3);
        d$a.Y = new Enum("RIGHT", 3);
        new Enum("BOTTOM", 4);
        d$a.Z = new Enum("BOTTOM", 4);
        new Enum("BASELINE", 5);
        d$a.n0 = new Enum("BASELINE", 5);
        new Enum("CENTER", 6);
        d$a.o0 = new Enum("CENTER", 6);
        new Enum("CENTER_X", 7);
        d$a.p0 = new Enum("CENTER_X", 7);
        new Enum("CENTER_Y", 8);
        d$a.q0 = new Enum("CENTER_Y", 8);
        array[idx] = new Enum("NONE", 0);
        array[idx] = new Enum("LEFT", 1);
        array[idx] = new Enum("TOP", 2);
        array[idx] = new Enum("RIGHT", 3);
        array[idx] = new Enum("BOTTOM", 4);
        array[idx] = new Enum("BASELINE", 5);
        array[idx] = new Enum("CENTER", 6);
        array[idx] = new Enum("CENTER_X", 7);
        array[idx] = new Enum("CENTER_Y", 8);
        d$a.r0 = new d$a[9];
        return;
    }

    public d$a() {
        throw 0;
    }

    public static d$a valueOf(String p0) {
        Enum var1 = Enum.valueOf(d$a.class, p0);
        return var1;
    }

    public static d$a[] values() {
        Object var1 = d$a.r0.clone();
        return var1;
    }
}
