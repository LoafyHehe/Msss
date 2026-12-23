// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c5.a0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c5;

final class a0 {

    private final a0$a a;
    private final int b;
    private int c;

    public a0(int p0, a0$a p1) {
        new Object();
        new Object().c = -1;
        new Object().b = p0;
        new Object().a = p1;
        return;
    }

    private void a(int p0, int p1) {
        if (this.c != -1) {
            // jump to target [offset 4]
        }
        t0.c(0, "End has already been set.");
        this.c = p0;
        if (p0 <= this.b) {
            // jump to target [offset 7]
        }
        this.f(this.b, p0, 1, p1);
        return;
        if (p0 >= this.b) {
            // jump to target [offset 6]
        }
        this.f(p0, this.b, 1, p1);
        return;
    }

    private void c(int p0, int p1) {
        if (p0 >= this.c) {
            // jump to target [offset 23]
        }
        if (p0 >= this.b) {
            // jump to target [offset 13]
        }
        this.f(this.b, this.c, 0, p1);
        this.f(p0, this.b, 1, p1);
        return;
        this.f(p0, this.b, 0, p1);
        return;
        if (p0 <= this.b) {
            // jump to target [offset 6]
        }
        this.f(this.b, p0, 1, p1);
        return;
    }

    private void d(int p0, int p1) {
        if (p0 <= this.c) {
            // jump to target [offset 23]
        }
        if (p0 <= this.b) {
            // jump to target [offset 13]
        }
        this.f(this.c, this.b, 0, p1);
        this.f(this.b, p0, 1, p1);
        return;
        this.f(this.b, p0, 0, p1);
        return;
        if (p0 >= this.b) {
            // jump to target [offset 6]
        }
        this.f(p0, this.b, 1, p1);
        return;
    }

    private void e(int p0, int p1) {
        if (this.c == -1) {
            // jump to target [offset 4]
        }
        t0.c(0, "End must already be set.");
        if (this.b == this.c) {
            // jump to target [offset 3]
        }
        t0.c(1, "Beging and end point to same position.");
        if (this.c <= this.b) {
            // jump to target [offset 6]
        }
        this.c(p0, p1);
        if (this.c >= this.b) {
            // jump to target [offset 5]
        }
        this.d(p0, p1);
        this.c = p0;
        return;
    }

    private void f(int p0, int p1, boolean p2, int p3) {
        this.a.a(p0, p1, p2, p3);
        return;
    }

    public void b(int p0, int p1) {
        if (p0 == -1) {
            // jump to target [offset 4]
        }
        t0.c(0, "Position cannot be NO_POSITION.");
        if (this.c == -1) {
            // jump to target [offset 11]
        }
        if (this.c != this.b) {
            // jump to target [offset 3]
        }
        this.e(p0, p1);
        return;
        this.c = -1;
        this.a(p0, p1);
        return;
    }

    public String toString() {
        new StringBuilder("Range{begin=");
        StringBuilder var2 = new StringBuilder("Range{begin=").append(this.b);
        StringBuilder var3 = new StringBuilder("Range{begin=").append(", end=");
        String var4 = y5.l(new StringBuilder("Range{begin="), this.c, "}");
        return var4;
    }
}
