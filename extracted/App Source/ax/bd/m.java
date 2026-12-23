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
        m var1 = new m("UNSET", 0, 48);
        m.X = var1;
        m var2 = new m("REMOTE_DEFAULT", 1, 49);
        m.Y = var2;
        m var3 = new m("REMOTE_DELEGATION", 2, 50);
        m.Z = var3;
        m var4 = new m("MANIFEST", 3, 51);
        m.n0 = var4;
        m var5 = new m("INITIALIZATION", 4, 52);
        m.o0 = var5;
        m var6 = new m("API", 5, 53);
        m.p0 = var6;
        m var7 = new m("CHILD_ACCOUNT", 6, 54);
        m var8 = new m("TCF", 7, 55);
        m.q0 = var8;
        m var9 = new m("REMOTE_ENFORCED_DEFAULT", 8, 56);
        m.r0 = var9;
        m var10 = new m("FAILSAFE", 9, 57);
        m.s0 = var10;
        new m[10][0] = var1;
        new m[10][1] = var2;
        new m[10][2] = var3;
        new m[10][3] = var4;
        new m[10][4] = var5;
        new m[10][5] = var6;
        new m[10][6] = var7;
        new m[10][7] = var8;
        new m[10][8] = var9;
        new m[10][9] = var10;
        m.t0 = new m[10];
        return;
    }

    public m(String p0, int p1, char p2) {
        super(p0, p1);
        this.q = p2;
        return;
    }

    public static m[] values() {
        Object var1 = m.t0.clone();
        return var1;
    }
}
