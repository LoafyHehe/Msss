// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.m (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public enum m {

    public static m X;
    public static m Y;
    public static m Z;
    public static m n0;
    public static m o0;
    public static m p0;
    public static m q0;
    public static m r0;
    public static m s0;
    public static final m[] t0;
    public final char q;

    static {
        new m("UNSET", 0, 48);
        m.X = new m("UNSET", 0, 48);
        new m("REMOTE_DEFAULT", 1, 49);
        m.Y = new m("REMOTE_DEFAULT", 1, 49);
        new m("REMOTE_DELEGATION", 2, 50);
        m.Z = new m("REMOTE_DELEGATION", 2, 50);
        new m("MANIFEST", 3, 51);
        m.n0 = new m("MANIFEST", 3, 51);
        new m("INITIALIZATION", 4, 52);
        m.o0 = new m("INITIALIZATION", 4, 52);
        new m("API", 5, 53);
        m.p0 = new m("API", 5, 53);
        new m("CHILD_ACCOUNT", 6, 54);
        new m("TCF", 7, 55);
        m.q0 = new m("TCF", 7, 55);
        new m("REMOTE_ENFORCED_DEFAULT", 8, 56);
        m.r0 = new m("REMOTE_ENFORCED_DEFAULT", 8, 56);
        new m("FAILSAFE", 9, 57);
        m.s0 = new m("FAILSAFE", 9, 57);
        array[idx] = new m("UNSET", 0, 48);
        array[idx] = new m("REMOTE_DEFAULT", 1, 49);
        array[idx] = new m("REMOTE_DELEGATION", 2, 50);
        array[idx] = new m("MANIFEST", 3, 51);
        array[idx] = new m("INITIALIZATION", 4, 52);
        array[idx] = new m("API", 5, 53);
        array[idx] = new m("CHILD_ACCOUNT", 6, 54);
        array[idx] = new m("TCF", 7, 55);
        array[idx] = new m("REMOTE_ENFORCED_DEFAULT", 8, 56);
        array[idx] = new m("FAILSAFE", 9, 57);
        m.t0 = new m[10];
        return;
    }

    public m(String p0, int p1, char p2) {
        new Enum(p0, p1);
        new Enum(p0, p1).q = p2;
        return;
    }

    public static m[] values() {
        Object var1 = m.t0.clone();
        return var1;
    }
}
