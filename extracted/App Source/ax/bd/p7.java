// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.p7 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.content.Intent;

public final class p7 implements Runnable {

    public final int X;
    public final w1 Y;
    public final Intent Z;
    public final q7 q;

    public p7(q7 p0, int p1, w1 p2, Intent p3) {
        new Object();
        new Object().q = p0;
        new Object().X = p1;
        new Object().Y = p2;
        new Object().Z = p3;
        return;
    }

    public final void run() {
        boolean var1 = this.q.a.a(this.X);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 37]
        }
        Integer var5 = Integer.valueOf(this.X);
        this.Y.w0.b(var5, "Local AppMeasurementService processed last upload request. StartId");
        d3 var7 = d3.r(this.q.a, 0, 0);
        d3.m(var7.o0);
        var7.o0.w0.a("Completed wakeful intent.");
        this.q.a.b(this.Z);
        return;
    }
}
