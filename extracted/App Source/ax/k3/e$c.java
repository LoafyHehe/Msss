// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k3.e$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k3;

public class e$c {

    private final long a;
    private final long b;
    private final long c;
    private long d;
    private long e;
    private long f;
    private long g;
    private long h;

    public e$c(long p0, long p1, long p2, long p3, long p4, long p5, long p6) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new Object().d = p2;
        new Object().e = p3;
        new Object().f = p4;
        new Object().g = p5;
        new Object().c = p6;
        long var9 = e$c.h(p1, r4, p2, r6, p3, r8, p4, r10, p5, r12, p6, r14);
        new Object().h = var9;
        return;
    }

    public static long a(e$c p0) {
        long var1 = p0.l();
        return var1;
    }

    public static long b(e$c p0) {
        long var1 = p0.j();
        return var1;
    }

    public static long c(e$c p0) {
        long var1 = p0.i();
        return var1;
    }

    public static long d(e$c p0) {
        long var1 = p0.k();
        return var1;
    }

    public static long e(e$c p0) {
        long var1 = p0.m();
        return var1;
    }

    public static void f(e$c p0, long p1, long p2) {
        p0.o(p1, r2, p2, r4);
        return;
    }

    public static void g(e$c p0, long p1, long p2) {
        p0.p(p1, r2, p2, r4);
        return;
    }

    public static long h(long p0, long p1, long p2, long p3, long p4, long p5) {
        if (r4 >= 0) {
            // jump to target [offset 40]
        }
        if (r4 < 0) {
            // jump to target [offset 3]
        }
        long var7 = l0.q(r2, r8, p3, r10, 1L, r12);
        return var7;
        return p3;
    }

    private long i() {
        return this.g;
    }

    private long j() {
        return this.f;
    }

    private long k() {
        return this.h;
    }

    private long l() {
        return this.a;
    }

    private long m() {
        return this.b;
    }

    private void n() {
        long var1 = e$c.h(this.b, r1, this.d, r3, this.e, r5, this.f, r7, this.g, r9, this.c, r11);
        this.h = var1;
        return;
    }

    private void o(long p0, long p1) {
        this.e = p0;
        this.g = p1;
        this.n();
        return;
    }

    private void p(long p0, long p1) {
        this.d = p0;
        this.f = p1;
        this.n();
        return;
    }
}
