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
        super();
        this.c = -1;
        this.b = p0;
        this.a = p1;
        return;
    }

    private void a(int p0, int p1) {
        if (this.c == -1) {
        } else {
        }
        t0.c(false, "End has already been set.");
        this.c = p0;
        if (p0 > this.b) {
            this.f((this.b + 1), p0, true, p1);
            return;
        }
        if (p0 < this.b) {
            this.f(p0, (this.b - 1), true, p1);
        }
        return;
    }

    private void c(int p0, int p1) {
        if (p0 < this.c) {
            if (p0 < this.b) {
                this.f((this.b + 1), this.c, false, p1);
                this.f(p0, (this.b - 1), true, p1);
                return;
            }
            this.f((p0 + 1), this.c, false, p1);
            return;
        }
        if (p0 > this.c) {
            this.f((this.c + 1), p0, true, p1);
        }
        return;
    }

    private void d(int p0, int p1) {
        if (p0 > this.c) {
            if (p0 > this.b) {
                this.f(this.c, (this.b - 1), false, p1);
                this.f((this.b + 1), p0, true, p1);
                return;
            }
            this.f(this.c, (p0 - 1), false, p1);
            return;
        }
        if (p0 < this.c) {
            this.f(p0, (this.c - 1), true, p1);
        }
        return;
    }

    private void e(int p0, int p1) {
        if (this.c != -1) {
        } else {
        }
        t0.c(false, "End must already be set.");
        if (this.b != this.c) {
        }
        t0.c(true, "Beging and end point to same position.");
        if (this.c > this.b) {
            this.c(p0, p1);
        } else {
            if (this.c < this.b) {
                this.d(p0, p1);
            }
        }
        this.c = p0;
        return;
    }

    private void f(int p0, int p1, boolean p2, int p3) {
        this.a.a(p0, p1, p2, p3);
        return;
    }

    public void b(int p0, int p1) {
        if (p0 != -1) {
        } else {
        }
        t0.c(false, "Position cannot be NO_POSITION.");
        if (this.c != -1) {
            if (this.c == this.b) {
            } else {
                this.e(p0, p1);
                return;
            }
        }
        this.c = -1;
        this.a(p0, p1);
        return;
    }

    public String toString() {
        StringBuilder var1 = new StringBuilder("Range{begin=");
        var1.append(this.b);
        var1.append(", end=");
        String var2 = y5.l(var1, this.c, "}");
        return var2;
    }
}
