// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fd.o (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fd;

public final class o implements f, e, c {

    public final int X;
    public final c0 Y;
    public int Z;
    public int n0;
    public int o0;
    public Exception p0;
    public final Object q;
    public boolean q0;

    public o(int p0, c0 p1) {
        new Object();
        new Object();
        new Object().q = new Object();
        new Object().X = p0;
        new Object().Y = p1;
        return;
    }

    public final void a() {
        if (this.Z != this.X) {
            // jump to target [offset 56]
        }
        if (this.p0 == null || this.p0 == 0) {
            // jump to target [offset 38]
        }
        new StringBuilder();
        StringBuilder var8 = new StringBuilder().append(this.n0);
        StringBuilder var9 = new StringBuilder().append(" out of ");
        StringBuilder var10 = new StringBuilder().append(this.X);
        StringBuilder var11 = new StringBuilder().append(" underlying tasks failed");
        String var12 = new StringBuilder().toString();
        new ExecutionException(var12, this.p0);
        this.Y.n(new ExecutionException(var12, this.p0));
        return;
        if (this.q0 == null || this.q0 == 0) {
            // jump to target [offset 6]
        }
        this.Y.p();
        return;
        this.Y.o(0);
        return;
    }

    public final void b(Object p0) {
        this.Z = this.Z;
        this.a();
        return;
        throw this.Z;
    }

    public final void c() {
        this.o0 = this.o0;
        this.q0 = 1;
        this.a();
        return;
        throw this.o0;
    }

    public final void e(Exception p0) {
        this.n0 = this.n0;
        this.p0 = p0;
        this.a();
        return;
        throw p0;
    }
}
