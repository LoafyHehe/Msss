// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.c1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public enum c1 {

    public static c1 X;
    public static c1 Y;
    public static c1 Z;
    public static c1 n0;
    private static final c1[] o0;
    public static c1 q;

    static {
        c1 var1 = new c1("FILENAME", 0);
        c1.q = var1;
        c1 var2 = new c1("FILE_CONTENT", 1);
        c1.X = var2;
        c1 var3 = new c1("FILENAME_AND_CONTENT", 2);
        c1.Y = var3;
        c1 var4 = new c1("IMAGE_CONTENT", 3);
        c1.Z = var4;
        c1 var5 = new c1("OTHER", 4);
        c1.n0 = var5;
        new c1[5][0] = var1;
        new c1[5][1] = var2;
        new c1[5][2] = var3;
        new c1[5][3] = var4;
        new c1[5][4] = var5;
        c1.o0 = new c1[5];
        return;
    }

    private c1(String p0, int p1) {
        super(p0, p1);
        return;
    }

    public static c1 valueOf(String p0) {
        Enum var1 = Enum.valueOf(c1.class, p0);
        return var1;
    }

    public static c1[] values() {
        Object var1 = c1.o0.clone();
        return var1;
    }
}
