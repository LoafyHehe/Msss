// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g6.u (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g6;

import android.content.Context;
import androidx.work.c;
import ax.f6.z;
import ax.h6.c;
import ax.i6.b;

public final class u implements Runnable {

    public static final String p0;
    public final Context X;
    public final z Y;
    public final c Z;
    public final w n0;
    public final b o0;
    public final c q;

    static {
        String var1 = g.g("WorkForegroundRunnable");
        u.p0 = var1;
        return;
    }

    public u(Context p0, z p1, c p2, w p3, b p4) {
        new Object();
        new a();
        new Object().q = new a();
        new Object().X = p0;
        new Object().Y = p1;
        new Object().Z = p2;
        new Object().n0 = p3;
        new Object().o0 = p4;
        return;
    }

    public final void run() {
        if (this.Y.q == null || this.Y.q == 0) {
            // jump to target [offset 32]
        }
        if (Build$VERSION.SDK_INT < 31) {
            // jump to target [offset 3]
        }
        new a();
        new i(this, new a(), 2);
        this.o0.c.execute(new i(this, new a(), 2));
        new u$a(this, new a());
        new a().c(new u$a(this, new a()), this.o0.c);
        return;
        boolean var13 = this.q.i(0);
        return;
    }
}
