// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g0.o (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g0;

import ax.d0.d;
import java.util.ArrayList;

public final class o {

    public static int f;
    public ArrayList a;
    public int b;
    public int c;
    public ArrayList d;
    public int e;

    public final void a(ArrayList p0) {
        int var1 = this.a.size();
        if (this.e == -1) {
            // jump to target [offset 31]
        }
        if (var1 <= 0) {
            // jump to target [offset 29]
        }
        int var8 = p0.size();
        if (0 >= var8) {
            // jump to target [offset 22]
        }
        Object var12 = p0.get(0);
        if (this.e != var12.b) {
            // jump to target [offset 7]
        }
        this.c(this.c, var12);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 5]
        }
        boolean var20 = p0.remove(this);
        return;
    }

    public final int b(d p0, int p1) {
        int var1 = this.a.size();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        Object var6 = this.a.get(0);
        p0.t();
        var6.V.b(p0, 0);
        int var9 = this.a.size();
        if (0 >= var9) {
            // jump to target [offset 14]
        }
        Object var13 = this.a.get(0);
        var13.b(p0, 0);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 9]
        }
        if (var6.V.A0 <= 0) {
            // jump to target [offset 5]
        }
        b.a(var6.V, p0, this.a, 0);
        if (p1 != 1) {
            // jump to target [offset 9]
        }
        if (var6.V.B0 <= 0) {
            // jump to target [offset 5]
        }
        b.a(var6.V, p0, this.a, 1);
        p0.p();
        1.printStackTrace();
        new ArrayList();
        this.d = new ArrayList();
        int var33 = this.a.size();
        if (0 >= var33) {
            // jump to target [offset 51]
        }
        Object var37 = this.a.get(0);
        new Object();
        new WeakReference(var37);
        int var40 = d.n(var37.J);
        int var41 = d.n(var37.K);
        int var42 = d.n(var37.L);
        int var43 = d.n(var37.M);
        int var44 = d.n(var37.N);
        boolean var45 = this.d.add(new Object());
        if (p1 != null && p1 != 0) {
            // jump to target [offset 19]
        }
        int var49 = d.n(var6.V.J);
        int var50 = d.n(var6.V.L);
        p0.t();
        int var52 = d.n(var6.V.K);
        int var53 = d.n(var6.V.M);
        p0.t();
        return var53;
    }

    public final void c(int p0, o p1) {
        int var1 = this.a.size();
        if (0 >= var1) {
            // jump to target [offset 30]
        }
        Object var5 = this.a.get(0);
        boolean var6 = p1.a.contains(var5);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        boolean var10 = p1.a.add(var5);
        if (p0 != null && p0 != 0) {
            // jump to target [offset 5]
        }
        var5.p0 = p1.b;
        var5.q0 = p1.b;
        this.e = p1.b;
        return;
    }

    public final String toString() {
        if (this.c != null && this.c != 0) {
            // jump to target [offset 5]
        }
        if ("Horizontal" != 1) {
            // jump to target [offset 5]
        }
        if ("Vertical" != 2) {
            // jump to target [offset 5]
        }
        new StringBuilder("Unknown");
        StringBuilder var11 = new StringBuilder("Unknown").append(" [");
        String var12 = y5.l(new StringBuilder("Unknown"), this.b, "] <");
        int var13 = this.a.size();
        if (0 >= var13) {
            // jump to target [offset 26]
        }
        Object var17 = this.a.get(0);
        StringBuilder var18 = g.e(var12, " ");
        StringBuilder var19 = var18.append(var17.j0);
        String var20 = var18.toString();
        String var21 = var20.concat(" >");
        return var21;
    }
}
