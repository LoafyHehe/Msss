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
        k4 var1 = new k4("AD_STORAGE", 0, "ad_storage");
        k4.X = var1;
        k4 var2 = new k4("ANALYTICS_STORAGE", 1, "analytics_storage");
        k4.Y = var2;
        k4 var3 = new k4("AD_USER_DATA", 2, "ad_user_data");
        k4.Z = var3;
        k4 var4 = new k4("AD_PERSONALIZATION", 3, "ad_personalization");
        k4.n0 = var4;
        new k4[4][0] = var1;
        new k4[4][1] = var2;
        new k4[4][2] = var3;
        new k4[4][3] = var4;
        k4.o0 = new k4[4];
        return;
    }

    public k4(String p0, int p1, String p2) {
        super(p0, p1);
        this.q = p2;
        return;
    }

    public static k4[] values() {
        Object var1 = k4.o0.clone();
        return var1;
    }
}
