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
        super();
        this.X = p0;
        this.Y = p1;
        return;
    }

    public n3(Object p0, Object p1, byte p2) {
        this.q = p2;
        this.X = p1;
        this.Y = p0;
        super();
        return;
    }

    public final void run() {
        switch (this.q) { /* cases omitted */ }
        Object var1 = this.Y.call();
        this.X.o(var1);
        RuntimeException var4 = new RuntimeException(var2);
        this.X.n(var4);
        this.X.n(var3);
        return;
        Object var5 = this.Y.X.c(this.X);
        if (var5 == null) {
            NullPointerException var6 = new NullPointerException("Continuation returned null");
            this.Y.e(var6);
        } else {
            c0 var7 = var5.e(k.b, this.Y);
            c0 var8 = var5.d(k.b, this.Y);
            var5.a(k.b, this.Y);
            k.b.n(var9);
            Throwable var11 = var10.getCause();
            if ((var11 instanceof Exception)) {
                Throwable var12 = var10.getCause();
                k.b.n(var12);
            } else {
                k.b.n(var10);
            }
        }
        return;
        d3.k(this.Y.e.r0);
        if (this.Y.e.H0 != null) {
            boolean var13 = this.Y.e.H0.booleanValue();
            if (var13) {
            } else {
            }
        }
        this.Y.e.r0.W(this.X, false);
        return;
        if (this.Y.Z == null) {
            d3.m(this.Y.q.o0);
            this.Y.q.o0.o0.a("Discarding data. Failed to send app launch");
        } else {
            boolean var14 = this.Y.q.Z.s(null, a1.d1);
            if (var14) {
                this.Y.A(this.Y.Z, null, this.X);
            } else {
                this.Y.Z.c1(this.X);
                o1 var16 = this.Y.q.n();
                boolean var17 = var16.n();
                boolean var18 = this.Y.q.Z.s(null, a1.d1);
                this.Y.A(this.Y.Z, null, this.X);
                this.Y.v();
            }
            d3.m(this.Y.q.o0);
            this.Y.q.o0.o0.b(var15, "Failed to send app launch to the service");
        }
        return;
        this.Y.e.A();
        z2 var19 = this.Y.e.c();
        var19.i();
        this.Y.e.l0();
        k.d(this.X.q);
        d2 var20 = this.Y.e.b0(this.X);
        return;
    }
}
