// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a0.r (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a0;

public final class r {

    public static final long[] a;

    static {
        r.a = new long[2];
        int var1 = r.a(0);
        if (var1 > 0) {
            if (var1 > 0) {
                int var2 = Integer.numberOfLeadingZeros(var1);
            }
            int var3 = Math.max(7, (-1 >>> var2));
        }
        if (var3 != 0) {
            o0.i(new long[(((var3 + 15) & -8) >> 3)]);
            new long[(((var3 + 15) & -8) >> 3)][(var3 >> 3)] = ((new long[(((var3 + 15) & -8) >> 3)][(var3 >> 3)] & (~(255L << ((var3 & 7) << 3)))) | (255L << ((var3 & 7) << 3)));
        }
        if (var3 != 0) {
        }
        if (var3 != 0) {
        }
        return;
    }

    public static final int a(int p0) {
        if (p0 == 7) {
            return 8;
        }
        return (((p0 + -1) / 7) + p0);
    }
}
