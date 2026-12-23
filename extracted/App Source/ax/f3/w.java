// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f3.w (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f3;

import ax.j2.n0;
import ax.s2.t;

public final class w {

    public final int a;
    public final t[] b;
    public final p[] c;
    public final n0 d;
    public final Object e;

    public w(t[] p0, p[] p1, n0 p2, Object p3) {
        new Object();
        if (r0 != r1) {
            // jump to target [offset 4]
        }
        a.a(0);
        new Object().b = p0;
        Object var7 = p1.clone();
        new Object().c = var7;
        new Object().d = p2;
        new Object().e = p3;
        new Object().a = p0;
        return;
    }

    public boolean a(w p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 29]
        }
        if (p0.c == this.c) {
            // jump to target [offset 3]
        }
        if (0 >= this.c) {
            // jump to target [offset 12]
        }
        boolean var10 = this.b(p0, 0);
        if (var10 != null && var10 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        return 0;
    }

    public boolean b(w p0, int p1) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var5 = Objects.equals(this.b[idx], p0.b[idx]);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 18]
        }
        boolean var9 = Objects.equals(this.c[idx], p0.c[idx]);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean c(int p0) {
        if (this.b[idx] == null || this.b[idx] == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }
}
