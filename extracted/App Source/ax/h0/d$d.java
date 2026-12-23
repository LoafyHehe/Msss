// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.h0.d$d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.h0;

public enum d$d {

    public static d$d X;
    public static final d$d[] Y;
    public static d$d q;

    static {
        new Enum("UNDEFINED", 0);
        new Enum("SETUP", 1);
        new Enum("MOVING", 2);
        d$d.q = new Enum("MOVING", 2);
        new Enum("FINISHED", 3);
        d$d.X = new Enum("FINISHED", 3);
        array[idx] = new Enum("UNDEFINED", 0);
        array[idx] = new Enum("SETUP", 1);
        array[idx] = new Enum("MOVING", 2);
        array[idx] = new Enum("FINISHED", 3);
        d$d.Y = new d$d[4];
        return;
    }

    public d$d() {
        throw 0;
    }

    public static d$d valueOf(String p0) {
        Enum var1 = Enum.valueOf(d$d.class, p0);
        return var1;
    }

    public static d$d[] values() {
        Object var1 = d$d.Y.clone();
        return var1;
    }
}
