// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.s2$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public enum s2$c {

    public static s2$c X;
    public static s2$c Y;
    private static final s2$c[] Z;
    public static s2$c q;

    static {
        new s2$c("ADD", 0);
        s2$c.q = new s2$c("ADD", 0);
        new s2$c("OVERWRITE", 1);
        s2$c.X = new s2$c("OVERWRITE", 1);
        new s2$c("UPDATE", 2);
        s2$c.Y = new s2$c("UPDATE", 2);
        array[idx] = new s2$c("ADD", 0);
        array[idx] = new s2$c("OVERWRITE", 1);
        array[idx] = new s2$c("UPDATE", 2);
        s2$c.Z = new s2$c[3];
        return;
    }

    private s2$c(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static s2$c valueOf(String p0) {
        Enum var1 = Enum.valueOf(s2$c.class, p0);
        return var1;
    }

    public static s2$c[] values() {
        Object var1 = s2$c.Z.clone();
        return var1;
    }
}
