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
        new Object();
        new Object().q = p1;
        new Object().X = p2;
        new Object().Y = p3;
        Object var5 = Objects.requireNonNull(p0);
        new Object().Z = p0;
        return;
    }

    public final void run() {
        if (this.Z.Z != null && this.Z.Z != 0) {
            // jump to target [offset 19]
        }
        d3.m(this.Z.q.o0);
        this.Z.q.o0.o0.a("Discarding data. Failed to send conditional user property to service");
        return;
        if (this.X == null || this.X == 0) {
            // jump to target [offset 4]
        }
        this.Z.q.o0.o0.A("Discarding data. Failed to send conditional user property to service", this.Y, this.q);
        this.Z.q.o0.o0.v();
        return;
    }
}
