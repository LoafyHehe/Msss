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
        new Object();
        new Object().q = p1;
        new Object().X = p2;
        new Object().Y = p3;
        new Object().Z = p4;
        Object var6 = Objects.requireNonNull(p0);
        new Object().n0 = p0;
        return;
    }

    public final void run() {
        if (this.n0.Z != null && this.n0.Z != 0) {
            // jump to target [offset 13]
        }
        d3.m(this.n0.q.o0);
        this.n0.q.o0.o0.a("Failed to send default event parameters to service");
        return;
        boolean var7 = this.n0.q.Z.s(0, a1.d1);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 13]
        }
        if (this.X == null || this.X == 0) {
            // jump to target [offset 3]
        }
        this.n0.q.o0.o0.A(this.n0.Z, this.Y, this.q);
        return;
        this.n0.Z.N0(this.Z, this.q);
        this.n0.q.o0.o0.v();
        return;
        d3.m(this.X.o0);
        this.X.o0.o0.b(this.n0.q.o0.o0, "Failed to send default event parameters to service");
        return;
    }
}
