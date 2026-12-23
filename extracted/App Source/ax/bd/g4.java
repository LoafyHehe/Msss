// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.g4 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public abstract class g4 extends f4 {

    public boolean X;

    public g4(d3 p0) {
        super(p0);
        this.q.J0 = (this.q.J0 + this.q.J0);
        return;
    }

    public boolean j() {
        return false;
    }

    public final void k() {
        if (this.X) {
            return;
        }
        d.u("Not initialized");
        return;
    }

    public final void l() {
        if (!this.X) {
            boolean var1 = this.j();
            if (!var1) {
                int var2 = this.q.L0.incrementAndGet();
                this.X = true;
            }
            return;
        }
        d.u("Can't initialize twice");
        return;
    }
}
