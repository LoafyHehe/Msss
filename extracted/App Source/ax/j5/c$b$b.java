// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j5.c$b$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j5;

public enum c$b$b {

    public static c$b$b X;
    public static c$b$b Y;
    public static c$b$b Z;
    public static c$b$b n0;
    public static final c$b$b[] o0;
    public static c$b$b q;

    static {
        new Enum("ON_CONFIGURE", 0);
        c$b$b.q = new Enum("ON_CONFIGURE", 0);
        new Enum("ON_CREATE", 1);
        c$b$b.X = new Enum("ON_CREATE", 1);
        new Enum("ON_UPGRADE", 2);
        c$b$b.Y = new Enum("ON_UPGRADE", 2);
        new Enum("ON_DOWNGRADE", 3);
        c$b$b.Z = new Enum("ON_DOWNGRADE", 3);
        new Enum("ON_OPEN", 4);
        c$b$b.n0 = new Enum("ON_OPEN", 4);
        array[idx] = new Enum("ON_CONFIGURE", 0);
        array[idx] = new Enum("ON_CREATE", 1);
        array[idx] = new Enum("ON_UPGRADE", 2);
        array[idx] = new Enum("ON_DOWNGRADE", 3);
        array[idx] = new Enum("ON_OPEN", 4);
        c$b$b.o0 = new c$b$b[5];
        return;
    }

    public c$b$b() {
        throw 0;
    }

    public static c$b$b valueOf(String p0) {
        Enum var1 = Enum.valueOf(c$b$b.class, p0);
        return var1;
    }

    public static c$b$b[] values() {
        Object var1 = c$b$b.o0.clone();
        return var1;
    }
}
