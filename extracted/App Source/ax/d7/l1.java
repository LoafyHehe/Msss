// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.l1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

public final class l1 implements Runnable {

    public final int X;
    public final Object Y;
    public final byte q;

    public l1(int p0, Runnable p1) {
        this.q = 0;
        new Object();
        new Object().X = p0;
        new Object().Y = p1;
        return;
    }

    public l1(i$a p0, int p1) {
        this.q = 1;
        new Object();
        new Object().Y = p0;
        new Object().X = p1;
        return;
    }

    public final void run() {
        i$a.j(this.Y, this.X);
        return;
        q1.u(this.X, this.Y);
        return;
    }
}
