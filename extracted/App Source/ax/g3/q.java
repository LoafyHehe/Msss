// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g3.q (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g3;

import java.util.ArrayList;
import java.util.Comparator;

public class q {

    private static final Comparator h;
    private static final Comparator i;
    private final int a;
    private final ArrayList b;
    private final q$b[] c;
    private int d;
    private int e;
    private int f;
    private int g;

    static {
        new Object();
        q.h = new Object();
        new Object();
        q.i = new Object();
        return;
    }

    public q(int p0) {
        new Object();
        new Object().a = p0;
        new Object().c = new q$b[5];
        new ArrayList();
        new Object().b = new ArrayList();
        new Object().d = -1;
        return;
    }

    public static int a(q$b p0, q$b p1) {
        int var1 = q.h(p0, p1);
        return var1;
    }

    public static int b(q$b p0, q$b p1) {
        int var1 = q.g(p0, p1);
        return var1;
    }

    private void d() {
        if (this.d == 1) {
            // jump to target [offset 11]
        }
        Collections.sort(this.b, q.h);
        this.d = 1;
        return;
    }

    private void e() {
        if (this.d == null || this.d == 0) {
            // jump to target [offset 12]
        }
        Collections.sort(this.b, q.i);
        this.d = 0;
        return;
    }

    private static int g(q$b p0, q$b p1) {
        return p0.a;
    }

    private static int h(q$b p0, q$b p1) {
        int var1 = Float.compare(p0.c, p1.c);
        return var1;
    }

    public void c(int p0, float p1) {
        this.d();
        if (this.g <= 0) {
            // jump to target [offset 11]
        }
        this.g = this.g;
        new q$b(0);
        this.e = r2;
        new q$b(0).a = this.e;
        new q$b(0).b = p0;
        new q$b(0).c = p1;
        boolean var11 = this.b.add(new q$b(0));
        this.f = this.f;
        if (this.f <= this.a) {
            // jump to target [offset 49]
        }
        Object var16 = this.b.get(0);
        if (var16.b > this.f) {
            // jump to target [offset 26]
        }
        this.f = this.f;
        Object var21 = this.b.remove(0);
        if (this.g >= 5) {
            // jump to target [offset -33]
        }
        this.g = var16.b;
        array[idx] = var16;
        var16.b = var16.b;
        this.f = this.f;
        return;
    }

    public float f(float p0) {
        this.e();
        int var2 = this.b.size();
        if (0 >= var2) {
            // jump to target [offset 22]
        }
        Object var6 = this.b.get(0);
        if (var6.b < 0) {
            // jump to target [offset 5]
        }
        return var6.c;
        boolean var11 = var6.b.isEmpty();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 5]
        }
        return 2143289344;
        Object var16 = d.o(this.b, 1);
        return var16.c;
    }

    public void i() {
        this.b.clear();
        this.d = -1;
        this.e = 0;
        this.f = 0;
        return;
    }
}
