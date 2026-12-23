// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.n8 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public abstract class n8 extends g8 {

    public boolean Y;

    public n8(b9 p0) {
        new g8(p0);
        new g8(p0).X.A0 = new g8(p0).X.A0;
        return;
    }

    public final void j() {
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 3]
        }
        return;
        d.u("Not initialized");
        return;
    }

    public final void k() {
        if (this.Y != null && this.Y != 0) {
            // jump to target [offset 16]
        }
        this.l();
        this.X.B0 = this.X.B0;
        this.Y = 1;
        return;
        d.u("Can't initialize twice");
        return;
    }

    public void l() {
        return;
    }
}
