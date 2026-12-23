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
        super();
        Context var1 = p0.getApplicationContext();
        k.g(var1);
        this.q = var1;
        return;
    }

    public c9(Object p0) {
        this.q = p0;
        super();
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
        a var2 = new a(q.q);
        q var3 = new q(this.q.q, 1);
        c var4 = e.a(var2, var3);
        return var4;
    }
}
