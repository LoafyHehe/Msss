// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.x (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class x implements Runnable {

    public final Object X;
    public final Object Y;
    public final byte q;

    public x(Object p0, Object p1, byte p2) {
        this.q = p2;
        this.X = p1;
        this.Y = p0;
        super();
        return;
    }

    public final void run() {
        switch (this.q) { /* cases omitted */ }
        this.Y.q = false;
        boolean var1 = this.Y.Y.z();
        if (!var1) {
            d3.m(this.Y.Y.q.o0);
            this.Y.Y.q.o0.w0.a("Connected to service");
            this.Y.Y.i();
            this.Y.Y.Z = this.X;
            this.Y.Y.v();
            this.Y.Y.x();
        } else {
            return;
        }
        throw var2;
        if (this.Y.Z == null) {
            d3.m(this.Y.q.o0);
            this.Y.q.o0.o0.a("Failed to reset data on the service: not connected to service");
        } else {
            this.Y.Z.f0(this.X);
            d3.m(this.Y.q.o0);
            this.Y.q.o0.o0.b(var3, "Failed to reset data on the service: remote exception");
            this.Y.v();
        }
        return;
        this.Y.y(this.X, this.Y.q);
        return;
        c var4 = this.X.d();
        boolean var5 = c.o();
        if (var5) {
            z2 var6 = this.X.c();
            var6.r(this);
        } else {
            if (Long.compare(this.Y.c, 0L) == 0) {
            }
            this.Y.c = 0L;
            if (false) {
                this.Y.a();
            }
        }
        return;
    }
}
