// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.o$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public enum o$c {

    public static o$c X;
    public static o$c Y;
    private static final o$c[] Z;
    public static o$c q;

    static {
        new o$c("PATH", 0);
        o$c.q = new o$c("PATH", 0);
        new o$c("UNSUPPORTED_FILE", 1);
        o$c.X = new o$c("UNSUPPORTED_FILE", 1);
        new o$c("OTHER", 2);
        o$c.Y = new o$c("OTHER", 2);
        array[idx] = new o$c("PATH", 0);
        array[idx] = new o$c("UNSUPPORTED_FILE", 1);
        array[idx] = new o$c("OTHER", 2);
        o$c.Z = new o$c[3];
        return;
    }

    private o$c(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static o$c valueOf(String p0) {
        Enum var1 = Enum.valueOf(o$c.class, p0);
        return var1;
    }

    public static o$c[] values() {
        Object var1 = o$c.Z.clone();
        return var1;
    }
}
