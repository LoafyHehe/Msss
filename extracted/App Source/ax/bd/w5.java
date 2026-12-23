// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.w5 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class w5 implements Runnable {

    public final z5 q;

    public w5(z5 p0) {
        new Object();
        new Object().q = p0;
        return;
    }

    public final void run() {
        this.q.i();
        d3.k(this.q.q.n0);
        boolean var3 = this.q.q.n0.C0.a();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 53]
        }
        long var7 = this.q.q.n0.D0.a();
        this.q.q.n0.D0.b(1L, r8);
        if (this.q.q.n0.D0 < 0) {
            // jump to target [offset 17]
        }
        d3.m(this.q.q.o0);
        this.q.q.o0.r0.a("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
        this.q.q.n0.C0.b(1);
        return;
        if (1.C0 != null && 1.C0 != 0) {
            // jump to target [offset 10]
        }
        new e5(1, "Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.", 0);
        1.C0 = new e5(1, "Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.", 0);
        new e5(1, "Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.", 0).b(0L, "Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
        return;
        d3.m(0);
        0.v0.a("Deferred Deep Link already retrieved. Not fetching again.");
        return;
    }
}
