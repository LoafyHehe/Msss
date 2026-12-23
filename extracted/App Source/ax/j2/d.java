// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j2.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j2;

public final class d {

    public final int a;
    public final float b;

    public d(int p0, float p1) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        return;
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
        if (d.class == var8) {
            // jump to target [offset 3]
        }
        if (this.a != p0.a) {
            // jump to target [offset 13]
        }
        int var15 = Float.compare(p0.b, this.b);
        if (var15 != null && var15 != 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        int var1 = Float.floatToIntBits(this.b);
        return var1;
    }
}
