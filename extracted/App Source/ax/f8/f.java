// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f8.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f8;

public enum f {

    public static f X;
    public static f Y;
    public static f Z;
    private static final f[] n0;
    private float q;

    static {
        new f("LOW", 0, 1056964608);
        f.X = new f("LOW", 0, 1056964608);
        new f("NORMAL", 1, 1065353216);
        f.Y = new f("NORMAL", 1, 1065353216);
        new f("HIGH", 2, 1069547520);
        f.Z = new f("HIGH", 2, 1069547520);
        array[idx] = new f("LOW", 0, 1056964608);
        array[idx] = new f("NORMAL", 1, 1065353216);
        array[idx] = new f("HIGH", 2, 1069547520);
        f.n0 = new f[3];
        return;
    }

    private f(String p0, int p1, float p2) {
        new Enum(p0, p1);
        new Enum(p0, p1).q = p2;
        return;
    }

    public static f valueOf(String p0) {
        Enum var1 = Enum.valueOf(f.class, p0);
        return var1;
    }

    public static f[] values() {
        Object var1 = f.n0.clone();
        return var1;
    }
}
