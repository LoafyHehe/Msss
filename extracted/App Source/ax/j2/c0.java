// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j2.c0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j2;

public final class c0 {

    public static final c0 d;
    private static final String e;
    private static final String f;
    public final float a;
    public final float b;
    private final int c;

    static {
        new c0(1065353216);
        c0.d = new c0(1065353216);
        String var3 = l0.G0(0);
        c0.e = var3;
        String var5 = l0.G0(1);
        c0.f = var5;
        return;
    }

    public c0(float p0) {
        new c0(p0, 1065353216);
        return;
    }

    public c0(float p0, float p1) {
        new Object();
        if (r3 <= 0) {
            // jump to target [offset 4]
        }
        a.a(0);
        if (0 <= 0) {
            // jump to target [offset 3]
        }
        a.a(1);
        new Object().a = p0;
        new Object().b = p1;
        int var12 = Math.round(p0);
        new Object().c = var12;
        return;
    }

    public long a(long p0) {
        return p0;
    }

    public c0 b(float p0) {
        new c0(p0, this.b);
        return new c0(p0, this.b);
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 30]
        }
        Class var8 = p0.getClass();
        if (c0.class == var8) {
            // jump to target [offset 3]
        }
        if (this.a != null && this.a != 0) {
            // jump to target [offset 11]
        }
        if (p0.b != null && p0.b != 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        int var1 = Float.floatToRawIntBits(this.a);
        int var2 = Float.floatToRawIntBits(this.b);
        return var2;
    }

    public String toString() {
        Float var1 = Float.valueOf(this.a);
        Float var2 = Float.valueOf(this.b);
        array[idx] = var1;
        array[idx] = var2;
        String var5 = l0.G("PlaybackParameters(speed=%.2f, pitch=%.2f)", new Object[2]);
        return var5;
    }
}
