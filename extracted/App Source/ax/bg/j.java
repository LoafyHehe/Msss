// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bg.j (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bg;

public final class j implements Runnable {

    public final Object X;
    public final Object Y;
    public final Object Z;
    public final byte q;

    public j(Object p0, Object p1, Object p2, byte p3) {
        this.q = p3;
        this.X = p0;
        this.Y = p1;
        this.Z = p2;
        super();
        return;
    }

    public final void run() {
        switch (this.q) { /* cases omitted */ }
        q1.E(this.X, this.Y, this.Z);
        return;
        e var1 = new e(this.Y, this.Z, 0);
        this.X.q.execute(var1);
        return;
    }
}
