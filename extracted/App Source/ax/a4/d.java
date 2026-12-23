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
        List var9 = DesugarCollections.unmodifiableList(p7);
        this.h = var9;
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
        if (var2 == null || var2 == 0) {
            // jump to target [offset 4]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 172]
        }
        int var9 = p0.M();
        if (r10 == null || r10 == 0) {
            // jump to target [offset 4]
        }
        if (r11 == null || r11 == 0) {
            // jump to target [offset 4]
        }
        if (r12 == null || r12 == 0) {
            // jump to target [offset 4]
        }
        if (var9 == null || var9 == 0) {
            // jump to target [offset 4]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 9]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 7]
        }
        long var28 = g.e(p0, p1, r27);
        if (0 != null && 0 != 0) {
            // jump to target [offset 56]
        }
        int var32 = p0.M();
        ArrayList var33 = new ArrayList(var32);
        if (0 >= var32) {
            // jump to target [offset 43]
        }
        int var37 = p0.M();
        if (0 != null && 0 != 0) {
            // jump to target [offset 11]
        }
        long var41 = g.e(p0, p1, r27);
        long var42 = p2.b(-9223372036854775807L, var32);
        d$b var43 = new d$b(var37, -9223372036854775807L, r20, var42, r22, 0);
        boolean var44 = var33.add(var43);
        if (0 == null || 0 == 0) {
            // jump to target [offset 43]
        }
        int var48 = p0.M();
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        long var52 = p0.O();
        int var53 = p0.U();
        int var54 = p0.M();
        int var55 = p0.M();
        long var56 = p2.b(-9223372036854775807L, r8);
        d var57 = new d(var1, r2, 0, 0, 0, 0, -9223372036854775807L, r8, var56, 0, 0, 0, -9223372036854775807L, r14, 0, 0, 0);
        return var57;
    }

    public String toString() {
        StringBuilder var1 = new StringBuilder("SCTE-35 SpliceInsertCommand { programSplicePts=");
        StringBuilder var2 = var1.append(this.f, r2);
        StringBuilder var3 = var1.append(", programSplicePlaybackPositionUs= ");
        String var4 = a0.b(var1, this.g, r2, " }");
        return var4;
    }
}
