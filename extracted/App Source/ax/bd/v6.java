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
        new Object();
        new Object().Z = p0;
        new Object().X = p1;
        new Object().Y = p2;
        return;
    }

    public v6(k7 p0, AtomicReference p1, l9 p2) {
        this.q = 0;
        new Object();
        new Object().X = p1;
        new Object().Y = p2;
        Object var5 = Objects.requireNonNull(p0);
        new Object().Z = p0;
        return;
    }

    public final void run() {
        AlertController.b(this.Z.s, this.X, this.Y);
        return;
        d3.k(this.Z.q.n0);
        l4 var4 = this.Z.q.n0.p();
        boolean var5 = var4.i(k4.Y);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 53]
        }
        d3.m(this.Z.q.o0);
        this.Z.q.o0.t0.a("Analytics storage consent denied; will not get app instance id");
        d3.l(this.Z.q.v0);
        this.Z.q.v0.p0.set(0);
        d3.k(this.Z.q.n0);
        this.Z.q.n0.p0.b(0);
        this.X.set(0);
        this.X.notify();
        if (this.Z.q.n0.p0.Z != null && this.Z.q.n0.p0.Z != 0) {
            // jump to target [offset 15]
        }
        d3.m(this.Z.q.o0);
        this.Z.q.o0.o0.a("Failed to get app instance id");
        String var22 = this.Z.q.n0.p0.Z.f1(this.Y);
        this.X.set(var22);
        Object var24 = this.X.get();
        if (var24 == null || var24 == 0) {
            // jump to target [offset 26]
        }
        d3.l(this.Z.q.o0.o0.q.v0);
        this.Z.q.o0.o0.q.v0.p0.set(var24);
        d3.k("Failed to get app instance id".n0);
        "Failed to get app instance id".n0.p0.b(var24);
        this.Z.q.o0.o0.v();
        d3.m(this.Z.q.o0);
        this.Z.q.o0.o0.b(this.X, "Failed to get app instance id");
        this.X.notify();
        return;
        this.X.notify();
        throw this.X;
        throw this.X;
    }
}
