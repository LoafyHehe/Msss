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
        new Object();
        return;
    }

    public f1$b(f1 p0, f1$a p1) {
        new f1$b(p0);
        return;
    }

    private void d() {
        if (this.b != null && this.b != 0) {
            // jump to target [offset 32]
        }
        l0$a var4 = f1.g(this.c);
        int var5 = z.k(this.c.s0.o);
        var4.j(var5, this.c.s0, 0, 0, 0L, r7);
        this.b = 1;
        return;
    }

    public void a() {
        if (this.c.t0 != null && this.c.t0 != 0) {
            // jump to target [offset 7]
        }
        this.c.r0.j();
        return;
    }

    public int b(long p0) {
        this.d();
        if (r2 <= 0) {
            // jump to target [offset 11]
        }
        if (this.a == 2) {
            // jump to target [offset 6]
        }
        this.a = 2;
        return 1;
        return 0;
    }

    public int c(p p0, g p1, int p2) {
        this.d();
        if (this.c.u0 == null || this.c.u0 == 0) {
            // jump to target [offset 8]
        }
        if (this.c.v0 != null && this.c.v0 != 0) {
            // jump to target [offset 4]
        }
        this.a = 2;
        if (this.a != 2) {
            // jump to target [offset 7]
        }
        p1.i(4);
        return -4;
        if (r5 != null && r5 != 0) {
            // jump to target [offset 51]
        }
        if (this.a != null && this.a != 0) {
            // jump to target [offset 3]
        }
        if (this.c.u0 != null && this.c.u0 != 0) {
            // jump to target [offset 4]
        }
        return -3;
        Object var24 = a.e(this.c.v0);
        p1.i(1);
        p1.o0 = 0L;
        if (this.c.v0 != null && this.c.v0 != 0) {
            // jump to target [offset 21]
        }
        p1.u(this.c.w0);
        ByteBuffer var31 = p1.Z.put(this.c.v0, 0, this.c.w0);
        if (p1.Z != null && p1.Z != 0) {
            // jump to target [offset 4]
        }
        this.a = 2;
        return -4;
        p1.Z.b = this.c.v0.s0;
        this.a = 1;
        return -5;
    }

    public void e() {
        if (this.a != 2) {
            // jump to target [offset 5]
        }
        this.a = 1;
        return;
    }

    public boolean isReady() {
        return this.c.u0;
    }
}
