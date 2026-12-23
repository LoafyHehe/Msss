// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.x6 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Bundle;

public final class x6 implements Runnable {

    public final boolean X;
    public final f0 Y;
    public final Bundle Z;
    public final k7 n0;
    public final l9 q;

    public x6(k7 p0, l9 p1, boolean p2, f0 p3, Bundle p4) {
        super();
        this.q = p1;
        this.X = p2;
        this.Y = p3;
        this.Z = p4;
        Object var1 = Objects.requireNonNull(p0);
        this.n0 = p0;
        return;
    }

    public final void run() {
        if (this.n0.Z == null) {
            d3.m(this.n0.q.o0);
            this.n0.q.o0.o0.a("Failed to send default event parameters to service");
            return;
        }
        boolean var1 = this.n0.q.Z.s(null, a1.d1);
        if (var1) {
            if (this.X) {
            } else {
            }
            this.n0.A(this.n0.Z, this.Y, this.q);
            return;
        }
        this.n0.Z.N0(this.Z, this.q);
        this.n0.v();
        return;
        d3.m(this.n0.q.o0);
        this.n0.q.o0.o0.b(var2, "Failed to send default event parameters to service");
        return;
    }
}
