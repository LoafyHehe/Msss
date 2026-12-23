// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fm.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fm;

public enum c {

    public static c X;
    public static c Y;
    private static final c[] Z;
    public final String q;

    static {
        new c("MANAGED", 0, "inapp");
        c.X = new c("MANAGED", 0, "inapp");
        new c("SUBSCRIPTION", 1, "subs");
        c.Y = new c("SUBSCRIPTION", 1, "subs");
        c[] var5 = c.c();
        c.Z = var5;
        return;
    }

    private c(String p0, int p1, String p2) {
        new Enum(p0, p1);
        new Enum(p0, p1).q = p2;
        return;
    }

    private static c[] c() {
        array[idx] = c.X;
        array[idx] = c.Y;
        return new c[2];
    }

    public static c valueOf(String p0) {
        Enum var1 = Enum.valueOf(c.class, p0);
        return var1;
    }

    public static c[] values() {
        Object var1 = c.Z.clone();
        return var1;
    }
}
