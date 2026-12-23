// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f3.v (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f3;

import androidx.media3.exoplayer.a2;
import androidx.media3.exoplayer.z1;
import ax.c3.n1;
import ax.g3.d;
import ax.j2.c;
import ax.j2.i0;
import ax.j2.m0;

public abstract class v {

    private v$a a;
    private d b;

    public v() {
        new Object();
        return;
    }

    public final d b() {
        Object var1 = a.i(this.b);
        return var1;
    }

    public m0 c() {
        return m0.F;
    }

    public a2$a d() {
        return 0;
    }

    public void e(v$a p0, d p1) {
        if (this.a != null && this.a != 0) {
            // jump to target [offset 4]
        }
        a.g(0);
        this.a = p0;
        this.b = p1;
        return;
    }

    public final void f() {
        if (this.a == null || this.a == 0) {
            // jump to target [offset 5]
        }
        this.a.b();
        return;
    }

    public final void g(z1 p0) {
        if (this.a == null || this.a == 0) {
            // jump to target [offset 5]
        }
        this.a.a(p0);
        return;
    }

    public boolean h() {
        return 0;
    }

    public abstract void i(Object p0);

    public void j() {
        this.a = 0;
        this.b = 0;
        return;
    }

    public abstract w k(a2[] p0, n1 p1, d0$b p2, i0 p3);

    public void l(c p0) {
        return;
    }

    public void m(m0 p0) {
        return;
    }
}
