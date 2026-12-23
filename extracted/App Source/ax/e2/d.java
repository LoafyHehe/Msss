// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e2.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e2;

import android.os.Handler;
import java.util.concurrent.atomic.AtomicBoolean;

public abstract class d {

    public static Handler n0;
    public d$d X;
    public final AtomicBoolean Y;
    public final AtomicBoolean Z;
    public final d$b q;

    public d() {
        new Object();
        new Object().X = d$d.q;
        new AtomicBoolean();
        new Object().Y = new AtomicBoolean();
        new AtomicBoolean();
        new Object().Z = new AtomicBoolean();
        new d$a(new Object());
        new d$b(new Object(), new d$a(new Object()));
        new Object().q = new d$b(new Object(), new d$a(new Object()));
        return;
    }

    public abstract Object a();

    public void b(Object p0) {
        return;
    }

    public void c(Object p0) {
        return;
    }

    public final void d(Object p0) {
        if (d.n0 != null && d.n0 != 0) {
            // jump to target [offset 16]
        }
        Looper var4 = Looper.getMainLooper();
        new Handler(var4);
        d.n0 = new Handler(var4);
        new d$c(this, p0);
        boolean var8 = new Handler(var4).post(new d$c(this, p0));
        return;
        throw p0;
    }
}
