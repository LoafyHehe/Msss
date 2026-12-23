// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.p1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public enum p1 {

    public static p1 X;
    private static final p1[] Y;
    public static p1 q;

    static {
        new p1("JPEG", 0);
        p1.q = new p1("JPEG", 0);
        new p1("PNG", 1);
        p1.X = new p1("PNG", 1);
        array[idx] = new p1("JPEG", 0);
        array[idx] = new p1("PNG", 1);
        p1.Y = new p1[2];
        return;
    }

    private p1(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static p1 valueOf(String p0) {
        Enum var1 = Enum.valueOf(p1.class, p0);
        return var1;
    }

    public static p1[] values() {
        Object var1 = p1.Y.clone();
        return var1;
    }
}
