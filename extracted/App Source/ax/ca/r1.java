// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.r1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public enum r1 {

    public static r1 X;
    public static r1 Y;
    public static r1 Z;
    public static r1 n0;
    public static r1 o0;
    public static r1 p0;
    public static r1 q;
    public static r1 q0;
    public static r1 r0;
    private static final r1[] s0;

    static {
        r1 var1 = new r1("W32H32", 0);
        r1.q = var1;
        r1 var2 = new r1("W64H64", 1);
        r1.X = var2;
        r1 var3 = new r1("W128H128", 2);
        r1.Y = var3;
        r1 var4 = new r1("W256H256", 3);
        r1.Z = var4;
        r1 var5 = new r1("W480H320", 4);
        r1.n0 = var5;
        r1 var6 = new r1("W640H480", 5);
        r1.o0 = var6;
        r1 var7 = new r1("W960H640", 6);
        r1.p0 = var7;
        r1 var8 = new r1("W1024H768", 7);
        r1.q0 = var8;
        r1 var9 = new r1("W2048H1536", 8);
        r1.r0 = var9;
        new r1[9][0] = var1;
        new r1[9][1] = var2;
        new r1[9][2] = var3;
        new r1[9][3] = var4;
        new r1[9][4] = var5;
        new r1[9][5] = var6;
        new r1[9][6] = var7;
        new r1[9][7] = var8;
        new r1[9][8] = var9;
        r1.s0 = new r1[9];
        return;
    }

    private r1(String p0, int p1) {
        super(p0, p1);
        return;
    }

    public static r1 valueOf(String p0) {
        Enum var1 = Enum.valueOf(r1.class, p0);
        return var1;
    }

    public static r1[] values() {
        Object var1 = r1.s0.clone();
        return var1;
    }
}
