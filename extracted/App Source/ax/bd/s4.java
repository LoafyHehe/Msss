// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.s4 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class s4 implements Runnable {

    public final d1 X;
    public final byte q;

    public s4(q6 p0) {
        this.q = 1;
        super();
        Object var1 = Objects.requireNonNull(p0);
        this.X = p0;
        return;
    }

    public s4(z5 p0) {
        this.q = 0;
        super();
        this.X = p0;
        return;
    }

    public final void run() {
        switch (this.q) { /* cases omitted */ }
        this.X.s0 = null;
        return;
        this.X.E();
        return;
    }
}
