// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d0.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d0;

import java.util.ArrayList;

public class b implements d$a {

    public h a;
    public float b;
    public final ArrayList c;
    public final b$a d;
    public boolean e;

    public b() {
        super();
        this.a = 0;
        this.b = 0;
        ArrayList var4 = new ArrayList();
        this.c = var4;
        this.e = 0;
        return;
    }

    public b(c p0) {
        super();
        this.a = 0;
        this.b = 0;
        ArrayList var4 = new ArrayList();
        this.c = var4;
        this.e = 0;
        a var7 = new a(this, p0);
        this.d = var7;
        return;
    }

    public h a(boolean[] p0) {
        h var1 = this.f(p0, 0);
        return var1;
    }

    public final void b(d p0, int p1) {
        h var1 = p0.j(p1);
        this.d.a(var1, 1065353216);
        h var3 = p0.j(p1);
        this.d.a(var3, -1082130432);
        return;
    }

    public final void c(h p0, h p1, h p2, int p3) {
        if (p3 == null || p3 == 0) {
            // jump to target [offset 10]
        }
        if (p3 >= 0) {
            // jump to target [offset 5]
        }
        this.b = p3;
        if (1 != null && 1 != 0) {
            // jump to target [offset 12]
        }
        this.d.a(p0, -1082130432);
        this.d.a(p1, 1065353216);
        this.d.a(p2, 1065353216);
        return;
        this.d.a(p0, 1065353216);
        this.d.a(p1, -1082130432);
        this.d.a(p2, -1082130432);
        return;
    }

    public final void d(h p0, h p1, h p2, int p3) {
        if (p3 == null || p3 == 0) {
            // jump to target [offset 10]
        }
        if (p3 >= 0) {
            // jump to target [offset 5]
        }
        this.b = p3;
        if (1 != null && 1 != 0) {
            // jump to target [offset 12]
        }
        this.d.a(p0, -1082130432);
        this.d.a(p1, 1065353216);
        this.d.a(p2, -1082130432);
        return;
        this.d.a(p0, 1065353216);
        this.d.a(p1, -1082130432);
        this.d.a(p2, 1065353216);
        return;
    }

    public boolean e() {
        if (this.a != null && this.a != 0) {
            // jump to target [offset 19]
        }
        if (this.b != null && this.b != 0) {
            // jump to target [offset 12]
        }
        int var7 = this.d.b();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public final h f(boolean[] p0, h p1) {
        int var1 = this.d.b();
        if (0 >= var1) {
            // jump to target [offset 43]
        }
        float var5 = this.d.f(0);
        if (r7 >= 0) {
            // jump to target [offset 32]
        }
        h var9 = this.d.c(0);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 8]
        }
        if (p0[var9.X] != null && p0[var9.X] != 0) {
            // jump to target [offset 20]
        }
        if (var9 == p1) {
            // jump to target [offset 18]
        }
        if (var9.r0 == h$a.X) {
            // jump to target [offset 6]
        }
        if (var9.r0 != h$a.Y) {
            // jump to target [offset 8]
        }
        if (var9.r0 >= 0) {
            // jump to target [offset 4]
        }
        return var9;
    }

    public final void g(h p0) {
        if (this.a == null || this.a == 0) {
            // jump to target [offset 13]
        }
        this.d.a(this.a, -1082130432);
        this.a.Y = -1;
        this.a = 0;
        float var7 = this.d.j(p0, 1);
        this.a = p0;
        if (1065353216 != null && 1065353216 != 0) {
            // jump to target [offset 3]
        }
        return;
        this.b = this.b;
        this.d.k(var7);
        return;
    }

    public final void h(d p0, h p1, boolean p2) {
        if (p1.o0 != null && p1.o0 != 0) {
            // jump to target [offset 3]
        }
        float var4 = this.d.g(p1);
        this.b = p1.n0;
        float var6 = this.d.j(p1, p2);
        if (p2 == null || p2 == 0) {
            // jump to target [offset 5]
        }
        p1.f(this);
        int var11 = this.d.b();
        if (var11 != null && var11 != 0) {
            // jump to target [offset 7]
        }
        this.e = 1;
        p0.a = 1;
        return;
    }

    public void i(d p0, b p1, boolean p2) {
        float var1 = this.d.i(p1, p2);
        this.b = p1.b;
        if (p2 == null || p2 == 0) {
            // jump to target [offset 7]
        }
        p1.a.f(this);
        if (this.a == null || this.a == 0) {
            // jump to target [offset 13]
        }
        int var10 = this.d.b();
        if (var10 != null && var10 != 0) {
            // jump to target [offset 7]
        }
        this.e = 1;
        p0.a = 1;
        return;
    }

    public String toString() {
        if (this.a != null && this.a != 0) {
            // jump to target [offset 5]
        }
        StringBuilder var4 = new StringBuilder("");
        StringBuilder var5 = var4.append(this.a);
        String var6 = var4.toString();
        String var7 = var6.concat(" = ");
        if (this.b == null || this.b == 0) {
            // jump to target [offset 18]
        }
        StringBuilder var11 = new StringBuilder(var7);
        StringBuilder var12 = var11.append(this.b);
        String var13 = var11.toString();
        int var14 = this.d.b();
        if (0 >= var14) {
            // jump to target [offset 90]
        }
        h var18 = this.d.c(0);
        if (var18 != null && var18 != 0) {
            // jump to target [offset 3]
        }
        float var22 = this.d.f(0);
        if (r9 != null && r9 != 0) {
            // jump to target [offset 3]
        }
        String var26 = var18.toString();
        if (0 != null && 0 != 0) {
            // jump to target [offset 15]
        }
        if (0 >= 0) {
            // jump to target [offset 27]
        }
        String var33 = var13.concat("- ");
        if (r9 <= 0) {
            // jump to target [offset 9]
        }
        String var37 = var33.concat(" + ");
        String var38 = var37.concat(" - ");
        if (1065353216 != null && 1065353216 != 0) {
            // jump to target [offset 7]
        }
        String var42 = var38.concat(var26);
        StringBuilder var43 = new StringBuilder(var42);
        StringBuilder var44 = var43.append(var22);
        StringBuilder var45 = var43.append(" ");
        StringBuilder var46 = var43.append(var26);
        String var47 = var43.toString();
        if (1 != null && 1 != 0) {
            // jump to target [offset 8]
        }
        String var51 = var47.concat("0.0");
        return var51;
    }
}
