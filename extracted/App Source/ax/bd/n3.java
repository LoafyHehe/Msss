// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.n3 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import ax.fd.c0;
import java.util.concurrent.Callable;

public final class n3 implements Runnable {

    public final Object X;
    public final Object Y;
    public final byte q;

    public n3(c0 p0, Callable p1) {
        this.q = 4;
        new Object();
        new Object().X = p0;
        new Object().Y = p1;
        return;
    }

    public n3(Object p0, Object p1, byte p2) {
        this.q = p2;
        this.X = p1;
        this.Y = p0;
        new Object();
        return;
    }

    public final void run() {
        Object var1 = this.Y.call();
        this.X.o(var1);
        new RuntimeException(var1);
        this.X.n(new RuntimeException(var1));
        this.X.n(var1);
        return;
        Object var7 = this.Y.X.c(this.X);
        if (var7 != null && var7 != 0) {
            // jump to target [offset 13]
        }
        new NullPointerException("Continuation returned null");
        this.Y.e(new NullPointerException("Continuation returned null"));
        c0 var13 = "Continuation returned null".e(k.b, this.Y);
        c0 var14 = "Continuation returned null".d(k.b, this.Y);
        "Continuation returned null".a(k.b, this.Y);
        k.b.n(this.Y);
        Throwable var17 = this.Y.getCause();
        if ((var17 instanceof Exception) == null || (var17 instanceof Exception) == 0) {
            // jump to target [offset 12]
        }
        Throwable var21 = this.Y.getCause();
        k.b.n(var21);
        k.b.n(var21);
        return;
        d3.k(this.Y.e.r0);
        if (this.Y.e.H0 == null || this.Y.e.H0 == 0) {
            // jump to target [offset 12]
        }
        boolean var29 = this.Y.e.H0.booleanValue();
        if (var29 == null || var29 == 0) {
            // jump to target [offset 4]
        }
        this.Y.e.r0.W(this.X, 0);
        return;
        if (this.Y.Z != null && this.Y.Z != 0) {
            // jump to target [offset 15]
        }
        d3.m(this.Y.q.o0);
        this.Y.q.o0.o0.a("Discarding data. Failed to send app launch");
        boolean var40 = this.Y.q.Z.s(0, a1.d1);
        if (var40 == null || var40 == 0) {
            // jump to target [offset 8]
        }
        this.Y.q.o0.o0.A("Discarding data. Failed to send app launch", 0, this.X);
        "Discarding data. Failed to send app launch".c1(this.X);
        o1 var46 = this.Y.q.n();
        boolean var47 = var46.n();
        boolean var48 = this.Y.q.Z.s(0, a1.d1);
        this.Y.q.o0.o0.A("Discarding data. Failed to send app launch", 0, this.X);
        this.Y.q.o0.o0.v();
        d3.m(this.Y.q.o0);
        this.Y.q.o0.o0.b(this.Y.q.o0.o0, "Failed to send app launch to the service");
        return;
        this.Y.e.A();
        z2 var55 = this.Y.e.c();
        var55.i();
        this.Y.e.l0();
        k.d(this.X.q);
        d2 var59 = this.Y.e.b0(this.X);
        return;
    }
}
