// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k3.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k3;

public abstract class e {

    protected final e$a a;
    protected final e$f b;
    protected e$c c;
    private final int d;

    public e(e$d p0, e$f p1, long p2, long p3, long p4, long p5, long p6, long p7, int p8) {
        new Object();
        new Object().b = p1;
        new Object().d = p8;
        new e$a(p0, p2, r3, p3, r5, p4, r7, p5, r9, p6, r11, p7, r13);
        new Object().a = new e$a(p0, p2, r3, p3, r5, p4, r7, p5, r9, p6, r11, p7, r13);
        return;
    }

    public e$c a(long p0) {
        long var1 = this.a.j(p0, r4);
        long var2 = e$a.a(this.a);
        long var3 = e$a.b(this.a);
        long var4 = e$a.c(this.a);
        long var5 = e$a.d(this.a);
        long var6 = e$a.g(this.a);
        new e$c(p0, p0, var1, var1, var2, var2, var3, var3, var4, var4, var5, var5, var6, var6);
        return new e$c(p0, p0, var1, var1, var2, var2, var3, var3, var4, var4, var5, var5, var6, var6);
    }

    public final h0 b() {
        return this.a;
    }

    public int c(o p0, g0 p1) {
        Object var1 = a.i(this.c);
        long var2 = e$c.b(var1);
        long var3 = e$c.c(var1);
        long var4 = e$c.d(var1);
        if (r10 > 0) {
            // jump to target [offset 10]
        }
        this.e(0, var2, r2);
        int var9 = this.g(p0, var2, r2, p1);
        return var9;
        boolean var11 = this.i(var9, var4, r6);
        if (var11 != null && var11 != 0) {
            // jump to target [offset 7]
        }
        int var15 = this.g(var9, var4, r6, p1);
        return var15;
        var15.j();
        long var18 = e$c.e(var1);
        e$e var19 = this.b.a(var15, var18, var3);
        int var20 = e$e.a(var19);
        if (var20 == -3) {
            // jump to target [offset 65]
        }
        if (var20 == -2) {
            // jump to target [offset 49]
        }
        if (var20 == -1) {
            // jump to target [offset 34]
        }
        if (var20 != null && var20 != 0) {
            // jump to target [offset 26]
        }
        long var33 = e$e.c(var19);
        boolean var34 = this.i(var15, var33, -1);
        long var35 = e$e.c(var19);
        this.e(1, var35, -1);
        long var37 = e$e.c(var19);
        int var38 = this.g(var15, var37, var19, p1);
        return var38;
        d.u("Invalid case");
        return 0;
        long var42 = e$e.b(var19);
        long var43 = e$e.c(var19);
        e$c.f(var37, var42, -1, var43, var4);
        long var45 = e$e.b(var19);
        long var46 = e$e.c(var19);
        e$c.g(var37, var45, -1, var46, var4);
        this.e(0, var4, r6);
        int var49 = this.g("Invalid case", var4, r6, p1);
        return var49;
    }

    public final boolean d() {
        if (this.c == null || this.c == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public final void e(boolean p0, long p1) {
        this.c = 0;
        this.b.b();
        this.f(p0, p1, r4);
        return;
    }

    public void f(boolean p0, long p1) {
        return;
    }

    public final int g(o p0, long p1, g0 p2) {
        long var1 = p0.getPosition();
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        p2.a = p1;
        return 1;
    }

    public final void h(long p0) {
        if (this.c == null || this.c == 0) {
            // jump to target [offset 11]
        }
        long var4 = e$c.a(this.c);
        if (r2 != null && r2 != 0) {
            // jump to target [offset 3]
        }
        return;
        e$c var9 = this.a(p0, r5);
        this.c = var9;
        return;
    }

    public final boolean i(o p0, long p1) {
        long var1 = p0.getPosition();
        if (r2 < 0) {
            // jump to target [offset 15]
        }
        if (r2 > 0) {
            // jump to target [offset 8]
        }
        p0.k(r6);
        return 1;
        return 0;
    }
}
