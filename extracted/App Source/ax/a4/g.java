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
        new b();
        new b().a = p0;
        new b().b = p1;
        return;
    }

    public static g d(a0 p0, long p1, g0 p2) {
        long var1 = g.e(p0, p1, r3);
        long var2 = p2.b(var1, p1);
        new g(var1, p1, var2, p2);
        return new g(var1, p1, var2, p2);
    }

    public static long e(a0 p0, long p1) {
        int var1 = p0.M();
        if (r6 == null || r6 == 0) {
            // jump to target [offset 21]
        }
        long var5 = p0.O();
        return 8589934591L;
        return -9223372036854775807L;
    }

    public String toString() {
        new StringBuilder("SCTE-35 TimeSignalCommand { ptsTime=");
        StringBuilder var2 = new StringBuilder("SCTE-35 TimeSignalCommand { ptsTime=").append(this.a, r2);
        StringBuilder var3 = new StringBuilder("SCTE-35 TimeSignalCommand { ptsTime=").append(", playbackPositionUs= ");
        String var4 = a0.b(new StringBuilder("SCTE-35 TimeSignalCommand { ptsTime="), this.b, r2, " }");
        return var4;
    }
}
