// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a4.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a4;

import ax.m2.a0;
import ax.m2.g0;
import java.util.List;

public final class d extends b {

    public final long a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final long f;
    public final long g;
    public final List h;
    public final boolean i;
    public final long j;
    public final int k;
    public final int l;
    public final int m;

    private d(long p0, boolean p1, boolean p2, boolean p3, boolean p4, long p5, long p6, List p7, boolean p8, long p9, int p10, int p11, int p12) {
        super();
        this.a = p0;
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        this.f = p5;
        this.g = p6;
        List var1 = DesugarCollections.unmodifiableList(p7);
        this.h = var1;
        this.i = p8;
        this.j = p9;
        this.k = p10;
        this.l = p11;
        this.m = p12;
        return;
    }

    public static d d(a0 p0, long p1, g0 p2) {
        long var1 = p0.O();
        int var2 = p0.M();
        if ((var2 & 128) == 0) {
        }
        if (true) {
            int var3 = p0.M();
            if ((var3 & 128) == 0) {
            }
            if ((var3 & 64) == 0) {
            }
            if ((var3 & 32) == 0) {
            }
            if ((var3 & 16) == 0) {
            }
            if (false) {
                if (true) {
                    long var4 = g.e(p0, p1);
                }
            }
            if (true) {
                int var5 = p0.M();
                ArrayList var6 = new ArrayList(var5);
                if (0 < var5) {
                    int var7 = p0.M();
                    if (true) {
                        long var8 = g.e(p0, p1);
                    }
                    long var9 = p2.b(-9223372036854775807L);
                    d$b var10 = new d$b(var7, -9223372036854775807L, var9, null);
                    boolean var11 = var6.add(var10);
                    continue;
                }
            }
            if (false) {
                int var12 = p0.M();
                if (Long.compare((128L & ((long) var12)), 0L) == 0) {
                }
                long var13 = p0.O();
            }
            int var14 = p0.U();
            int var15 = p0.M();
            int var16 = p0.M();
        }
        long var17 = p2.b(-9223372036854775807L);
        d var18 = new d(var1, false, false, false, false, -9223372036854775807L, var17, Collections.EMPTY_LIST, false, -9223372036854775807L, 0, 0, 0);
        return var18;
    }

    public String toString() {
        StringBuilder var1 = new StringBuilder("SCTE-35 SpliceInsertCommand { programSplicePts=");
        var1.append(this.f);
        var1.append(", programSplicePlaybackPositionUs= ");
        String var2 = a0.b(var1, this.g, " }");
        return var2;
    }
}
