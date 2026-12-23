// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.m6 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class m6 implements Runnable {

    public final d1 X;
    public final byte q;

    public m6(k7 p0) {
        this.q = 1;
        new Object();
        new Object().X = p0;
        return;
    }

    public m6(q6 p0) {
        this.q = 0;
        new Object();
        Object var3 = Objects.requireNonNull(p0);
        new Object().X = p0;
        return;
    }

    public final void run() {
        if (this.X.Z != null && this.X.Z != 0) {
            // jump to target [offset 15]
        }
        d3.m(this.X.q.o0);
        this.X.q.o0.o0.a("Failed to send Dma consent settings to service");
        l9 var6 = "Failed to send Dma consent settings to service".y(0);
        this.X.Z.l0(var6);
        "Failed to send Dma consent settings to service".v();
        d3.m(this.X.q.o0.o0.o0);
        this.X.q.o0.o0.o0.o0.b("Failed to send Dma consent settings to service", "Failed to send Dma consent settings to the service");
        return;
        "Failed to send Dma consent settings to service".n0 = "Failed to send Dma consent settings to service".s0;
        return;
    }
}
