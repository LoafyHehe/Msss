// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.u$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import ax.p2.g;
import ax.s2.p;

final class u$b implements b1 {

    private int a;
    final u b;

    public u$b(u p0) {
        this.b = p0;
        super();
        this.a = 0;
        return;
    }

    public void a() {
        AtomicReference var1 = u.g(this.b);
        Object var2 = var1.get();
        if (var2 == null) {
            return;
        }
        y5.p(var2);
        return;
    }

    public int b(long p0) {
        return 0;
    }

    public int c(p p0, g p1, int p2) {
        if (this.a == 2) {
            p1.i(4);
            return -4;
        }
        if ((r3 & p2) == 0) {
            if (this.a == 0) {
            } else {
                AtomicBoolean var1 = u.f(this.b);
                boolean var2 = var1.get();
                if (!var2) {
                    return -3;
                }
                byte[] var3 = u.j(this.b);
                p1.i(1);
                p1.o0 = 0L;
                if ((this.a & p2) == 0) {
                    p1.u(var3.length);
                    byte[] var4 = u.j(this.b);
                    ByteBuffer var5 = p1.Z.put(var4, 0, var3.length);
                }
                if ((var3.length & p2) == 0) {
                    this.a = 2;
                }
                return -4;
            }
        }
        n1 var6 = u.h(this.b);
        k0 var7 = var6.c(0);
        s var8 = var7.b(0);
        p0.b = var8;
        this.a = 1;
        return -5;
    }

    public void d() {
        if (this.a == 2) {
            this.a = 1;
        }
        return;
    }

    public boolean isReady() {
        AtomicBoolean var1 = u.f(this.b);
        boolean var2 = var1.get();
        return var2;
    }
}
