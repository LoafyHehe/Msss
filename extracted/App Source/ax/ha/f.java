// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ha.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ha;

public enum f {

    public static f X;
    public static f Y;
    public static f Z;
    public static f n0;
    private static final f[] o0;
    public static f q;

    static {
        new f("DEFAULT_PUBLIC", 0);
        f.q = new f("DEFAULT_PUBLIC", 0);
        new f("DEFAULT_TEAM_ONLY", 1);
        f.X = new f("DEFAULT_TEAM_ONLY", 1);
        new f("TEAM_ONLY", 2);
        f.Y = new f("TEAM_ONLY", 2);
        new f("DEFAULT_NO_ONE", 3);
        f.Z = new f("DEFAULT_NO_ONE", 3);
        new f("OTHER", 4);
        f.n0 = new f("OTHER", 4);
        array[idx] = new f("DEFAULT_PUBLIC", 0);
        array[idx] = new f("DEFAULT_TEAM_ONLY", 1);
        array[idx] = new f("TEAM_ONLY", 2);
        array[idx] = new f("DEFAULT_NO_ONE", 3);
        array[idx] = new f("OTHER", 4);
        f.o0 = new f[5];
        return;
    }

    private f(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static f valueOf(String p0) {
        Enum var1 = Enum.valueOf(f.class, p0);
        return var1;
    }

    public static f[] values() {
        Object var1 = f.o0.clone();
        return var1;
    }
}
