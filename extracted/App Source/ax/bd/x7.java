// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.x7 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import ax.xc.b1;

public final class x7 extends d1 {

    public b1 Y;
    public boolean Z;
    public final w7 n0;
    public final v7 o0;
    public final q2 p0;

    public x7(d3 p0) {
        super(p0);
        this.Z = true;
        w7 var1 = new w7(this);
        this.n0 = var1;
        v7 var2 = new v7(this);
        this.o0 = var2;
        q2 var3 = new q2(this);
        this.p0 = var3;
        return;
    }

    public final boolean l() {
        return false;
    }

    public final void m() {
        this.i();
        if (this.Y == null) {
            Looper var1 = Looper.getMainLooper();
            b1 var2 = new b1(var1);
            this.Y = var2;
        }
        return;
    }
}
