// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a4.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a4;

import ax.m2.a0;
import ax.m2.g0;

public final class g extends b {

    public final long a;
    public final long b;

    private g(long p0, long p1) {
        super();
        this.a = p0;
        this.b = p1;
        return;
    }

    public static g d(a0 p0, long p1, g0 p2) {
        long var1 = g.e(p0, p1);
        long var2 = p2.b(var1);
        g var3 = new g(var1, var2);
        return var3;
    }

    public static long e(a0 p0, long p1) {
        int var1 = p0.M();
        if (Long.compare((128L & ((long) var1)), 0L) != 0) {
            long var2 = p0.O();
            return (8589934591L & ((((((long) var1) & 1L) << 32) | var2) + p1));
        }
        return -9223372036854775807L;
    }

    public String toString() {
        StringBuilder var1 = new StringBuilder("SCTE-35 TimeSignalCommand { ptsTime=");
        var1.append(this.a);
        var1.append(", playbackPositionUs= ");
        String var2 = a0.b(var1, this.b, " }");
        return var2;
    }
}
