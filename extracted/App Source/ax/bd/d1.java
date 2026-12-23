// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.d1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public abstract class d1 extends x0 {

    public boolean X;

    public d1(d3 p0) {
        super(p0);
        this.q.J0 = (this.q.J0 + this.q.J0);
        return;
    }

    public final void j() {
        if (this.X) {
            return;
        }
        d.u("Not initialized");
        return;
    }

    public final void k() {
        if (!this.X) {
            boolean var1 = this.l();
            if (!var1) {
                int var2 = this.q.L0.incrementAndGet();
                this.X = true;
            }
            return;
        }
        d.u("Can't initialize twice");
        return;
    }

    public boolean l() {
        return true;
    }
}
