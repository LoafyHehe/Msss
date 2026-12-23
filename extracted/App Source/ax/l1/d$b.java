// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l1.d$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l1;

public enum d$b {

    public static d$b X;
    public static d$b Y;
    public static d$b Z;
    public static d$b n0;
    public static d$b o0;
    public static d$b p0;
    public static d$b q;
    public static d$b q0;
    public static d$b r0;
    public static final d$b[] s0;

    static {
        new Enum("BOOLEAN", 0);
        d$b.q = new Enum("BOOLEAN", 0);
        new Enum("FLOAT", 1);
        d$b.X = new Enum("FLOAT", 1);
        new Enum("INTEGER", 2);
        d$b.Y = new Enum("INTEGER", 2);
        new Enum("LONG", 3);
        d$b.Z = new Enum("LONG", 3);
        new Enum("STRING", 4);
        d$b.n0 = new Enum("STRING", 4);
        new Enum("STRING_SET", 5);
        d$b.o0 = new Enum("STRING_SET", 5);
        new Enum("DOUBLE", 6);
        d$b.p0 = new Enum("DOUBLE", 6);
        new Enum("BYTES", 7);
        d$b.q0 = new Enum("BYTES", 7);
        new Enum("VALUE_NOT_SET", 8);
        d$b.r0 = new Enum("VALUE_NOT_SET", 8);
        array[idx] = new Enum("BOOLEAN", 0);
        array[idx] = new Enum("FLOAT", 1);
        array[idx] = new Enum("INTEGER", 2);
        array[idx] = new Enum("LONG", 3);
        array[idx] = new Enum("STRING", 4);
        array[idx] = new Enum("STRING_SET", 5);
        array[idx] = new Enum("DOUBLE", 6);
        array[idx] = new Enum("BYTES", 7);
        array[idx] = new Enum("VALUE_NOT_SET", 8);
        d$b.s0 = new d$b[9];
        return;
    }

    public d$b() {
        throw 0;
    }

    public static d$b valueOf(String p0) {
        Enum var1 = Enum.valueOf(d$b.class, p0);
        return var1;
    }

    public static d$b[] values() {
        Object var1 = d$b.s0.clone();
        return var1;
    }
}
