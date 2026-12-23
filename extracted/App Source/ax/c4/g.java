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
        super();
        this.a = new byte[8];
        return;
    }

    public static long a(byte[] p0, int p1, boolean p2) {
        if (p2) {
        }
        if (1 < p1) {
            continue;
        }
        return ((((long) p0[0]) & 255L) & (~g.d[(p1 + -1)]));
    }

    public static int c(int p0) {
        if (0 < g.d.length) {
            if (Long.compare((g.d[0] & ((long) p0)), 0L) != 0) {
                return (0 + 1);
            }
            continue;
        }
        return -1;
    }

    public int b() {
        return this.c;
    }

    public long d(o p0, boolean p1, boolean p2, int p3) {
        if (this.b == 0) {
            boolean var1 = p0.a(this.a, 0, 1, p1);
            if (!var1) {
                return -1L;
            }
            int var2 = g.c((this.a[0] & 255));
            this.c = var2;
            if (var2 != -1) {
                this.b = 1;
            } else {
                d.u("No valid varint length mask found");
                return 0L;
            }
        }
        if (this.c > p3) {
            this.b = 0;
            return -2L;
        }
        if (this.c != 1) {
            p0.readFully(this.a, 1, (this.c - 1));
        }
        this.b = 0;
        long var3 = g.a(this.a, this.c, p2);
        return var3;
    }

    public void e() {
        this.b = 0;
        this.c = 0;
        return;
    }
}
