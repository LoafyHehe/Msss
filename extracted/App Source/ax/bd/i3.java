// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.i3 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class i3 implements Runnable {

    public final l9 X;
    public final e4 Y;
    public final h q;

    public i3(e4 p0, h p1, l9 p2) {
        new Object();
        new Object().q = p1;
        new Object().X = p2;
        new Object().Y = p0;
        return;
    }

    public final void run() {
        this.Y.e.A();
        Object var2 = this.q.Y.k();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 6]
        }
        this.Y.e.Z(this.q, this.X);
        return;
        this.Y.e.Y(this.q, this.X);
        return;
    }
}
