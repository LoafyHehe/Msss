// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l9.k$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l9;

import ax.p9.c;
import ax.pa.g;

class k$b extends c {

    public k$b() {
        new c();
        return;
    }

    public void a(Object p0, g p1) {
        this.d(p0, p1);
        return;
    }

    public void d(k p0, g p1) {
        String var1 = k.b(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 6]
        }
        p1.v0(var1);
        return;
        p1.t0();
        String var8 = k.c(p0);
        p1.w0("api", var8);
        String var10 = k.d(p0);
        p1.w0("content", var10);
        String var12 = k.e(p0);
        p1.w0("web", var12);
        String var14 = k.f(p0);
        p1.w0("notify", var14);
        p1.x();
        return;
    }
}
