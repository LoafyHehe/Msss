// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.j4 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public enum j4 {

    public static j4 X;
    public static j4 Y;
    public static final j4[] Z;
    public final k4[] q;

    static {
        new k4[2][0] = k4.X;
        new k4[2][1] = k4.Y;
        j4 var1 = new j4("STORAGE", 0, new k4[2]);
        j4.X = var1;
        new k4[1][0] = k4.Z;
        j4 var2 = new j4("DMA", 1, new k4[1]);
        j4.Y = var2;
        new j4[2][0] = var1;
        new j4[2][1] = var2;
        j4.Z = new j4[2];
        return;
    }

    public j4(String p0, int p1, k4[] p2) {
        super(p0, p1);
        this.q = p2;
        return;
    }

    public static j4[] values() {
        Object var1 = j4.Z.clone();
        return var1;
    }
}
