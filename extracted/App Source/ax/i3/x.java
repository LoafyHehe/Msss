// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i3.x (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i3;

import android.util.Range;

class x {

    private long a;
    private long b;
    private double c;
    private Range d;

    public x(float p0) {
        new Object();
        if (0 <= 0) {
            // jump to target [offset 4]
        }
        a.a(0);
        Double var6 = Double.valueOf(0L, r2);
        Double var7 = Double.valueOf(4607182418800017408L, r3);
        new Range(var6, var7);
        new Object().d = new Range(var6, var7);
        Comparable var10 = new Range(var6, var7).getUpper();
        double var11 = var10.doubleValue();
        new Object().c = var11;
        new Object().a = -9223372036854775807L;
        new Object().b = -9223372036854775807L;
        return;
    }

    private double a(long p0, long p1) {
        if (r4 == null || r4 == 0) {
            // jump to target [offset 18]
        }
        if (r6 == null || r6 == 0) {
            // jump to target [offset 12]
        }
        if (-9223372036854775807L == null || -9223372036854775807L == 0) {
            // jump to target [offset 8]
        }
        return p1;
        Comparable var11 = this.d.getUpper();
        double var12 = var11.doubleValue();
        return var12;
    }

    private void f(double p0) {
        this.c = p0;
        return;
    }

    public void b(long p0, long p1) {
        if (r4 == null || r4 == 0) {
            // jump to target [offset 4]
        }
        a.a(0);
        if (0 == null || 0 == 0) {
            // jump to target [offset 3]
        }
        a.a(1);
        double var9 = this.a(p0, r7, p1, r9);
        Double var10 = Double.valueOf(var9, 1);
        Comparable var11 = this.d.clamp(var10);
        double var12 = var11.doubleValue();
        this.f(var12, 1);
        this.a = p0;
        this.b = p1;
        return;
    }

    public long c(long p0) {
        if (r4 != null && r4 != 0) {
            // jump to target [offset 3]
        }
        return -9223372036854775807L;
        return p0;
    }

    public void d() {
        Comparable var1 = this.d.getUpper();
        double var2 = var1.doubleValue();
        this.c = var2;
        this.a = -9223372036854775807L;
        this.b = -9223372036854775807L;
        return;
    }

    public void e(float p0) {
        if (0 <= 0) {
            // jump to target [offset 4]
        }
        a.a(0);
        Double var5 = Double.valueOf(0L, r2);
        Double var6 = Double.valueOf(4607182418800017408L, r3);
        new Range(var5, var6);
        this.d = new Range(var5, var6);
        this.d();
        return;
    }
}
