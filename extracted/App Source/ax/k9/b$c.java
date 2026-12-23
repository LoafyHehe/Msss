// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k9.b$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k9;

enum b$c {

    public static b$c X;
    public static b$c Y;
    public static b$c Z;
    private static final b$c[] n0;
    public static b$c q;

    static {
        new b$c("EXISTS", 0);
        b$c.q = new b$c("EXISTS", 0);
        new b$c("EQUALS", 1);
        b$c.X = new b$c("EQUALS", 1);
        new b$c("INCLUDES", 2);
        b$c.Y = new b$c("INCLUDES", 2);
        new b$c("DASHMATCH", 3);
        b$c.Z = new b$c("DASHMATCH", 3);
        array[idx] = new b$c("EXISTS", 0);
        array[idx] = new b$c("EQUALS", 1);
        array[idx] = new b$c("INCLUDES", 2);
        array[idx] = new b$c("DASHMATCH", 3);
        b$c.n0 = new b$c[4];
        return;
    }

    private b$c(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static b$c valueOf(String p0) {
        Enum var1 = Enum.valueOf(b$c.class, p0);
        return var1;
    }

    public static b$c[] values() {
        Object var1 = b$c.n0.clone();
        return var1;
    }
}
