// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.v6 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.view.View;
import androidx.appcompat.app.AlertController;
import java.util.concurrent.atomic.AtomicReference;

public final class v6 implements Runnable {

    public final Object X;
    public final Object Y;
    public final Object Z;
    public final byte q;

    public v6(AlertController p0, View p1, View p2) {
        this.q = 1;
        super();
        this.Z = p0;
        this.X = p1;
        this.Y = p2;
        return;
    }

    public v6(k7 p0, AtomicReference p1, l9 p2) {
        this.q = 0;
        super();
        this.X = p1;
        this.Y = p2;
        Object var1 = Objects.requireNonNull(p0);
        this.Z = p0;
        return;
    }

    public final void run() {
        switch (this.q) { /* cases omitted */ }
        AlertController.b(this.Z.s, this.X, this.Y);
        return;
        d3.k(this.Z.q.n0);
        l4 var1 = this.Z.q.n0.p();
        boolean var2 = var1.i(k4.Y);
        if (!var2) {
            d3.m(this.Z.q.o0);
            this.Z.q.o0.t0.a("Analytics storage consent denied; will not get app instance id");
            d3.l(this.Z.q.v0);
            this.Z.q.v0.p0.set(null);
            d3.k(this.Z.q.n0);
            this.Z.q.n0.p0.b(null);
            this.X.set(null);
            this.X.notify();
        } else {
            if (this.Z.Z == null) {
                d3.m(this.Z.q.o0);
                this.Z.q.o0.o0.a("Failed to get app instance id");
                continue;
            }
            String var6 = this.Z.Z.f1(this.Y);
            this.X.set(var6);
            Object var7 = this.X.get();
            if (var7 != null) {
                d3.l(this.Z.q.v0);
                this.Z.q.v0.p0.set(var7);
                d3.k(this.Z.q.n0);
                this.Z.q.n0.p0.b(var7);
            }
            this.Z.v();
        }
        d3.m(this.Z.q.o0);
        this.Z.q.o0.o0.b(var5, "Failed to get app instance id");
        this.X.notify();
        return;
        this.X.notify();
        throw var4;
        throw var3;
    }
}
