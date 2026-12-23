// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j8.i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j8;

import ax.m8.b;
import ax.t8.l;
import java.io.InputStream;

public final class i implements c {

    private final l a;

    public i(InputStream p0, b p1) {
        new Object();
        new l(p0, p1);
        new Object().a = new l(p0, p1);
        new l(p0, p1).mark(5242880);
        return;
    }

    public Object a() {
        InputStream var1 = this.c();
        return var1;
    }

    public void b() {
        this.a.c();
        return;
    }

    public InputStream c() {
        this.a.reset();
        return this.a;
    }
}
