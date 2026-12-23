// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.c7 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class c7 implements Runnable {

    public final boolean X;
    public final h Y;
    public final k7 Z;
    public final l9 q;

    public c7(k7 p0, l9 p1, boolean p2, h p3) {
        super();
        this.q = p1;
        this.X = p2;
        this.Y = p3;
        Object var1 = Objects.requireNonNull(p0);
        this.Z = p0;
        return;
    }

    public final void run() {
        if (this.Z.Z == null) {
            d3.m(this.Z.q.o0);
            this.Z.q.o0.o0.a("Discarding data. Failed to send conditional user property to service");
            return;
        }
        if (this.X) {
        } else {
        }
        this.Z.A(this.Z.Z, this.Y, this.q);
        this.Z.v();
        return;
    }
}
