// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.g4 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public abstract class g4 extends f4 {

    public boolean X;

    public g4(d3 p0) {
        new f4(p0);
        new f4(p0).q.J0 = new f4(p0).q.J0;
        return;
    }

    public boolean j() {
        return 0;
    }

    public final void k() {
        if (this.X == null || this.X == 0) {
            // jump to target [offset 3]
        }
        return;
        d.u("Not initialized");
        return;
    }

    public final void l() {
        if (this.X != null && this.X != 0) {
            // jump to target [offset 21]
        }
        boolean var4 = this.j();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 14]
        }
        int var8 = this.q.L0.incrementAndGet();
        this.X = 1;
        return;
        d.u("Can't initialize twice");
        return;
    }
}
