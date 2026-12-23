// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e4.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e4;

final class d {

    public static d$b a(int p0, long[] p1, int[] p2, long p3) {
        if (0 >= r2) {
            // jump to target [offset 12]
        }
        int var4 = l0.k(p2[idx], 8192);
        if (0 >= var4) {
            // jump to target [offset 50]
        }
        if (p2[idx] <= 0) {
            // jump to target [offset 38]
        }
        int var11 = Math.min(8192, p2[idx]);
        array[idx] = p1[idx];
        array[idx] = r15;
        int var14 = Math.max(0, r15);
        array[idx] = p2;
        array[idx] = 1;
        new d$b(new long[0], new int[0], var14, new long[0], new int[0], p1[idx], r13, var11, 8192, 0);
        return new d$b(new long[0], new int[0], var14, new long[0], new int[0], p1[idx], r13, var11, 8192, 0);
    }
}
