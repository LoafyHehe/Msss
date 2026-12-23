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
        if (var3 == 0) {
        } else {
            o0.i(new long[(((7 + var3) & (7 + var3)) >> ((7 + var3) & (7 + var3)))]);
            new long[(((7 + var3) & (7 + var3)) >> ((7 + var3) & (7 + var3)))][(r2 >> var3)] = ((new long[(((7 + var3) & (7 + var3)) >> ((7 + var3) & (7 + var3)))][(r2 >> var3)] & (~(255L << ((r3 & var3) << (r3 & var3))))) | (255L << ((r3 & var3) << (r3 & var3))));
        }
        if (var3 == 0) {
        } else {
        }
        if (var3 == 0) {
        } else {
        }
        return;
    }

    public static final int a(int p0) {
        if (p0 == 7) {
            return 8;
        }
        return (((r1 + p0) / 7) + p0);
    }
}
