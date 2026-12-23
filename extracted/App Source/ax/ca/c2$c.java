// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.c2$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public enum c2$c {

    public static c2$c X;
    public static c2$c Y;
    public static c2$c Z;
    public static c2$c n0;
    public static c2$c o0;
    public static c2$c p0;
    public static c2$c q;
    public static c2$c q0;
    public static c2$c r0;
    public static c2$c s0;
    public static c2$c t0;
    private static final c2$c[] u0;

    static {
        new c2$c("LOOKUP_FAILED", 0);
        c2$c.q = new c2$c("LOOKUP_FAILED", 0);
        new c2$c("PATH", 1);
        c2$c.X = new c2$c("PATH", 1);
        new c2$c("PROPERTIES_ERROR", 2);
        c2$c.Y = new c2$c("PROPERTIES_ERROR", 2);
        new c2$c("TOO_MANY_SHARED_FOLDER_TARGETS", 3);
        c2$c.Z = new c2$c("TOO_MANY_SHARED_FOLDER_TARGETS", 3);
        new c2$c("TOO_MANY_WRITE_OPERATIONS", 4);
        c2$c.n0 = new c2$c("TOO_MANY_WRITE_OPERATIONS", 4);
        new c2$c("CONCURRENT_SESSION_DATA_NOT_ALLOWED", 5);
        c2$c.o0 = new c2$c("CONCURRENT_SESSION_DATA_NOT_ALLOWED", 5);
        new c2$c("CONCURRENT_SESSION_NOT_CLOSED", 6);
        c2$c.p0 = new c2$c("CONCURRENT_SESSION_NOT_CLOSED", 6);
        new c2$c("CONCURRENT_SESSION_MISSING_DATA", 7);
        c2$c.q0 = new c2$c("CONCURRENT_SESSION_MISSING_DATA", 7);
        new c2$c("PAYLOAD_TOO_LARGE", 8);
        c2$c.r0 = new c2$c("PAYLOAD_TOO_LARGE", 8);
        new c2$c("CONTENT_HASH_MISMATCH", 9);
        c2$c.s0 = new c2$c("CONTENT_HASH_MISMATCH", 9);
        new c2$c("OTHER", 10);
        c2$c.t0 = new c2$c("OTHER", 10);
        array[idx] = new c2$c("LOOKUP_FAILED", 0);
        array[idx] = new c2$c("PATH", 1);
        array[idx] = new c2$c("PROPERTIES_ERROR", 2);
        array[idx] = new c2$c("TOO_MANY_SHARED_FOLDER_TARGETS", 3);
        array[idx] = new c2$c("TOO_MANY_WRITE_OPERATIONS", 4);
        array[idx] = new c2$c("CONCURRENT_SESSION_DATA_NOT_ALLOWED", 5);
        array[idx] = new c2$c("CONCURRENT_SESSION_NOT_CLOSED", 6);
        array[idx] = new c2$c("CONCURRENT_SESSION_MISSING_DATA", 7);
        array[idx] = new c2$c("PAYLOAD_TOO_LARGE", 8);
        array[idx] = new c2$c("CONTENT_HASH_MISMATCH", 9);
        array[idx] = new c2$c("OTHER", 10);
        c2$c.u0 = new c2$c[11];
        return;
    }

    private c2$c(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static c2$c valueOf(String p0) {
        Enum var1 = Enum.valueOf(c2$c.class, p0);
        return var1;
    }

    public static c2$c[] values() {
        Object var1 = c2$c.u0.clone();
        return var1;
    }
}
