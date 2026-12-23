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
        new b$c("TEMPLATE_NOT_FOUND", 0);
        b$c.q = new b$c("TEMPLATE_NOT_FOUND", 0);
        new b$c("RESTRICTED_CONTENT", 1);
        b$c.X = new b$c("RESTRICTED_CONTENT", 1);
        new b$c("OTHER", 2);
        b$c.Y = new b$c("OTHER", 2);
        new b$c("PATH", 3);
        b$c.Z = new b$c("PATH", 3);
        new b$c("UNSUPPORTED_FOLDER", 4);
        b$c.n0 = new b$c("UNSUPPORTED_FOLDER", 4);
        new b$c("PROPERTY_FIELD_TOO_LARGE", 5);
        b$c.o0 = new b$c("PROPERTY_FIELD_TOO_LARGE", 5);
        new b$c("DOES_NOT_FIT_TEMPLATE", 6);
        b$c.p0 = new b$c("DOES_NOT_FIT_TEMPLATE", 6);
        new b$c("DUPLICATE_PROPERTY_GROUPS", 7);
        b$c.q0 = new b$c("DUPLICATE_PROPERTY_GROUPS", 7);
        array[idx] = new b$c("TEMPLATE_NOT_FOUND", 0);
        array[idx] = new b$c("RESTRICTED_CONTENT", 1);
        array[idx] = new b$c("OTHER", 2);
        array[idx] = new b$c("PATH", 3);
        array[idx] = new b$c("UNSUPPORTED_FOLDER", 4);
        array[idx] = new b$c("PROPERTY_FIELD_TOO_LARGE", 5);
        array[idx] = new b$c("DOES_NOT_FIT_TEMPLATE", 6);
        array[idx] = new b$c("DUPLICATE_PROPERTY_GROUPS", 7);
        b$c.r0 = new b$c[8];
        return;
    }

    private b$c(String p0, int p1) {
        new Enum(p0, p1);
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
