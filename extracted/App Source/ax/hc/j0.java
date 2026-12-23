// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.hc.j0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.hc;

import ax.fd.j;
import com.google.android.gms.common.api.Status;

public abstract class j0 extends b0 {

    public final j b;

    public j0(j p0) {
        new o0(4);
        new o0(4).b = p0;
        return;
    }

    public final void a(Status p0) {
        new b(p0);
        boolean var2 = this.b.a(new b(p0));
        return;
    }

    public final void b(Exception p0) {
        boolean var1 = this.b.a(p0);
        return;
    }

    public final void c(v p0) {
        this.h(p0);
        return;
        boolean var3 = this.b.a(p0);
        return;
        Status var5 = o0.e(p0);
        this.a(var5);
        return;
        Status var8 = o0.e(var5);
        this.a(var8);
        throw var5;
    }

    public abstract void h(v p0);
}
