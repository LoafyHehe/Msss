// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c4.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c4;

import ax.k3.o;

final class g {

    private static final long[] d;
    private final byte[] a;
    private int b;
    private int c;

    static {
        g.d = new long[8];
        return;
    }

    public g() {
        new Object();
        new Object().a = new byte[8];
        return;
    }

    public static long a(byte[] p0, int p1, boolean p2) {
        if (p2 == null || p2 == 0) {
            // jump to target [offset 10]
        }
        if (1 >= p1) {
            // jump to target [offset 13]
        }
        return p0[idx];
    }

    public static int c(int p0) {
        if (0 >= r2) {
            // jump to target [offset 18]
        }
        if (g.d == null || g.d == 0) {
            // jump to target [offset 5]
        }
        return 0;
        return -1;
    }

    public int b() {
        return this.c;
    }

    public long d(o p0, boolean p1, boolean p2, int p3) {
        if (this.b != null && this.b != 0) {
            // jump to target [offset 39]
        }
        boolean var4 = p0.a(this.a, 0, 1, p1);
        if (var4 != null && var4 != 0) {
            // jump to target [offset 5]
        }
        return -1L;
        int var9 = g.c(this.a[idx]);
        this.c = var9;
        if (var9 == -1) {
            // jump to target [offset 5]
        }
        this.b = 1;
        d.u("No valid varint length mask found");
        return 0L;
        if (this.c <= p3) {
            // jump to target [offset 7]
        }
        this.b = 0;
        return -2L;
        if (this.c == 1) {
            // jump to target [offset 8]
        }
        -2L.readFully(this.a, 1, this.c);
        this.b = 0;
        long var27 = g.a(this.a, this.c, p2);
        return var27;
    }

    public void e() {
        this.b = 0;
        this.c = 0;
        return;
    }
}
