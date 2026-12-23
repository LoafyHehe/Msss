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
        if ((var2 & var2) != 0) {
        } else {
        }
        if (0 == 0) {
            int var3 = p0.M();
            if ((r10 & var3) != 0) {
            } else {
            }
            if ((r11 & var3) != 0) {
            } else {
            }
            if ((r12 & var3) != 0) {
            } else {
            }
            if ((var3 & var3) != 0) {
            } else {
            }
            if (0 != 0) {
                if (0 == 0) {
                    long var4 = g.e(p0, p1, r27);
                } else {
                }
            }
            if (0 == 0) {
                int var5 = p0.M();
                ArrayList var6 = new ArrayList(var5);
                if (0 < var5) {
                    int var7 = p0.M();
                    if (0 == 0) {
                        long var8 = g.e(p0, p1, r27);
                    } else {
                    }
                    long var9 = p2.b(-9223372036854775807L, var5);
                    d$b var10 = new d$b(var7, -9223372036854775807L, r20, var9, r22, 0);
                    boolean var11 = var6.add(var10);
                    continue;
                }
            }
            if (0 != 0) {
                int var12 = p0.M();
                if (0 != 0) {
                } else {
                }
                long var13 = p0.O();
            } else {
            }
            int var14 = p0.U();
            int var15 = p0.M();
            int var16 = p0.M();
        } else {
        }
        long var17 = p2.b(-9223372036854775807L, r8);
        d var18 = new d(var1, r2, false, false, false, 0, -9223372036854775807L, r8, var17, r10, Collections.EMPTY_LIST, 0, -9223372036854775807L, r14, 0, 0, 0);
        return var18;
    }

    public String toString() {
        StringBuilder var1 = new StringBuilder("SCTE-35 SpliceInsertCommand { programSplicePts=");
        var1.append(this.f, r2);
        var1.append(", programSplicePlaybackPositionUs= ");
        String var2 = a0.b(var1, this.g, r2, " }");
        return var2;
    }
}
