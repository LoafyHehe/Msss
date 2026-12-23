// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e4.t (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e4;

import ax.k3.o;
import ax.m2.a0;

final class t {

    public c a;
    public long b;
    public long c;
    public long d;
    public int e;
    public int f;
    public long[] g;
    public int[] h;
    public int[] i;
    public long[] j;
    public boolean[] k;
    public boolean l;
    public boolean[] m;
    public s n;
    public final a0 o;
    public boolean p;
    public long q;
    public boolean r;

    public t() {
        new Object();
        new Object().g = new long[0];
        new Object().h = new int[0];
        new Object().i = new int[0];
        new Object().j = new long[0];
        new Object().k = new boolean[0];
        new Object().m = new boolean[0];
        new a0();
        new Object().o = new a0();
        return;
    }

    public void a(o p0) {
        byte[] var1 = this.o.f();
        int var2 = this.o.j();
        p0.readFully(var1, 0, var2);
        this.o.b0(0);
        this.p = 0;
        return;
    }

    public void b(a0 p0) {
        byte[] var1 = this.o.f();
        int var2 = this.o.j();
        p0.q(var1, 0, var2);
        this.o.b0(0);
        this.p = 0;
        return;
    }

    public long c(int p0) {
        return this.j[idx];
    }

    public void d(int p0) {
        this.o.X(p0);
        this.l = 1;
        this.p = 1;
        return;
    }

    public void e(int p0, int p1) {
        this.e = p0;
        this.f = p1;
        if (this.h >= p0) {
            // jump to target [offset 10]
        }
        this.g = new long[p0];
        this.h = new int[p0];
        if (this.i >= p1) {
            // jump to target [offset 22]
        }
        this.i = new int[p1];
        this.j = new long[p1];
        this.k = new boolean[p1];
        this.m = new boolean[p1];
        return;
    }

    public void f() {
        this.e = 0;
        this.q = 0L;
        this.r = 0;
        this.l = 0;
        this.p = 0;
        this.n = 0;
        return;
    }

    public boolean g(int p0) {
        if (this.l == null || this.l == 0) {
            // jump to target [offset 10]
        }
        if (this.m[idx] == null || this.m[idx] == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }
}
