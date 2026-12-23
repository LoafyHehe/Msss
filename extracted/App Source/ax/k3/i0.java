// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k3.i0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k3;

public final class i0 {

    public static final i0 c;
    public final long a;
    public final long b;

    static {
        new i0(0L, r2, 0L, r2);
        i0.c = new i0(0L, r2, 0L, r2);
        return;
    }

    public i0(long p0, long p1) {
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
        if (i0.class == var8) {
            // jump to target [offset 3]
        }
        if (r6 != null && r6 != 0) {
            // jump to target [offset 11]
        }
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        return r1;
    }

    public String toString() {
        new StringBuilder("[timeUs=");
        StringBuilder var2 = new StringBuilder("[timeUs=").append(this.a, r2);
        StringBuilder var3 = new StringBuilder("[timeUs=").append(", position=");
        String var4 = a0.b(new StringBuilder("[timeUs="), this.b, r2, "]");
        return var4;
    }
}
