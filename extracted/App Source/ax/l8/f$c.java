// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l8.f$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l8;

import ax.i8.a;

final class f$c implements g$a {

    private final a a;
    final f b;

    public f$c(f p0, a p1) {
        this.b = p0;
        new Object();
        new Object().a = p1;
        return;
    }

    private Class b(s p0) {
        Object var1 = p0.get();
        Class var2 = var1.getClass();
        return var2;
    }

    public s a(s p0) {
        Class var1 = this.b(p0);
        if (this.a == a.Z) {
            // jump to target [offset 29]
        }
        m var5 = this.b.q.o(var1);
        e var6 = f.c(this.b);
        s var7 = var5.b(var6, p0, this.b.u0, this.b.v0);
        boolean var8 = p0.equals(p0);
        if (var8 != null && var8 != 0) {
            // jump to target [offset 5]
        }
        p0.recycle();
        boolean var13 = this.b.q.s(p0);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 19]
        }
        l var17 = this.b.q.l(p0);
        c var18 = var17.b(this.b.x0);
        boolean var19 = this.b.q.u(this.b.F0);
        boolean var20 = this.b.w0.d(var19, this.a, c.Y);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 77]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 61]
        }
        if (c.Y != c.q) {
            // jump to target [offset 14]
        }
        new b(this.b.F0, this.b.r0);
        if (new b(this.b.F0, this.b.r0) != c.X) {
            // jump to target [offset 35]
        }
        new u(this.b.F0, this.b.r0, this.b.u0, this.b.v0, 0, var1, this.b.x0);
        r var35 = r.c(p0);
        this.b.o0.d(new u(this.b.F0, this.b.r0, this.b.u0, this.b.v0, 0, var1, this.b.x0), 0, var35);
        return var35;
        u.o(new u(this.b.F0, this.b.r0, this.b.u0, this.b.v0, 0, var1, this.b.x0), "Unknown strategy: ");
        return this.b.o0;
        Object var40 = p0.get();
        Class var41 = var40.getClass();
        new h$d(var41);
        throw new h$d(var41);
        return p0;
    }
}
