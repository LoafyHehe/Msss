// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.k4 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public enum k4 {

    public static k4 X;
    public static k4 Y;
    public static k4 Z;
    public static k4 n0;
    public static final k4[] o0;
    public final String q;

    static {
        new k4("AD_STORAGE", 0, "ad_storage");
        k4.X = new k4("AD_STORAGE", 0, "ad_storage");
        new k4("ANALYTICS_STORAGE", 1, "analytics_storage");
        k4.Y = new k4("ANALYTICS_STORAGE", 1, "analytics_storage");
        new k4("AD_USER_DATA", 2, "ad_user_data");
        k4.Z = new k4("AD_USER_DATA", 2, "ad_user_data");
        new k4("AD_PERSONALIZATION", 3, "ad_personalization");
        k4.n0 = new k4("AD_PERSONALIZATION", 3, "ad_personalization");
        array[idx] = new k4("AD_STORAGE", 0, "ad_storage");
        array[idx] = new k4("ANALYTICS_STORAGE", 1, "analytics_storage");
        array[idx] = new k4("AD_USER_DATA", 2, "ad_user_data");
        array[idx] = new k4("AD_PERSONALIZATION", 3, "ad_personalization");
        k4.o0 = new k4[4];
        return;
    }

    public k4(String p0, int p1, String p2) {
        new Enum(p0, p1);
        new Enum(p0, p1).q = p2;
        return;
    }

    public static k4[] values() {
        Object var1 = k4.o0.clone();
        return var1;
    }
}
