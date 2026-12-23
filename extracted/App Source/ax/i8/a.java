// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i8.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i8;

public enum a {

    public static a X;
    public static a Y;
    public static a Z;
    public static a n0;
    private static final a[] o0;
    public static a q;

    static {
        new a("LOCAL", 0);
        a.q = new a("LOCAL", 0);
        new a("REMOTE", 1);
        a.X = new a("REMOTE", 1);
        new a("DATA_DISK_CACHE", 2);
        a.Y = new a("DATA_DISK_CACHE", 2);
        new a("RESOURCE_DISK_CACHE", 3);
        a.Z = new a("RESOURCE_DISK_CACHE", 3);
        new a("MEMORY_CACHE", 4);
        a.n0 = new a("MEMORY_CACHE", 4);
        array[idx] = new a("LOCAL", 0);
        array[idx] = new a("REMOTE", 1);
        array[idx] = new a("DATA_DISK_CACHE", 2);
        array[idx] = new a("RESOURCE_DISK_CACHE", 3);
        array[idx] = new a("MEMORY_CACHE", 4);
        a.o0 = new a[5];
        return;
    }

    private a(String p0, int p1) {
        new Enum(p0, p1);
        return;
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
