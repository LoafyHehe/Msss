// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i8.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i8;

public enum b {

    @Deprecated
    public static b X;
    public static b Y;
    public static final b Z;
    private static final b[] n0;
    public static b q;

    static {
        new b("PREFER_ARGB_8888", 0);
        b.q = new b("PREFER_ARGB_8888", 0);
        new b("PREFER_ARGB_8888_DISALLOW_HARDWARE", 1);
        b.X = new b("PREFER_ARGB_8888_DISALLOW_HARDWARE", 1);
        new b("PREFER_RGB_565", 2);
        b.Y = new b("PREFER_RGB_565", 2);
        array[idx] = new b("PREFER_ARGB_8888", 0);
        array[idx] = new b("PREFER_ARGB_8888_DISALLOW_HARDWARE", 1);
        array[idx] = new b("PREFER_RGB_565", 2);
        b.n0 = new b[3];
        b.Z = new b("PREFER_ARGB_8888_DISALLOW_HARDWARE", 1);
        return;
    }

    private b(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static b valueOf(String p0) {
        Enum var1 = Enum.valueOf(b.class, p0);
        return var1;
    }

    public static b[] values() {
        Object var1 = b.n0.clone();
        return var1;
    }
}
