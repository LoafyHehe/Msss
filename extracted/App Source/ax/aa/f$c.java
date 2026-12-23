// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.aa.f$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.aa;

public enum f$c {

    public static f$c X;
    public static f$c Y;
    private static final f$c[] Z;
    public static f$c q;

    static {
        new f$c("TEMPLATE_NOT_FOUND", 0);
        f$c.q = new f$c("TEMPLATE_NOT_FOUND", 0);
        new f$c("RESTRICTED_CONTENT", 1);
        f$c.X = new f$c("RESTRICTED_CONTENT", 1);
        new f$c("OTHER", 2);
        f$c.Y = new f$c("OTHER", 2);
        array[idx] = new f$c("TEMPLATE_NOT_FOUND", 0);
        array[idx] = new f$c("RESTRICTED_CONTENT", 1);
        array[idx] = new f$c("OTHER", 2);
        f$c.Z = new f$c[3];
        return;
    }

    private f$c(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static f$c valueOf(String p0) {
        Enum var1 = Enum.valueOf(f$c.class, p0);
        return var1;
    }

    public static f$c[] values() {
        Object var1 = f$c.Z.clone();
        return var1;
    }
}
