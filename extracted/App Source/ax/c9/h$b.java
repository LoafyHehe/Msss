// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c9.h$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c9;

enum h$b {

    public static h$b X;
    public static h$b Y;
    public static h$b Z;
    public static h$b n0;
    public static h$b o0;
    public static h$b p0;
    public static h$b q;
    public static h$b q0;
    private static final h$b[] r0;

    static {
        new h$b("PENDING", 0);
        h$b.q = new h$b("PENDING", 0);
        new h$b("RUNNING", 1);
        h$b.X = new h$b("RUNNING", 1);
        new h$b("WAITING_FOR_SIZE", 2);
        h$b.Y = new h$b("WAITING_FOR_SIZE", 2);
        new h$b("COMPLETE", 3);
        h$b.Z = new h$b("COMPLETE", 3);
        new h$b("FAILED", 4);
        h$b.n0 = new h$b("FAILED", 4);
        new h$b("CANCELLED", 5);
        h$b.o0 = new h$b("CANCELLED", 5);
        new h$b("CLEARED", 6);
        h$b.p0 = new h$b("CLEARED", 6);
        new h$b("PAUSED", 7);
        h$b.q0 = new h$b("PAUSED", 7);
        array[idx] = new h$b("PENDING", 0);
        array[idx] = new h$b("RUNNING", 1);
        array[idx] = new h$b("WAITING_FOR_SIZE", 2);
        array[idx] = new h$b("COMPLETE", 3);
        array[idx] = new h$b("FAILED", 4);
        array[idx] = new h$b("CANCELLED", 5);
        array[idx] = new h$b("CLEARED", 6);
        array[idx] = new h$b("PAUSED", 7);
        h$b.r0 = new h$b[8];
        return;
    }

    private h$b(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static h$b valueOf(String p0) {
        Enum var1 = Enum.valueOf(h$b.class, p0);
        return var1;
    }

    public static h$b[] values() {
        Object var1 = h$b.r0.clone();
        return var1;
    }
}
