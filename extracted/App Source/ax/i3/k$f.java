// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i3.k$f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i3;

import android.os.Handler;
import android.os.Message;
import ax.z2.l;

final class k$f implements l$d, Handler$Callback {

    final k X;
    private final Handler q;

    public k$f(k p0, l p1) {
        this.X = p0;
        new Object();
        Handler var3 = l0.B(new Object());
        new Object().q = var3;
        p1.m(new Object(), var3);
        return;
    }

    private void b(long p0) {
        if (this != this.X.F2) {
            // jump to target [offset 34]
        }
        l var4 = k.a2(this.X);
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        if (r2 != null && r2 != 0) {
            // jump to target [offset 6]
        }
        k.b2(this.X);
        return;
        this.X.I2(p0, r5);
        return;
        k.c2(this.X, p0);
        return;
    }

    public void a(l p0, long p1, long p2) {
        if (Build$VERSION.SDK_INT >= 30) {
            // jump to target [offset 21]
        }
        Message var4 = Message.obtain(this.q, 0, r5, r3);
        boolean var5 = this.q.sendMessageAtFrontOfQueue(var4);
        return;
        this.b(this.q, r3);
        return;
    }

    public boolean handleMessage(Message p0) {
        if (p0.what == null || p0.what == 0) {
            // jump to target [offset 4]
        }
        return 0;
        long var5 = l0.E1(0.arg1, 0.arg2);
        this.b(var5, r1);
        return 1;
    }
}
