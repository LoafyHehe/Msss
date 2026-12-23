// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g0.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g0;

import ax.f0.e;
import ax.f0.f;
import java.util.ArrayList;

public final class b {

    public final ArrayList a;
    public final b$a b;
    public final f c;

    public b(f p0) {
        new Object();
        new ArrayList();
        new Object().a = new ArrayList();
        new Object();
        new Object().b = new Object();
        new Object().c = p0;
        return;
    }

    public final boolean a(int p0, e p1, b$b p2) {
        this.b.a = p1.U[idx];
        this.b.b = p1.U[idx];
        int var3 = p1.q();
        this.b.c = var3;
        int var5 = p1.k();
        this.b.d = var5;
        this.b.i = 0;
        this.b.j = p0;
        if (this.b.a != e$a.Y) {
            // jump to target [offset 4]
        }
        if (this.b.b != e$a.Y) {
            // jump to target [offset 4]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 10]
        }
        if (p1.Y <= 0) {
            // jump to target [offset 4]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 10]
        }
        if (p1.Y <= 0) {
            // jump to target [offset 4]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 8]
        }
        if (p1.t[idx] != 4) {
            // jump to target [offset 4]
        }
        this.b.a = e$a.q;
        if (0 == null || 0 == 0) {
            // jump to target [offset 8]
        }
        if (p1.t[idx] != 4) {
            // jump to target [offset 4]
        }
        this.b.b = e$a.q;
        p2.b(p1, this.b);
        p1.O(this.b.e);
        p1.L(this.b.f);
        p1.E = this.b.h;
        p1.I(this.b.g);
        this.b.j = 0;
        return this.b.i;
    }

    public final void b(f p0, int p1, int p2, int p3) {
        p0.d0 = 0;
        p0.e0 = 0;
        p0.O(p2);
        p0.L(p3);
        if (p0.d0 >= 0) {
            // jump to target [offset 5]
        }
        p0.d0 = 0;
        p0.d0 = p0.d0;
        if (p0.e0 >= 0) {
            // jump to target [offset 5]
        }
        p0.e0 = 0;
        p0.e0 = p0.e0;
        this.c.u0 = p1;
        this.c.R();
        return;
    }

    public final void c(f p0) {
        this.a.clear();
        int var2 = p0.r0.size();
        if (0 >= var2) {
            // jump to target [offset 28]
        }
        Object var6 = p0.r0.get(0);
        if (var6.U[idx] == e$a.Y) {
            // jump to target [offset 6]
        }
        if (var6.U[idx] != e$a.Y) {
            // jump to target [offset 5]
        }
        boolean var13 = this.a.add(var6);
        p0.t0.b = var6.U[idx];
        return;
    }
}
