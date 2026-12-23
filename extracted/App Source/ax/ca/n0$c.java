// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.n0$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public enum n0$c {

    public static n0$c X;
    private static final n0$c[] Y;
    public static n0$c q;

    static {
        new n0$c("PENDING", 0);
        n0$c.q = new n0$c("PENDING", 0);
        new n0$c("METADATA", 1);
        n0$c.X = new n0$c("METADATA", 1);
        array[idx] = new n0$c("PENDING", 0);
        array[idx] = new n0$c("METADATA", 1);
        n0$c.Y = new n0$c[2];
        return;
    }

    private n0$c(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static n0$c valueOf(String p0) {
        Enum var1 = Enum.valueOf(n0$c.class, p0);
        return var1;
    }

    public static n0$c[] values() {
        Object var1 = n0$c.Y.clone();
        return var1;
    }
}
