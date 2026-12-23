// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.y3 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Bundle;
import java.util.concurrent.atomic.AtomicReference;

public final class y3 implements Runnable {

    public final String X;
    public final l9 Y;
    public final Object Z;
    public final Object n0;
    public final Object o0;
    public final byte q;

    public y3(e4 p0, l9 p1, Bundle p2, h1 p3, String p4) {
        this.q = 0;
        new Object();
        new Object().Z = p0;
        new Object().Y = p1;
        new Object().n0 = p2;
        new Object().o0 = p3;
        new Object().X = p4;
        return;
    }

    public y3(k7 p0, AtomicReference p1, String p2, String p3, l9 p4) {
        this.q = 1;
        new Object();
        new Object().Z = p1;
        new Object().X = p2;
        new Object().n0 = p3;
        new Object().Y = p4;
        new Object().o0 = p0;
        return;
    }

    public final void run() {
        if (this.o0.Z != null && this.o0.Z != 0) {
            // jump to target [offset 40]
        }
        d3.m(this.o0.q.o0);
        this.o0.q.o0.o0.d("(legacy) Failed to get conditional properties; not connected to service", 0, this.X, this.n0);
        this.Z.set(Collections.EMPTY_LIST);
        this.Z.notify();
        boolean var8 = TextUtils.isEmpty(0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 18]
        }
        List var12 = "(legacy) Failed to get conditional properties; not connected to service".i1(this.X, this.n0, this.Y);
        this.Z.set(var12);
        List var14 = var12.i0(0, this.X, this.n0);
        this.Z.set(var14);
        Collections.EMPTY_LIST.v();
        this.Z.notify();
        d3.m(this.o0.q.o0);
        this.o0.q.o0.o0.d("(legacy) Failed to get conditional properties; remote exception", this.Z, this.X, Collections.EMPTY_LIST);
        this.Z.set(Collections.EMPTY_LIST);
        return;
        this.Z.notify();
        throw this.Z;
        throw this.Z;
        this.Z.e.A();
        List var26 = this.Z.e.c0(this.n0, this.Y);
        this.o0.k1(var26);
        w1 var28 = this.Z.e.b();
        var28.o0.c("Failed to return trigger URIs for app", this.X, var26);
        return;
    }
}
