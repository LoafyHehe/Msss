// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.a7 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class a7 implements Runnable {

    public final k7 X;
    public final l9 q;

    public a7(k7 p0, l9 p1) {
        new Object();
        new Object().q = p1;
        new Object().X = p0;
        return;
    }

    public final void run() {
        if (this.X.Z != null && this.X.Z != 0) {
            // jump to target [offset 15]
        }
        d3.m(this.X.q.o0);
        this.X.q.o0.o0.a("Failed to send measurementEnabled to service");
        return;
        this.X.Z.j0(this.q);
        this.X.q.o0.o0.v();
        return;
        d3.m("Failed to send measurementEnabled to service".o0);
        "Failed to send measurementEnabled to service".o0.o0.b(this.X.q.o0.o0, "Failed to send measurementEnabled to the service");
        return;
    }
}
