// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c4.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c4;

import ax.k3.o;
import java.util.ArrayDeque;

final class a implements c {

    private final byte[] a;
    private final ArrayDeque b;
    private final g c;
    private b d;
    private int e;
    private int f;
    private long g;

    public a() {
        new Object();
        new Object().a = new byte[8];
        new ArrayDeque();
        new Object().b = new ArrayDeque();
        new g();
        new Object().c = new g();
        return;
    }

    private long c(o p0) {
        p0.j();
        p0.n(this.a, 0, 4);
        int var3 = g.c(this.a[idx]);
        if (var3 == -1) {
            // jump to target [offset 24]
        }
        if (var3 > 4) {
            // jump to target [offset 22]
        }
        long var10 = g.a(this.a, var3, 0);
        boolean var11 = this.d.c(this.a);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 7]
        }
        p0.k(var3);
        return var3;
        p0.k(1);
    }

    private double d(o p0, int p1) {
        long var1 = this.e(p0, p1);
        if (p1 != 4) {
            // jump to target [offset 9]
        }
        float var5 = Float.intBitsToFloat(4);
        return var5;
        double var7 = Double.longBitsToDouble(var1, r1);
        return var7;
    }

    private long e(o p0, int p1) {
        p0.readFully(this.a, 0, p1);
        if (0 >= p1) {
            // jump to target [offset 16]
        }
        return 0L;
    }

    private static String f(o p0, int p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        return "";
        "".readFully(new byte[p1], 0, p1);
        if (p1 <= 0) {
            // jump to target [offset 11]
        }
        if (new byte[p1][idx] != null && new byte[p1][idx] != 0) {
            // jump to target [offset 5]
        }
        new String(new byte[p1], 0, p1);
        return new String(new byte[p1], 0, p1);
    }

    public boolean a(o p0) {
        Object var1 = a.i(this.d);
        Object var2 = this.b.peek();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 32]
        }
        long var6 = p0.getPosition();
        long var7 = a$b.a(var2);
        if (var2 < 0) {
            // jump to target [offset 20]
        }
        Object var11 = this.b.pop();
        int var12 = a$b.b(var11);
        this.d.a(var12);
        return 1;
        if (this.e != null && this.e != 0) {
            // jump to target [offset 31]
        }
        long var18 = this.c.d(this.d, 1, 0, 4);
        if (this.c != null && this.c != 0) {
            // jump to target [offset 6]
        }
        long var22 = this.c(this.d);
        if (this.c != null && this.c != 0) {
            // jump to target [offset 3]
        }
        return 0;
        this.f = this.c;
        this.e = 1;
        if (1 != 1) {
            // jump to target [offset 14]
        }
        long var32 = this.c.d(this.d, 0, 1, 8);
        this.g = var32;
        this.e = 2;
        int var35 = this.d.b(this.f);
        if (var35 == null || var35 == 0) {
            // jump to target [offset 216]
        }
        if (var35 == 1) {
            // jump to target [offset 182]
        }
        if (var35 == 2) {
            // jump to target [offset 136]
        }
        if (var35 == 3) {
            // jump to target [offset 88]
        }
        if (var35 == 4) {
            // jump to target [offset 73]
        }
        if (var35 != 5) {
            // jump to target [offset 51]
        }
        if (var35 == null || var35 == 0) {
            // jump to target [offset 28]
        }
        if (var35 != null && var35 != 0) {
            // jump to target [offset 3]
        }
        new StringBuilder("Invalid float size: ");
        StringBuilder var61 = new StringBuilder("Invalid float size: ").append(this.g, 1);
        String var62 = new StringBuilder("Invalid float size: ").toString();
        a0 var63 = a0.a(var62, 0);
        throw var63;
        double var65 = this.d(var63, 3);
        this.d.f(this.f, var65, 0);
        this.e = 0;
        return 1;
        new StringBuilder("Invalid element type ");
        StringBuilder var70 = new StringBuilder("Invalid element type ").append(this.d);
        String var71 = new StringBuilder("Invalid element type ").toString();
        a0 var72 = a0.a(var71, 0);
        throw var72;
        this.d.e(this.f, 0, var72);
        this.e = 0;
        return "Invalid element type ";
        if (this.d > 0) {
            // jump to target [offset 17]
        }
        String var80 = a.f(var72, this.g);
        this.d.d(this.f, var80);
        this.e = 0;
        return "Invalid element type ";
        new StringBuilder("String element size: ");
        StringBuilder var85 = new StringBuilder("String element size: ").append(this.g, "Invalid element type ");
        String var86 = new StringBuilder("String element size: ").toString();
        a0 var87 = a0.a(var86, 0);
        throw var87;
        if (this.g > 0) {
            // jump to target [offset 17]
        }
        long var92 = this.e(var87, this.g);
        this.d.h(this.f, var92, 0);
        this.e = 0;
        return "Invalid element type ";
        new StringBuilder("Invalid integer size: ");
        StringBuilder var97 = new StringBuilder("Invalid integer size: ").append(this.g, "Invalid element type ");
        String var98 = new StringBuilder("Invalid integer size: ").toString();
        a0 var99 = a0.a(var98, 0);
        throw var99;
        long var101 = var99.getPosition();
        new a$b(this.f, this.g, r9, 0);
        this.b.push(new a$b(this.f, this.g, r9, 0));
        this.d.g(this.f, var101, r7, this.g, r9);
        this.e = 0;
        return "Invalid element type ";
        this.b.k("Invalid element type ");
        this.e = 0;
    }

    public void b(b p0) {
        this.d = p0;
        return;
    }

    public void reset() {
        this.e = 0;
        this.b.clear();
        this.c.e();
        return;
    }
}
