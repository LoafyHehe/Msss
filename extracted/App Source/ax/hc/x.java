// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.hc.x (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.hc;

import ax.fc.c;

public final class x implements Runnable {

    public final y X;
    public final c q;

    public x(y p0, c p1) {
        new Object();
        new Object().X = p0;
        new Object().q = p1;
        return;
    }

    public final void run() {
        Object var1 = this.X.f.s0.get(this.X.b);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        boolean var5 = this.q.k();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 57]
        }
        this.X.e = 1;
        boolean var10 = this.X.a.o();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 16]
        }
        if (this.X.e == null || this.X.e == 0) {
            // jump to target [offset 11]
        }
        if (this.X.c == null || this.X.c == 0) {
            // jump to target [offset 7]
        }
        this.X.a.j(this.X.c, this.X.d);
        return;
        Set var22 = this.X.a.c();
        this.X.a.j(0, var22);
        return;
        int var25 = Log.e("GoogleApiManager", "Failed to get service from broker. ", var22);
        this.X.a.d("Failed to get service from broker.");
        new c(10);
        this.X.c.m(new c(10), 0);
        return;
        this.X.c.m("GoogleApiManager", 0);
        return;
    }
}
