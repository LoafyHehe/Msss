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
        new r1("W32H32", 0);
        r1.q = new r1("W32H32", 0);
        new r1("W64H64", 1);
        r1.X = new r1("W64H64", 1);
        new r1("W128H128", 2);
        r1.Y = new r1("W128H128", 2);
        new r1("W256H256", 3);
        r1.Z = new r1("W256H256", 3);
        new r1("W480H320", 4);
        r1.n0 = new r1("W480H320", 4);
        new r1("W640H480", 5);
        r1.o0 = new r1("W640H480", 5);
        new r1("W960H640", 6);
        r1.p0 = new r1("W960H640", 6);
        new r1("W1024H768", 7);
        r1.q0 = new r1("W1024H768", 7);
        new r1("W2048H1536", 8);
        r1.r0 = new r1("W2048H1536", 8);
        array[idx] = new r1("W32H32", 0);
        array[idx] = new r1("W64H64", 1);
        array[idx] = new r1("W128H128", 2);
        array[idx] = new r1("W256H256", 3);
        array[idx] = new r1("W480H320", 4);
        array[idx] = new r1("W640H480", 5);
        array[idx] = new r1("W960H640", 6);
        array[idx] = new r1("W1024H768", 7);
        array[idx] = new r1("W2048H1536", 8);
        r1.s0 = new r1[9];
        return;
    }

    private r1(String p0, int p1) {
        new Enum(p0, p1);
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
