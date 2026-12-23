// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e6.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e6;

public final class d implements Runnable {

    public final int X;
    public final Object Y;
    public final byte q;

    public d(Object p0, int p1, byte p2) {
        this.q = p2;
        this.Y = p0;
        this.X = p1;
        new Object();
        return;
    }

    public final void run() {
        this.Y.u1.o0(this.X);
        return;
        this.Y.n0.cancel(this.X);
        return;
    }
}
