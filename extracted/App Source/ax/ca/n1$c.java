// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.n1$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public enum n1$c {

    public static n1$c X;
    public static n1$c Y;
    public static n1$c Z;
    private static final n1$c[] n0;
    public static n1$c q;

    static {
        new n1$c("PATH", 0);
        n1$c.q = new n1$c("PATH", 0);
        new n1$c("UNSUPPORTED_EXTENSION", 1);
        n1$c.X = new n1$c("UNSUPPORTED_EXTENSION", 1);
        new n1$c("UNSUPPORTED_IMAGE", 2);
        n1$c.Y = new n1$c("UNSUPPORTED_IMAGE", 2);
        new n1$c("CONVERSION_ERROR", 3);
        n1$c.Z = new n1$c("CONVERSION_ERROR", 3);
        array[idx] = new n1$c("PATH", 0);
        array[idx] = new n1$c("UNSUPPORTED_EXTENSION", 1);
        array[idx] = new n1$c("UNSUPPORTED_IMAGE", 2);
        array[idx] = new n1$c("CONVERSION_ERROR", 3);
        n1$c.n0 = new n1$c[4];
        return;
    }

    private n1$c(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static n1$c valueOf(String p0) {
        Enum var1 = Enum.valueOf(n1$c.class, p0);
        return var1;
    }

    public static n1$c[] values() {
        Object var1 = n1$c.n0.clone();
        return var1;
    }
}
