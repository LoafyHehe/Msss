// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.f1$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import ax.p2.g;
import ax.s2.p;

final class f1$b implements b1 {

    private int a;
    private boolean b;
    final f1 c;

    private f1$b(f1 p0) {
        this.c = p0;
        super();
        return;
    }

    public f1$b(f1 p0, f1$a p1) {
        this(p0);
        return;
    }

    private void d() {
        if (!this.b) {
            l0$a var1 = f1.g(this.c);
            int var2 = z.k(this.c.s0.o);
            var1.j(var2, this.c.s0, 0, null, 0L, r7);
            this.b = true;
        }
        return;
    }

    public void a() {
        if (!this.c.t0) {
            this.c.r0.j();
        }
        return;
    }

    public int b(long p0) {
        this.d();
        if (r2 > 0) {
            if (this.a != 2) {
                this.a = 2;
                return 1;
            }
        }
        return 0;
    }

    public int c(p p0, g p1, int p2) {
        this.d();
        if (this.c.u0) {
            if (this.c.v0 == null) {
                this.a = 2;
            }
        }
        if (this.a == 2) {
            p1.i(4);
            return -4;
        }
        if ((r5 & p2) == 0) {
            if (this.a == 0) {
            } else {
                if (!this.c.u0) {
                    return -3;
                }
                Object var1 = a.e(this.c.v0);
                p1.i(1);
                p1.o0 = 0L;
                if ((this.c.v0 & p2) == 0) {
                    p1.u(this.c.w0);
                    ByteBuffer var2 = p1.Z.put(this.c.v0, 0, this.c.w0);
                }
                if ((p1.Z & p2) == 0) {
                    this.a = 2;
                }
                return -4;
            }
        }
        p0.b = this.c.s0;
        this.a = 1;
        return -5;
    }

    public void e() {
        if (this.a == 2) {
            this.a = 1;
        }
        return;
    }

    public boolean isReady() {
        return this.c.u0;
    }
}
