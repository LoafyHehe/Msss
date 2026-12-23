// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l9.z (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l9;

public enum z {

    public static z X;
    public static z Y;
    private static final z[] Z;
    private String q;

    static {
        new z("ONLINE", 0, "online");
        z.X = new z("ONLINE", 0, "online");
        new z("OFFLINE", 1, "offline");
        z.Y = new z("OFFLINE", 1, "offline");
        array[idx] = new z("ONLINE", 0, "online");
        array[idx] = new z("OFFLINE", 1, "offline");
        z.Z = new z[2];
        return;
    }

    private z(String p0, int p1, String p2) {
        new Enum(p0, p1);
        new Enum(p0, p1).q = p2;
        return;
    }

    public static z valueOf(String p0) {
        Enum var1 = Enum.valueOf(z.class, p0);
        return var1;
    }

    public static z[] values() {
        Object var1 = z.Z.clone();
        return var1;
    }

    public String toString() {
        return this.q;
    }
}
