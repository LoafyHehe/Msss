// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.h4.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.h4;

import ax.nf.n0;
import ax.nf.x;
import java.util.List;

final class f implements j {

    private static final n0 Y;
    private final long[] X;
    private final x q;

    static {
        n0 var1 = n0.c();
        new Object();
        n0 var3 = var1.d(new Object());
        f.Y = var3;
        return;
    }

    public f(List p0) {
        new Object();
        int var2 = p0.size();
        if (var2 != 1) {
            // jump to target [offset 57]
        }
        Object var6 = a0.h(p0);
        long var7 = f.e(var6.b, r7);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 15]
        }
        x var11 = x.A(var6.a);
        new Object().q = var11;
        array[idx] = var7;
        new Object().X = new long[1];
        return;
        x var16 = x.z();
        x var17 = x.B(var6.a, var16);
        new Object().q = var17;
        array[idx] = var7;
        array[idx] = new long[1].c;
        new Object().X = new long[2];
        return;
        int var23 = new long[2].size();
        new Object().X = new long[var23];
        Arrays.fill(new long[var23], 9223372036854775807L, var7);
        new ArrayList();
        x var27 = x.I(f.Y, new long[2]);
        int var28 = var27.size();
        if (0 >= var28) {
            // jump to target [offset 104]
        }
        Object var32 = var27.get(0);
        long var33 = f.e(var32.b, r7);
        if (0 == null || 0 == 0) {
            // jump to target [offset 52]
        }
        if (new Object().X >= 0) {
            // jump to target [offset 3]
        }
        if (new Object().X != null && new Object().X != 0) {
            // jump to target [offset 20]
        }
        Object var43 = new ArrayList().get(r11);
        boolean var44 = var43.isEmpty();
        if (var44 == null || var44 == 0) {
            // jump to target [offset 8]
        }
        Object var48 = new ArrayList().set(r11, var32.a);
        s.h("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
        array[idx] = var32.a;
        Object var51 = new ArrayList().set(r11, var32.a);
        array[idx] = var32.a;
        boolean var53 = new ArrayList().add(var32.a);
        if (r7 == null || r7 == 0) {
            // jump to target [offset 16]
        }
        array[idx] = var32.c;
        x var58 = x.z();
        boolean var59 = new ArrayList().add(var58);
        x var60 = x.t(new ArrayList());
        new Object().q = var60;
        return;
    }

    public static Comparable a(d p0) {
        Comparable var1 = f.d(p0);
        return var1;
    }

    private static Comparable d(d p0) {
        long var1 = f.e(p0.b, r1);
        Long var2 = Long.valueOf(var1, r1);
        return var2;
    }

    private static long e(long p0) {
        if (r2 != null && r2 != 0) {
            // jump to target [offset 4]
        }
        return 0L;
    }

    public x b(long p0) {
        int var1 = l0.h(this.X, p0, r5, 1, 0);
        if (var1 != -1) {
            // jump to target [offset 7]
        }
        x var5 = x.z();
        return var5;
        Object var7 = this.q.get(var5);
        return var7;
    }

    public int c(long p0) {
        int var1 = l0.d(this.X, p0, r4, 0, 0);
        int var2 = this.q.size();
        if (var1 >= var2) {
            // jump to target [offset 3]
        }
        return var1;
        return -1;
    }

    public long f(int p0) {
        int var1 = this.q.size();
        if (p0 >= var1) {
            // jump to target [offset 4]
        }
        a.a(0);
        return this.X[idx];
    }

    public List g(long p0) {
        x var1 = this.b(p0, r2);
        return var1;
    }

    public int h() {
        int var1 = this.q.size();
        return var1;
    }
}
