// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i8.f$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i8;

public enum f$a {

    public static f$a X;
    public static f$a Y;
    public static f$a Z;
    public static f$a n0;
    public static f$a o0;
    public static f$a p0;
    public static f$a q0;
    public static f$a r0;
    private static final f$a[] s0;
    private final boolean q;

    static {
        new f$a("GIF", 0, 1);
        f$a.X = new f$a("GIF", 0, 1);
        new f$a("JPEG", 1, 0);
        f$a.Y = new f$a("JPEG", 1, 0);
        new f$a("RAW", 2, 0);
        f$a.Z = new f$a("RAW", 2, 0);
        new f$a("PNG_A", 3, 1);
        f$a.n0 = new f$a("PNG_A", 3, 1);
        new f$a("PNG", 4, 0);
        f$a.o0 = new f$a("PNG", 4, 0);
        new f$a("WEBP_A", 5, 1);
        f$a.p0 = new f$a("WEBP_A", 5, 1);
        new f$a("WEBP", 6, 0);
        f$a.q0 = new f$a("WEBP", 6, 0);
        new f$a("UNKNOWN", 7, 0);
        f$a.r0 = new f$a("UNKNOWN", 7, 0);
        array[idx] = new f$a("GIF", 0, 1);
        array[idx] = new f$a("JPEG", 1, 0);
        array[idx] = new f$a("RAW", 2, 0);
        array[idx] = new f$a("PNG_A", 3, 1);
        array[idx] = new f$a("PNG", 4, 0);
        array[idx] = new f$a("WEBP_A", 5, 1);
        array[idx] = new f$a("WEBP", 6, 0);
        array[idx] = new f$a("UNKNOWN", 7, 0);
        f$a.s0 = new f$a[8];
        return;
    }

    private f$a(String p0, int p1, boolean p2) {
        new Enum(p0, p1);
        new Enum(p0, p1).q = p2;
        return;
    }

    public static f$a valueOf(String p0) {
        Enum var1 = Enum.valueOf(f$a.class, p0);
        return var1;
    }

    public static f$a[] values() {
        Object var1 = f$a.s0.clone();
        return var1;
    }

    public boolean c() {
        return this.q;
    }
}
