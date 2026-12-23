// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g6.v (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g6;

import android.content.Context;
import ax.h6.c;
import ax.w5.e;
import java.util.UUID;

public final class v implements Runnable {

    public final UUID X;
    public final e Y;
    public final Context Z;
    public final w n0;
    public final c q;

    public v(w p0, c p1, UUID p2, e p3, Context p4) {
        new Object();
        new Object().n0 = p0;
        new Object().q = p1;
        new Object().X = p2;
        new Object().Y = p3;
        new Object().Z = p4;
        return;
    }

    public final void run() {
        if ((this.q.q instanceof a$b) != null && (this.q.q instanceof a$b) != 0) {
            // jump to target [offset 63]
        }
        String var4 = this.X.toString();
        z var5 = this.n0.c.p(var4);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 39]
        }
        boolean var9 = var5.b.c();
        if (var9 != null && var9 != 0) {
            // jump to target [offset 31]
        }
        this.n0.b.i(var4, this.Y);
        p var14 = b.c(var5);
        Intent var15 = b.b(this.Z, var14, this.Y);
        ComponentName var16 = this.Z.startService(var15);
        new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
        throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
        boolean var19 = this.q.i(0);
        return;
        boolean var21 = this.q.j(this.q);
        return;
    }
}
