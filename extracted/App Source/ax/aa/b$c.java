// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.aa.b$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.aa;

public enum b$c {

    public static b$c X;
    public static b$c Y;
    public static b$c Z;
    public static b$c n0;
    public static b$c o0;
    public static b$c p0;
    public static b$c q;
    public static b$c q0;
    private static final b$c[] r0;

    static {
        b$c var1 = new b$c("TEMPLATE_NOT_FOUND", 0);
        b$c.q = var1;
        b$c var3 = new b$c("RESTRICTED_CONTENT", 1);
        b$c.X = var3;
        b$c var5 = new b$c("OTHER", 2);
        b$c.Y = var5;
        b$c var7 = new b$c("PATH", 3);
        b$c.Z = var7;
        b$c var9 = new b$c("UNSUPPORTED_FOLDER", 4);
        b$c.n0 = var9;
        b$c var11 = new b$c("PROPERTY_FIELD_TOO_LARGE", 5);
        b$c.o0 = var11;
        b$c var13 = new b$c("DOES_NOT_FIT_TEMPLATE", 6);
        b$c.p0 = var13;
        b$c var15 = new b$c("DUPLICATE_PROPERTY_GROUPS", 7);
        b$c.q0 = var15;
        new b$c[8][0] = var1;
        new b$c[8][1] = var3;
        new b$c[8][2] = var5;
        new b$c[8][3] = var7;
        new b$c[8][4] = var9;
        new b$c[8][5] = var11;
        new b$c[8][6] = var13;
        new b$c[8][7] = var15;
        b$c.r0 = new b$c[8];
        return;
    }

    private b$c(String p0, int p1) {
        super(p0, p1);
        return;
    }

    public static b$c valueOf(String p0) {
        Enum var1 = Enum.valueOf(b$c.class, p0);
        return var1;
    }

    public static b$c[] values() {
        Object var1 = b$c.r0.clone();
        return var1;
    }
}
