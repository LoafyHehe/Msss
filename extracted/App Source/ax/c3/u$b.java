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
        new Object();
        new Object().a = 0;
        return;
    }

    public void a() {
        AtomicReference var1 = u.g(this.b);
        Object var2 = var1.get();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 3]
        }
        return;
        y5.p(var2);
        return;
    }

    public int b(long p0) {
        return 0;
    }

    public int c(p p0, g p1, int p2) {
        if (this.a != 2) {
            // jump to target [offset 7]
        }
        p1.i(4);
        return -4;
        if (r3 != null && r3 != 0) {
            // jump to target [offset 58]
        }
        if (this.a != null && this.a != 0) {
            // jump to target [offset 3]
        }
        AtomicBoolean var12 = u.f(this.b);
        boolean var13 = var12.get();
        if (var13 != null && var13 != 0) {
            // jump to target [offset 4]
        }
        return -3;
        byte[] var18 = u.j(this.b);
        p1.i(1);
        p1.o0 = 0L;
        if (this.a != null && this.a != 0) {
            // jump to target [offset 16]
        }
        p1.u(var18);
        byte[] var25 = u.j(this.b);
        ByteBuffer var26 = p1.Z.put(var25, 0, var18);
        if (var18 != null && var18 != 0) {
            // jump to target [offset 4]
        }
        this.a = 2;
        return -4;
        n1 var32 = u.h(this.b);
        k0 var33 = var32.c(0);
        s var34 = var33.b(0);
        var18.b = var34;
        this.a = 1;
        return -5;
    }

    public void d() {
        if (this.a != 2) {
            // jump to target [offset 5]
        }
        this.a = 1;
        return;
    }

    public boolean isReady() {
        AtomicBoolean var1 = u.f(this.b);
        boolean var2 = var1.get();
        return var2;
    }
}
