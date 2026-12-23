// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.f2$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public enum f2$c {

    public static f2$c X;
    public static f2$c Y;
    public static f2$c Z;
    public static f2$c n0;
    public static f2$c o0;
    public static f2$c p0;
    public static f2$c q;
    public static f2$c q0;
    public static f2$c r0;
    private static final f2$c[] s0;

    static {
        new f2$c("NOT_FOUND", 0);
        f2$c.q = new f2$c("NOT_FOUND", 0);
        new f2$c("INCORRECT_OFFSET", 1);
        f2$c.X = new f2$c("INCORRECT_OFFSET", 1);
        new f2$c("CLOSED", 2);
        f2$c.Y = new f2$c("CLOSED", 2);
        new f2$c("NOT_CLOSED", 3);
        f2$c.Z = new f2$c("NOT_CLOSED", 3);
        new f2$c("TOO_LARGE", 4);
        f2$c.n0 = new f2$c("TOO_LARGE", 4);
        new f2$c("CONCURRENT_SESSION_INVALID_OFFSET", 5);
        f2$c.o0 = new f2$c("CONCURRENT_SESSION_INVALID_OFFSET", 5);
        new f2$c("CONCURRENT_SESSION_INVALID_DATA_SIZE", 6);
        f2$c.p0 = new f2$c("CONCURRENT_SESSION_INVALID_DATA_SIZE", 6);
        new f2$c("PAYLOAD_TOO_LARGE", 7);
        f2$c.q0 = new f2$c("PAYLOAD_TOO_LARGE", 7);
        new f2$c("OTHER", 8);
        f2$c.r0 = new f2$c("OTHER", 8);
        array[idx] = new f2$c("NOT_FOUND", 0);
        array[idx] = new f2$c("INCORRECT_OFFSET", 1);
        array[idx] = new f2$c("CLOSED", 2);
        array[idx] = new f2$c("NOT_CLOSED", 3);
        array[idx] = new f2$c("TOO_LARGE", 4);
        array[idx] = new f2$c("CONCURRENT_SESSION_INVALID_OFFSET", 5);
        array[idx] = new f2$c("CONCURRENT_SESSION_INVALID_DATA_SIZE", 6);
        array[idx] = new f2$c("PAYLOAD_TOO_LARGE", 7);
        array[idx] = new f2$c("OTHER", 8);
        f2$c.s0 = new f2$c[9];
        return;
    }

    private f2$c(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static f2$c valueOf(String p0) {
        Enum var1 = Enum.valueOf(f2$c.class, p0);
        return var1;
    }

    public static f2$c[] values() {
        Object var1 = f2$c.s0.clone();
        return var1;
    }
}
