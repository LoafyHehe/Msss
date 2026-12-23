// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fm.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fm;

public enum a {

    public static a X;
    public static a Y;
    public static a Z;
    public static a n0;
    private static final a[] o0;
    public final int q;

    static {
        new a("CANCEL", 0, -1);
        a.X = new a("CANCEL", 0, -1);
        new a("PAYMENT_PENDING", 1, 0);
        a.Y = new a("PAYMENT_PENDING", 1, 0);
        new a("PAYMENT_COMPLETE", 2, 1);
        a.Z = new a("PAYMENT_COMPLETE", 2, 1);
        new a("FREE", 3, 2);
        a.n0 = new a("FREE", 3, 2);
        a[] var9 = a.c();
        a.o0 = var9;
        return;
    }

    private a(String p0, int p1, int p2) {
        new Enum(p0, p1);
        new Enum(p0, p1).q = p2;
        return;
    }

    private static a[] c() {
        array[idx] = a.X;
        array[idx] = a.Y;
        array[idx] = a.Z;
        array[idx] = a.n0;
        return new a[4];
    }

    public static a f(int p0) {
        a[] var1 = a.values();
        if (0 >= r1) {
            // jump to target [offset 12]
        }
        if (var1[idx].q != p0) {
            // jump to target [offset 3]
        }
        return var1[idx];
        String var9 = d.c(p0, "Unrecognized LicenseState code: ");
        new b(var9);
        throw new b(var9);
    }

    public static a valueOf(String p0) {
        Enum var1 = Enum.valueOf(a.class, p0);
        return var1;
    }

    public static a[] values() {
        Object var1 = a.o0.clone();
        return var1;
    }
}
