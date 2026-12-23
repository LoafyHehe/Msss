// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.hc.l0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.hc;

import ax.ec.l;
import com.google.android.gms.common.api.Status;

public final class l0 extends o0 {

    public final l b;

    public l0(l p0) {
        new o0(1);
        new o0(1).b = p0;
        return;
    }

    public final void a(Status p0) {
        this.b.i(p0);
        return;
        int var3 = Log.w("ApiCallRunner", "Exception reporting failure", p0);
        return;
    }

    public final void b(Exception p0) {
        Class var1 = p0.getClass();
        String var2 = var1.getSimpleName();
        String var3 = p0.getLocalizedMessage();
        String var4 = e.b(var2, ": ", var3);
        new Status(10, var4, 0, 0);
        this.b.i(new Status(10, var4, 0, 0));
        return;
        int var8 = Log.w("ApiCallRunner", "Exception reporting failure", this.b);
        return;
    }

    public final void c(v p0) {
        this.b.h(p0.f);
        return;
        String var3 = p0.f.getLocalizedMessage();
        new Status(8, var3, 0, 0);
        this.b.i(new Status(8, var3, 0, 0));
        return;
        String var7 = var3.getLocalizedMessage();
        new Status(8, var7, 0, 0);
        this.b.i(new Status(8, var7, 0, 0));
        throw var3;
        this.b(var3);
        return;
    }

    public final void d(m p0, boolean p1) {
        Boolean var1 = Boolean.valueOf(p1);
        Object var2 = p0.a.put(this.b, var1);
        new l(p0, this.b);
        this.b.a(new l(p0, this.b));
        return;
    }
}
