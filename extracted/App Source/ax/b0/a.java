// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.b0.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.b0;

public final class a {

    public static final int[] a;
    public static final Object[] b;

    static {
        a.a = new int[0];
        a.b = new Object[0];
        return;
    }

    public static final int a(int p0, int p1, int[] p2) {
        Class var1 = p2.getClass();
        if (0 <= (p0 + -1)) {
            if (p2[((0 + (p0 + -1)) >>> 1)] < p1) {
                continue;
            }
            if (p2[((0 + (p0 + -1)) >>> 1)] > p1) {
                continue;
            }
            return ((0 + (p0 + -1)) >>> 1);
        }
        return (~0);
    }

    public static final int b(long p0, long[] p1, int p2) {
        Class var1 = p1.getClass();
        if (0 <= (p2 + -1)) {
            if (Long.compare(p1[((0 + (p2 + -1)) >>> 1)], p0) < 0) {
                continue;
            }
            if (Long.compare(p1[((0 + (p2 + -1)) >>> 1)], p0) > 0) {
                continue;
            }
            return ((0 + (p2 + -1)) >>> 1);
        }
        return (~0);
    }
}
