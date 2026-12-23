// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.w5 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class w5 implements Runnable {

    public final z5 q;

    public w5(z5 p0) {
        super();
        this.q = p0;
        return;
    }

    public final void run() {
        this.q.i();
        d3.k(this.q.q.n0);
        boolean var1 = this.q.q.n0.C0.a();
        if (!var1) {
            long var2 = this.q.q.n0.D0.a();
            this.q.q.n0.D0.b((1L + var2), r8);
            if (this.q.q.n0.D0 >= 0) {
                d3.m(this.q.q.o0);
                this.q.q.o0.r0.a("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                this.q.q.n0.C0.b(true);
                return;
            }
            if (this.q.C0 == null) {
                e5 var3 = new e5(this.q, this.q.q, 0);
                this.q.C0 = var3;
            }
            var3.b(0L, this.q.q);
            return;
        }
        d3.m(this.q.q.o0);
        this.q.q.o0.v0.a("Deferred Deep Link already retrieved. Not fetching again.");
        return;
    }
}
