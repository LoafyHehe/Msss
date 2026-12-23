// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.p1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import ax.j2.i0;
import ax.j2.v;
import ax.o2.y;

public abstract class p1 extends h {

    private static final Void l;
    protected final d0 k;

    public p1(d0 p0) {
        new h();
        new h().k = p0;
        return;
    }

    public final void A(y p0) {
        super.A(p0);
        this.T();
        return;
    }

    public d0$b E(Object p0, d0$b p1) {
        d0$b var1 = this.L(p0, p1);
        return var1;
    }

    public long F(Object p0, long p1, d0$b p2) {
        long var1 = this.N(p0, p1, r3, p2);
        return var1;
    }

    public int G(Object p0, int p1) {
        int var1 = this.P(p0, p1);
        return var1;
    }

    public void I(Object p0, d0 p1, i0 p2) {
        this.R(p0, p1, p2);
        return;
    }

    public d0$b K(d0$b p0) {
        return p0;
    }

    public final d0$b L(Void p0, d0$b p1) {
        d0$b var1 = this.K(p1);
        return var1;
    }

    public long M(long p0, d0$b p1) {
        return p0;
    }

    public final long N(Void p0, long p1, d0$b p2) {
        long var1 = this.M(p1, r3, p2);
        return var1;
    }

    public int O(int p0) {
        return p0;
    }

    public final int P(Void p0, int p1) {
        int var1 = this.O(p1);
        return var1;
    }

    public abstract void Q(i0 p0);

    public final void R(Void p0, d0 p1, i0 p2) {
        this.Q(p2);
        return;
    }

    public final void S() {
        this.J(p1.l, this.k);
        return;
    }

    public void T() {
        this.S();
        return;
    }

    public v f() {
        v var1 = this.k.f();
        return var1;
    }

    public boolean k() {
        boolean var1 = this.k.k();
        return var1;
    }

    public i0 n() {
        i0 var1 = this.k.n();
        return var1;
    }

    public void q(v p0) {
        this.k.q(p0);
        return;
    }
}
