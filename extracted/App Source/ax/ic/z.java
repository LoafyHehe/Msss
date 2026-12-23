// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ic.z (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ic;

import ax.bd.m0;
import ax.fd.j;
import ax.gc.e;
import com.google.android.gms.common.api.Status;

public final class z implements e$a {

    public final e a;
    public final j b;

    public z(e p0, j p1, m0 p2) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        return;
    }

    public final void a(Status p0) {
        if (p0.q > 0) {
            // jump to target [offset 100]
        }
        k.i("Result has already been consumed.", this.a.g);
        boolean var5 = this.a.b.await(0L, r4, TimeUnit.MILLISECONDS);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 13]
        }
        this.a.c(Status.q0);
        this.a.c(Status.o0);
        boolean var11 = this.a.d();
        k.i("Result is not ready.", var11);
        k.i("Result has already been consumed.", this.a.g);
        boolean var14 = this.a.d();
        k.i("Result is not ready.", var14);
        this.a.e = 0;
        this.a.g = 1;
        Object var18 = this.a.d.getAndSet(0);
        if (var18 != null && var18 != 0) {
            // jump to target [offset 13]
        }
        k.g(this.a.e);
        this.b.a.o(0);
        return;
        throw 0;
        throw this.b.a;
        if (this.b.a.Y == null || this.b.a.Y == 0) {
            // jump to target [offset 8]
        }
        new b(this.b.a);
        new b(this.b.a);
        this.b.a.n(new b(this.b.a));
        return;
    }
}
