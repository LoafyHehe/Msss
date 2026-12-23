// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a4.f$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a4;

import ax.m2.a0;
import java.util.List;

public final class f$c {

    public final long a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final long e;
    public final List f;
    public final boolean g;
    public final long h;
    public final int i;
    public final int j;
    public final int k;

    private f$c(long p0, boolean p1, boolean p2, boolean p3, List p4, long p5, boolean p6, long p7, int p8, int p9, int p10) {
        super();
        this.a = p0;
        this.b = p1;
        this.c = p2;
        this.d = p3;
        List var1 = DesugarCollections.unmodifiableList(p4);
        this.f = var1;
        this.e = p5;
        this.g = p6;
        this.h = p7;
        this.i = p8;
        this.j = p9;
        this.k = p10;
        return;
    }

    public static f$c a(a0 p0) {
        f$c var1 = f$c.b(p0);
        return var1;
    }

    private static f$c b(a0 p0) {
        long var1 = p0.O();
        int var2 = p0.M();
        if ((var2 & var2) != 0) {
        } else {
            continue;
        }
        ArrayList var3 = new ArrayList();
        if (1 == 0) {
            int var4 = p0.M();
            if ((r9 & var4) != 0) {
            } else {
            }
            if ((r10 & var4) != 0) {
            } else {
            }
            if ((var4 & 32) != 0) {
            } else {
            }
            if (0 != 0) {
                long var5 = p0.O();
            } else {
            }
            if (0 == 0) {
                int var6 = p0.M();
                ArrayList var7 = new ArrayList(var6);
                if (0 < var6) {
                    int var8 = p0.M();
                    long var9 = p0.O();
                    f$b var10 = new f$b(var8, var9, var6, 0);
                    boolean var11 = var7.add(var10);
                    continue;
                }
            }
            if (0 != 0) {
                int var12 = p0.M();
                if (var12 != 0) {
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
        f$c var17 = new f$c(var1, r2, true, false, null, var3, -9223372036854775807L, r8, 0, -9223372036854775807L, r11, 0, 0, 0);
        return var17;
    }
}
