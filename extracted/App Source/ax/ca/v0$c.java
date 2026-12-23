// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.v0$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public enum v0$c {

    public static v0$c X;
    public static v0$c Y;
    public static v0$c Z;
    public static v0$c n0;
    public static v0$c o0;
    public static v0$c p0;
    public static v0$c q;
    public static v0$c q0;
    public static v0$c r0;
    public static v0$c s0;
    public static v0$c t0;
    public static v0$c u0;
    public static v0$c v0;
    public static v0$c w0;
    public static v0$c x0;
    private static final v0$c[] y0;

    static {
        new v0$c("FROM_LOOKUP", 0);
        v0$c.q = new v0$c("FROM_LOOKUP", 0);
        new v0$c("FROM_WRITE", 1);
        v0$c.X = new v0$c("FROM_WRITE", 1);
        new v0$c("TO", 2);
        v0$c.Y = new v0$c("TO", 2);
        new v0$c("CANT_COPY_SHARED_FOLDER", 3);
        v0$c.Z = new v0$c("CANT_COPY_SHARED_FOLDER", 3);
        new v0$c("CANT_NEST_SHARED_FOLDER", 4);
        v0$c.n0 = new v0$c("CANT_NEST_SHARED_FOLDER", 4);
        new v0$c("CANT_MOVE_FOLDER_INTO_ITSELF", 5);
        v0$c.o0 = new v0$c("CANT_MOVE_FOLDER_INTO_ITSELF", 5);
        new v0$c("TOO_MANY_FILES", 6);
        v0$c.p0 = new v0$c("TOO_MANY_FILES", 6);
        new v0$c("DUPLICATED_OR_NESTED_PATHS", 7);
        v0$c.q0 = new v0$c("DUPLICATED_OR_NESTED_PATHS", 7);
        new v0$c("CANT_TRANSFER_OWNERSHIP", 8);
        v0$c.r0 = new v0$c("CANT_TRANSFER_OWNERSHIP", 8);
        new v0$c("INSUFFICIENT_QUOTA", 9);
        v0$c.s0 = new v0$c("INSUFFICIENT_QUOTA", 9);
        new v0$c("INTERNAL_ERROR", 10);
        v0$c.t0 = new v0$c("INTERNAL_ERROR", 10);
        new v0$c("CANT_MOVE_SHARED_FOLDER", 11);
        v0$c.u0 = new v0$c("CANT_MOVE_SHARED_FOLDER", 11);
        new v0$c("CANT_MOVE_INTO_VAULT", 12);
        v0$c.v0 = new v0$c("CANT_MOVE_INTO_VAULT", 12);
        new v0$c("CANT_MOVE_INTO_FAMILY", 13);
        v0$c.w0 = new v0$c("CANT_MOVE_INTO_FAMILY", 13);
        new v0$c("OTHER", 14);
        v0$c.x0 = new v0$c("OTHER", 14);
        array[idx] = new v0$c("FROM_LOOKUP", 0);
        array[idx] = new v0$c("FROM_WRITE", 1);
        array[idx] = new v0$c("TO", 2);
        array[idx] = new v0$c("CANT_COPY_SHARED_FOLDER", 3);
        array[idx] = new v0$c("CANT_NEST_SHARED_FOLDER", 4);
        array[idx] = new v0$c("CANT_MOVE_FOLDER_INTO_ITSELF", 5);
        array[idx] = new v0$c("TOO_MANY_FILES", 6);
        array[idx] = new v0$c("DUPLICATED_OR_NESTED_PATHS", 7);
        array[idx] = new v0$c("CANT_TRANSFER_OWNERSHIP", 8);
        array[idx] = new v0$c("INSUFFICIENT_QUOTA", 9);
        array[idx] = new v0$c("INTERNAL_ERROR", 10);
        array[idx] = new v0$c("CANT_MOVE_SHARED_FOLDER", 11);
        array[idx] = new v0$c("CANT_MOVE_INTO_VAULT", 12);
        array[idx] = new v0$c("CANT_MOVE_INTO_FAMILY", 13);
        array[idx] = new v0$c("OTHER", 14);
        v0$c.y0 = new v0$c[15];
        return;
    }

    private v0$c(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static v0$c valueOf(String p0) {
        Enum var1 = Enum.valueOf(v0$c.class, p0);
        return var1;
    }

    public static v0$c[] values() {
        Object var1 = v0$c.y0.clone();
        return var1;
    }
}
