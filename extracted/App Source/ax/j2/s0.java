// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j2.s0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j2;

public final class s0 {

    public static final s0 e;
    private static final String f;
    private static final String g;
    private static final String h;
    public final int a;
    public final int b;
    @Deprecated
    public final int c;
    public final float d;

    static {
        new s0(0, 0);
        s0.e = new s0(0, 0);
        String var3 = l0.G0(0);
        s0.f = var3;
        String var5 = l0.G0(1);
        s0.g = var5;
        String var7 = l0.G0(3);
        s0.h = var7;
        return;
    }

    public s0(int p0, int p1) {
        new s0(p0, p1, 1065353216);
        return;
    }

    public s0(int p0, int p1, float p2) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = 0;
        new Object().d = p2;
        return;
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if ((p0 instanceof s0) == null || (p0 instanceof s0) == 0) {
            // jump to target [offset 25]
        }
        if (this.a != p0.a) {
            // jump to target [offset 17]
        }
        if (this.b != p0.b) {
            // jump to target [offset 11]
        }
        if (p0.d != null && p0.d != 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        int var1 = Float.floatToRawIntBits(this.d);
        return var1;
    }
}
