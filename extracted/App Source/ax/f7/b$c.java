// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f7.b$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f7;

public enum b$c {

    public static b$c X;
    private static final b$c[] Y;
    public static b$c q;

    static {
        new b$c("OAUTH", 0);
        b$c.q = new b$c("OAUTH", 0);
        new b$c("NEXT_CLOUD", 1);
        b$c.X = new b$c("NEXT_CLOUD", 1);
        b$c[] var5 = b$c.c();
        b$c.Y = var5;
        return;
    }

    private b$c(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    private static b$c[] c() {
        array[idx] = b$c.q;
        array[idx] = b$c.X;
        return new b$c[2];
    }

    public static b$c valueOf(String p0) {
        Enum var1 = Enum.valueOf(b$c.class, p0);
        return var1;
    }

    public static b$c[] values() {
        Object var1 = b$c.Y.clone();
        return var1;
    }
}
