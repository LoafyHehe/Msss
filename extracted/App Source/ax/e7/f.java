// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e7.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e7;

public enum f {

    public static f X;
    public static f Y;
    public static f Z;
    public static f n0;
    private static final f[] o0;
    public static f q;

    static {
        new f("WIFI_AP_STATE_DISABLING", 0);
        f.q = new f("WIFI_AP_STATE_DISABLING", 0);
        new f("WIFI_AP_STATE_DISABLED", 1);
        f.X = new f("WIFI_AP_STATE_DISABLED", 1);
        new f("WIFI_AP_STATE_ENABLING", 2);
        f.Y = new f("WIFI_AP_STATE_ENABLING", 2);
        new f("WIFI_AP_STATE_ENABLED", 3);
        f.Z = new f("WIFI_AP_STATE_ENABLED", 3);
        new f("WIFI_AP_STATE_FAILED", 4);
        f.n0 = new f("WIFI_AP_STATE_FAILED", 4);
        f[] var11 = f.c();
        f.o0 = var11;
        return;
    }

    private f(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    private static f[] c() {
        array[idx] = f.q;
        array[idx] = f.X;
        array[idx] = f.Y;
        array[idx] = f.Z;
        array[idx] = f.n0;
        return new f[5];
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
