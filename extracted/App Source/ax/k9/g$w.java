// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k9.g$w (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k9;

class g$w implements g$x {

    private byte[] a;
    private int b;
    private float[] c;
    private int d;

    public g$w() {
        new Object();
        new Object().b = 0;
        new Object().d = 0;
        new Object().a = new byte[8];
        new Object().c = new float[16];
        return;
    }

    private void f(byte p0) {
        if (this.b != r2) {
            // jump to target [offset 15]
        }
        System.arraycopy(this.a, 0, new byte[this.b], 0, r2);
        this.a = new byte[this.b];
        this.b = r2;
        array[idx] = p0;
        return;
    }

    private void g(int p0) {
        if (r1 >= this.d) {
            // jump to target [offset 14]
        }
        System.arraycopy(this.c, 0, new float[p0], 0, r1);
        this.c = new float[p0];
        return;
    }

    public void a(float p0, float p1, float p2, float p3) {
        this.f(3);
        this.g(4);
        this.d = r3;
        array[idx] = p0;
        this.d = p0;
        array[idx] = p1;
        this.d = p1;
        array[idx] = p2;
        this.d = this.d;
        array[idx] = p3;
        return;
    }

    public void b(float p0, float p1) {
        this.f(0);
        this.g(2);
        this.d = r3;
        array[idx] = p0;
        this.d = this.d;
        array[idx] = p1;
        return;
    }

    public void c(float p0, float p1, float p2, float p3, float p4, float p5) {
        this.f(2);
        this.g(6);
        this.d = r3;
        array[idx] = p0;
        this.d = p0;
        array[idx] = p1;
        this.d = p1;
        array[idx] = p2;
        this.d = p0;
        array[idx] = p3;
        this.d = p1;
        array[idx] = p4;
        this.d = this.d;
        array[idx] = p5;
        return;
    }

    public void close() {
        this.f(8);
        return;
    }

    public void d(float p0, float p1, float p2, boolean p3, boolean p4, float p5, float p6) {
        if (p3 == null || p3 == 0) {
            // jump to target [offset 4]
        }
        this.f(0);
        this.g(5);
        this.d = r1;
        array[idx] = p0;
        this.d = p0;
        array[idx] = p1;
        this.d = p1;
        array[idx] = p2;
        this.d = p0;
        array[idx] = p5;
        this.d = this.d;
        array[idx] = p6;
        return;
    }

    public void e(float p0, float p1) {
        this.f(1);
        this.g(2);
        this.d = r3;
        array[idx] = p0;
        this.d = this.d;
        array[idx] = p1;
        return;
    }

    public void h(g$x p0) {
        if (0 >= this.b) {
            // jump to target [offset 161]
        }
        if (this.a[idx] == null || this.a[idx] == 0) {
            // jump to target [offset 138]
        }
        if (this.a[idx] == 1) {
            // jump to target [offset 121]
        }
        if (this.a[idx] == 2) {
            // jump to target [offset 81]
        }
        if (this.a[idx] == 3) {
            // jump to target [offset 56]
        }
        if (this.a[idx] == 8) {
            // jump to target [offset 48]
        }
        if (8 == null || 8 == 0) {
            // jump to target [offset 4]
        }
        if (this.a[idx] == null || this.a[idx] == 0) {
            // jump to target [offset 4]
        }
        p0.d(this.c[idx], this.c[idx], this.c[idx], 0, 0, this.c[idx], this.c[idx]);
        p0.close();
        p0.a(this.c[idx], this.c[idx], this.c[idx], this.c[idx]);
        p0.c(this.c[idx], this.c[idx], this.c[idx], this.c[idx], this.c[idx], this.c[idx]);
        p0.e(this.c[idx], this.c[idx]);
        p0.b(this.c[idx], this.c[idx]);
        return;
    }

    public boolean i() {
        if (this.b != null && this.b != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }
}
