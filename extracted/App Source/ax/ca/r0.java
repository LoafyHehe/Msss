// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.r0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public enum r0 {

    public static r0 X;
    private static final r0[] Y;
    public static r0 q;

    static {
        new r0("IS_SHARED_FOLDER", 0);
        r0.q = new r0("IS_SHARED_FOLDER", 0);
        new r0("OTHER", 1);
        r0.X = new r0("OTHER", 1);
        array[idx] = new r0("IS_SHARED_FOLDER", 0);
        array[idx] = new r0("OTHER", 1);
        r0.Y = new r0[2];
        return;
    }

    private r0(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static r0 valueOf(String p0) {
        Enum var1 = Enum.valueOf(r0.class, p0);
        return var1;
    }

    public static r0[] values() {
        Object var1 = r0.Y.clone();
        return var1;
    }
}
