// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.v8 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Bundle;

public final class v8 implements Runnable {

    public final String X;
    public final Bundle Y;
    public final x8 Z;
    public final String q;

    public v8(x8 p0, String p1, String p2, Bundle p3) {
        new Object();
        new Object().q = p1;
        new Object().X = p2;
        new Object().Y = p3;
        new Object().Z = p0;
        return;
    }

    public final void run() {
        j9 var1 = this.Z.q.k0();
        c var2 = this.Z.q.g();
        Class var3 = var2.getClass();
        long var4 = System.currentTimeMillis();
        h0 var5 = var1.M(this.X, this.Y, "auto", var4, r6, 0);
        k.g(var5);
        this.Z.q.h(var5, this.q);
        return;
    }
}
