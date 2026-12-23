// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.h4.m$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.h4;

class m$b implements Comparable {

    private final byte[] X;
    private final long q;

    private m$b(long p0, byte[] p1) {
        new Object();
        new Object().q = p0;
        new Object().X = p1;
        return;
    }

    public m$b(long p0, byte[] p1, m$a p2) {
        new m$b(p0, r2, p1);
        return;
    }

    public static long c(m$b p0) {
        return p0.q;
    }

    public static byte[] f(m$b p0) {
        return p0.X;
    }

    public int compareTo(Object p0) {
        int var1 = this.g(p0);
        return var1;
    }

    public int g(m$b p0) {
        int var1 = Long.compare(this.q, r1, p0.q, r3);
        return var1;
    }
}
