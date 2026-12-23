// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g3.m (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g3;

import ax.h3.d;
import java.io.IOException;

public final class m {

    public static final m$c d;
    public static final m$c e;
    public static final m$c f;
    public static final m$c g;
    private final d a;
    private m$d b;
    private IOException c;

    static {
        m$c var1 = m.g(0, -9223372036854775807L, r2);
        m.d = var1;
        m$c var3 = m.g(1, -9223372036854775807L, r2);
        m.e = var3;
        new m$c(2, -9223372036854775807L, r2, 0);
        m.f = new m$c(2, -9223372036854775807L, r2, 0);
        new m$c(3, -9223372036854775807L, r2, 0);
        m.g = new m$c(3, -9223372036854775807L, r2, 0);
        return;
    }

    public m(d p0) {
        new Object();
        new Object().a = p0;
        return;
    }

    public m(String p0) {
        new StringBuilder("ExoPlayer:Loader:");
        StringBuilder var2 = new StringBuilder("ExoPlayer:Loader:").append(p0);
        String var3 = new StringBuilder("ExoPlayer:Loader:").toString();
        ExecutorService var4 = l0.d1(var3);
        new Object();
        d var6 = b.a(var4, new Object());
        new m(var6);
        return;
    }

    public static m$d a(m p0) {
        return p0.b;
    }

    public static m$d b(m p0, m$d p1) {
        p0.b = p1;
        return p1;
    }

    public static IOException c(m p0, IOException p1) {
        p0.c = p1;
        return p1;
    }

    public static d d(m p0) {
        return p0.a;
    }

    public static m$c g(boolean p0, long p1) {
        new m$c(p0, p1, r4, 0);
        return new m$c(p0, p1, r4, 0);
    }

    public void e() {
        Object var1 = a.i(this.b);
        var1.a(0);
        return;
    }

    public void f() {
        this.c = 0;
        return;
    }

    public boolean h() {
        if (this.c == null || this.c == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean i() {
        if (this.b == null || this.b == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void j() {
        this.k(-2147483648);
        return;
    }

    public void k(int p0) {
        if (this.c != null && this.c != 0) {
            // jump to target [offset 16]
        }
        if (this.b == null || this.b == 0) {
            // jump to target [offset 11]
        }
        if (p0 != -2147483648) {
            // jump to target [offset 4]
        }
        this.b.e(this.b.q);
        return;
        throw this.b;
    }

    public void l() {
        this.m(0);
        return;
    }

    public void m(m$f p0) {
        if (this.b == null || this.b == 0) {
            // jump to target [offset 6]
        }
        this.b.a(1);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 12]
        }
        new m$g(p0);
        this.a.execute(new m$g(p0));
        this.a.c();
        return;
    }

    public long n(m$e p0, m$b p1, int p2) {
        Looper var1 = Looper.myLooper();
        Object var2 = a.i(var1);
        this.c = 0;
        long var4 = SystemClock.elapsedRealtime();
        new m$d(this, var2, p0, p1, p2, var4, r8);
        new m$d(this, var2, p0, p1, p2, var4, r8).f(0L, p1);
        return var4;
    }
}
