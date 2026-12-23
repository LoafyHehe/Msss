// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l9.q (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l9;

public enum q {

    public static q X;
    private static final q[] Y;
    public static q q;

    static {
        new q("USER", 0);
        q.q = new q("USER", 0);
        new q("TEAM", 1);
        q.X = new q("TEAM", 1);
        array[idx] = new q("USER", 0);
        array[idx] = new q("TEAM", 1);
        q.Y = new q[2];
        return;
    }

    private q(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static q valueOf(String p0) {
        Enum var1 = Enum.valueOf(q.class, p0);
        return var1;
    }

    public static q[] values() {
        Object var1 = q.Y.clone();
        return var1;
    }

    public String toString() {
        String var1 = this.name();
        String var2 = var1.toLowerCase();
        return var2;
    }
}
