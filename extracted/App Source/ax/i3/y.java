// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i3.y (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i3;

import android.content.Context;
import android.view.Display;
import android.view.Surface;

public final class y {

    private final i a;
    private final y$b b;
    private final y$c c;
    private boolean d;
    private Surface e;
    private float f;
    private float g;
    private float h;
    private float i;
    private int j;
    private long k;
    private long l;
    private long m;
    private long n;
    private long o;
    private long p;
    private long q;

    public y(Context p0) {
        new Object();
        new i();
        new Object().a = new i();
        y$b var4 = new Object().f(p0);
        new Object().b = var4;
        if (var4 == null || var4 == 0) {
            // jump to target [offset 7]
        }
        y$c var9 = y$c.d();
        new Object().c = 0;
        new Object().k = -9223372036854775807L;
        new Object().l = -9223372036854775807L;
        new Object().f = -1082130432;
        new Object().i = 1065353216;
        new Object().j = 0;
        return;
    }

    public static void a(y p0, Display p1) {
        p0.p(p1);
        return;
    }

    private static boolean c(long p0, long p1) {
        long var1 = Math.abs(p0, r2);
        if (r0 > 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private void d() {
        if (Build$VERSION.SDK_INT < 30) {
            // jump to target [offset 25]
        }
        if (this.e == null || this.e == 0) {
            // jump to target [offset 21]
        }
        if (this.j == -2147483648) {
            // jump to target [offset 15]
        }
        if (this.h != null && this.h != 0) {
            // jump to target [offset 3]
        }
        this.h = 0;
        y$a.a(this.e, 0);
        return;
    }

    private static long e(long p0, long p1, long p2) {
        if (p1 > 0) {
            // jump to target [offset 5]
        }
        if (r2 >= 0) {
            // jump to target [offset 3]
        }
        return p2;
        return r0;
    }

    private y$b f(Context p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        Object var5 = p0.getSystemService("display");
        if (var5 == null || var5 == 0) {
            // jump to target [offset 7]
        }
        new y$b(this, var5);
        return new y$b(this, var5);
    }

    private void n() {
        this.m = 0L;
        this.p = -1L;
        this.n = -1L;
        return;
    }

    private void p(Display p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 26]
        }
        float var4 = p0.getRefreshRate();
        this.k = r0;
        this.l = r0;
        return;
        s.h("VideoFrameReleaseHelper", "Unable to query display refresh rate");
        this.k = -9223372036854775807L;
        this.l = -9223372036854775807L;
        return;
    }

    private void q() {
        if (Build$VERSION.SDK_INT < 30) {
            // jump to target [offset 101]
        }
        if (this.e != null && this.e != 0) {
            // jump to target [offset 3]
        }
        boolean var7 = this.a.e();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 9]
        }
        float var11 = this.a.b();
        if (r3 != null && r3 != 0) {
            // jump to target [offset 3]
        }
        if (r4 == null || r4 == 0) {
            // jump to target [offset 49]
        }
        if (this.g == null || this.g == 0) {
            // jump to target [offset 45]
        }
        boolean var21 = this.a.e();
        if (var21 == null || var21 == 0) {
            // jump to target [offset 21]
        }
        long var25 = this.a.d();
        if (r5 < 0) {
            // jump to target [offset 6]
        }
        float var29 = Math.abs(this.g);
        if (1065353216 < 0) {
            // jump to target [offset 3]
        }
        return;
        if (r4 == null || r4 == 0) {
            // jump to target [offset 3]
        }
        int var37 = this.a.c();
        if (var37 < 1065353216) {
            // jump to target [offset 8]
        }
        this.g = this.f;
        this.r(0);
        return;
    }

    private void r(boolean p0) {
        if (Build$VERSION.SDK_INT < 30) {
            // jump to target [offset 45]
        }
        if (this.e == null || this.e == 0) {
            // jump to target [offset 41]
        }
        if (this.j != -2147483648) {
            // jump to target [offset 3]
        }
        if (this.d == null || this.d == 0) {
            // jump to target [offset 15]
        }
        if (-1082130432 == null || -1082130432 == 0) {
            // jump to target [offset 7]
        }
        if (p0 != null && p0 != 0) {
            // jump to target [offset 9]
        }
        if (this.h != null && this.h != 0) {
            // jump to target [offset 3]
        }
        this.h = 0;
        y$a.a(this.e, 0);
        return;
    }

    public long b(long p0) {
        if (r4 == null || r4 == 0) {
            // jump to target [offset 42]
        }
        boolean var4 = this.a.e();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 34]
        }
        long var8 = this.a.a();
        boolean var9 = y.c(p0, r12, this.q, r3);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 4]
        }
        this.n();
        this.n = this.m;
        this.o = p0;
        if (this.c == null || this.c == 0) {
            // jump to target [offset 31]
        }
        if (r12 != null && r12 != 0) {
            // jump to target [offset 3]
        }
        if (this.c != null && this.c != 0) {
            // jump to target [offset 3]
        }
        long var25 = y.e(p0, r5, this.c.q, r7, this.k, r9);
        return var25;
        return p0;
    }

    public void g(float p0) {
        this.f = p0;
        this.a.g();
        this.q();
        return;
    }

    public void h(long p0) {
        if (r4 == null || r4 == 0) {
            // jump to target [offset 8]
        }
        this.p = this.n;
        this.q = this.o;
        this.m = this.m;
        this.a.f(p0, r7);
        this.q();
        return;
    }

    public void i(float p0) {
        this.i = p0;
        this.n();
        this.r(0);
        return;
    }

    public void j() {
        this.n();
        return;
    }

    public void k() {
        this.d = 1;
        this.n();
        if (this.b == null || this.b == 0) {
            // jump to target [offset 18]
        }
        Object var6 = a.e(this.c);
        var6.a();
        this.b.b();
        this.r(0);
        return;
    }

    public void l() {
        this.d = 0;
        if (this.b == null || this.b == 0) {
            // jump to target [offset 16]
        }
        this.b.c();
        Object var6 = a.e(this.c);
        var6.e();
        this.d();
        return;
    }

    public void m(Surface p0) {
        if (this.e != p0) {
            // jump to target [offset 3]
        }
        return;
        this.d();
        this.e = p0;
        this.r(1);
        return;
    }

    public void o(int p0) {
        if (this.j != p0) {
            // jump to target [offset 3]
        }
        return;
        this.j = p0;
        this.r(1);
        return;
    }
}
