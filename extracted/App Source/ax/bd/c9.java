// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.c9 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.app.Service;
import ax.te.e;
import ax.wc.q0;
import ax.zo.a;

public final class c9 implements a, q0 {

    public final Object q;

    public c9(Service p0) {
        new Object();
        Context var2 = p0.getApplicationContext();
        k.g(var2);
        new Object().q = var2;
        return;
    }

    public c9(Object p0) {
        this.q = p0;
        new Object();
        return;
    }

    public Object a() {
        return this.q;
    }

    public void b(e p0) {
        this.q.a(p0);
        return;
    }

    public Object get() {
        Class var1 = this.q.q.getClass();
        new a(q.q);
        new q(this.q.q, 1);
        c var4 = e.a(new a(q.q), new q(this.q.q, 1));
        return var4;
    }
}
