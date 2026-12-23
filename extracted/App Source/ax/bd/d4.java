// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.d4 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class d4 implements Runnable {

    public final e1 X;
    public final Object Y;
    public final byte q;

    public d4(e4 p0, l9 p1) {
        this.q = 0;
        new Object();
        new Object().X = p0;
        new Object().Y = p1;
        return;
    }

    public d4(j7 p0, e1 p1) {
        this.q = 1;
        new Object();
        new Object().X = p1;
        new Object().Y = p0;
        return;
    }

    public final void run() {
        this.Y.q = 0;
        boolean var2 = this.Y.Y.z();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 34]
        }
        d3.m(this.Y.Y.q.o0);
        this.Y.Y.q.o0.v0.a("Connected to remote service");
        this.Y.Y.i();
        this.Y.Y.Z = this.X;
        this.Y.Y.v();
        this.Y.Y.x();
        if (this.Y.Y.p0 == null || this.Y.Y.p0 == 0) {
            // jump to target [offset 8]
        }
        List var15 = this.Y.Y.p0.shutdownNow();
        this.Y.Y.p0 = 0;
        return;
        throw 0;
        this.X.e.A();
        this.X.e.m0(this.Y);
        return;
    }
}
