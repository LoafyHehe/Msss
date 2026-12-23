// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e5.i$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e5;

public enum i$c {

    public static i$c X;
    public static final i$c[] Y;
    public static i$c q;

    static {
        new Enum("AUTOMATIC", 0);
        new Enum("TRUNCATE", 1);
        i$c.q = new Enum("TRUNCATE", 1);
        new Enum("WRITE_AHEAD_LOGGING", 2);
        i$c.X = new Enum("WRITE_AHEAD_LOGGING", 2);
        array[idx] = new Enum("AUTOMATIC", 0);
        array[idx] = new Enum("TRUNCATE", 1);
        array[idx] = new Enum("WRITE_AHEAD_LOGGING", 2);
        i$c.Y = new i$c[3];
        return;
    }

    public i$c() {
        throw 0;
    }

    public static i$c valueOf(String p0) {
        Enum var1 = Enum.valueOf(i$c.class, p0);
        return var1;
    }

    public static i$c[] values() {
        Object var1 = i$c.Y.clone();
        return var1;
    }
}
