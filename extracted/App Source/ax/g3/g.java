// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g3.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g3;

public final class g implements b {

    private final boolean a;
    private final int b;
    private final byte[] c;
    private int d;
    private int e;
    private int f;
    private a[] g;

    public g(boolean p0, int p1) {
        new g(p0, p1, 0);
        return;
    }

    public g(boolean p0, int p1, int p2) {
        new Object();
        if (p1 <= 0) {
            // jump to target [offset 4]
        }
        a.a(0);
        if (p2 < 0) {
            // jump to target [offset 3]
        }
        a.a(0);
        new Object().a = p0;
        new Object().b = p1;
        new Object().f = p2;
        new Object().g = new a[p0];
        if (p2 <= 0) {
            // jump to target [offset 27]
        }
        new Object().c = new byte[new a[p0]];
        if (0 >= p2) {
            // jump to target [offset 18]
        }
        new a(new Object().c, new byte[new a[p0]]);
        array[idx] = new a(new Object().c, new byte[new a[p0]]);
        return;
        new Object().c = 0;
        return;
    }

    public a a() {
        this.e = this.e;
        if (this.f <= 0) {
            // jump to target [offset 26]
        }
        this.f = this.f;
        Object var6 = a.e(this.g[idx]);
        array[idx] = 0;
        new a(new byte[this.b], 0);
        if (this.e <= 0) {
            // jump to target [offset 13]
        }
        Object[] var12 = Arrays.copyOf(this.g, this.e);
        this.g = var12;
        return new a(new byte[this.b], 0);
        throw new a(new byte[this.b], 0);
    }

    public void b() {
        int var1 = l0.k(this.d, this.b);
        int var2 = Math.max(0, var1);
        if (var2 < this.f) {
            // jump to target [offset 4]
        }
        return;
        if (this.c == null || this.c == 0) {
            // jump to target [offset 69]
        }
        if (0 > this.f) {
            // jump to target [offset 55]
        }
        Object var13 = a.e(this.g[idx]);
        if (var13.a != this.c) {
            // jump to target [offset 5]
        }
        Object var17 = a.e(this.g[idx]);
        if (var17.a == this.c) {
            // jump to target [offset 5]
        }
        array[idx] = var17;
        array[idx] = var13;
        int var23 = Math.max(var2, this.c);
        if (var23 < this.f) {
            // jump to target [offset 4]
        }
        return;
        Arrays.fill(this.g, var23, this.f, 0);
        this.f = var23;
        return;
        throw var23;
    }

    public void c(a p0) {
        this.f = r2;
        array[idx] = p0;
        this.e = this.e;
        this.notifyAll();
        return;
        throw this.e;
    }

    public void d(b$a p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 29]
        }
        this.f = r2;
        a var5 = p0.a();
        array[idx] = var5;
        this.e = this.e;
        b$a var8 = p0.next();
        this.notifyAll();
        return;
        throw var8;
    }

    public int e() {
        return this.b;
    }

    public int f() {
        return this.e;
        throw this.e;
    }

    public void g() {
        if (this.a == null || this.a == 0) {
            // jump to target [offset 9]
        }
        this.h(0);
        return;
        throw 0;
    }

    public void h(int p0) {
        if (p0 >= this.d) {
            // jump to target [offset 4]
        }
        this.d = p0;
        if (0 == null || 0 == 0) {
            // jump to target [offset 8]
        }
        this.b();
        return;
        throw p0;
    }
}
