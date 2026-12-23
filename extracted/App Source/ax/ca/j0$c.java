// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.j0$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public enum j0$c {

    public static j0$c X;
    public static j0$c Y;
    private static final j0$c[] Z;
    public static j0$c q;

    static {
        new j0$c("PATH", 0);
        j0$c.q = new j0$c("PATH", 0);
        new j0$c("TEMPLATE_ERROR", 1);
        j0$c.X = new j0$c("TEMPLATE_ERROR", 1);
        new j0$c("OTHER", 2);
        j0$c.Y = new j0$c("OTHER", 2);
        array[idx] = new j0$c("PATH", 0);
        array[idx] = new j0$c("TEMPLATE_ERROR", 1);
        array[idx] = new j0$c("OTHER", 2);
        j0$c.Z = new j0$c[3];
        return;
    }

    private j0$c(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static j0$c valueOf(String p0) {
        Enum var1 = Enum.valueOf(j0$c.class, p0);
        return var1;
    }

    public static j0$c[] values() {
        Object var1 = j0$c.Z.clone();
        return var1;
    }
}
