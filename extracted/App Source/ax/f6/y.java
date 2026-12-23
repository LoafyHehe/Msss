// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f6.y (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f6;

import androidx.work.impl.WorkDatabase_Impl;

public final class y implements u {

    public final WorkDatabase_Impl a;
    public final w b;
    public final x c;

    public y(WorkDatabase_Impl p0) {
        new Object();
        new Object().a = p0;
        new m(p0);
        new m(p0);
        new Object().b = new m(p0);
        new x(p0, 0);
        new Object().c = new x(p0, 0);
        return;
    }

    public final void a() {
        this.a.b();
        f var2 = this.c.a();
        this.a.c();
        int var4 = var2.z();
        this.a.m();
        this.a.j();
        this.c.c(var2);
        return;
        this.a.j();
        this.c.c(var2);
        throw r3;
    }

    public final void delete(String p0) {
        this.a.b();
        f var2 = this.b.a();
        if (p0 != null && p0 != 0) {
            // jump to target [offset 6]
        }
        var2.j0(1);
        var2.u(1, p0);
        this.a.c();
        int var9 = var2.z();
        this.a.m();
        this.a.j();
        this.b.c(var2);
        return;
        this.a.j();
        this.b.c(var2);
        throw p0;
    }
}
