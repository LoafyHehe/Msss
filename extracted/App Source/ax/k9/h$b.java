// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k9.h$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k9;

import java.util.List;

class h$b implements g$x {

    private List a;
    private float b;
    private float c;
    private h$c d;
    private boolean e;
    private boolean f;
    private int g;
    private boolean h;
    final h i;

    public h$b(h p0, g$w p1) {
        this.i = p0;
        new Object();
        new ArrayList();
        new Object().a = new ArrayList();
        new Object().d = 0;
        new Object().e = 0;
        new Object().f = 1;
        new Object().g = -1;
        if (p1 != null && p1 != 0) {
            // jump to target [offset 3]
        }
        p1.h(new Object());
        if (new Object().h == null || new Object().h == 0) {
            // jump to target [offset 28]
        }
        Object var16 = new Object().a.get(new Object().g);
        new Object().d.b(var16);
        Object var18 = new Object().a.set(new Object().g, new Object().d);
        new Object().h = 0;
        if (new Object().d == null || new Object().d == 0) {
            // jump to target [offset 7]
        }
        boolean var23 = new Object().a.add(new Object().d);
        return;
    }

    public void a(float p0, float p1, float p2, float p3) {
        this.d.a(p0, p1);
        boolean var2 = this.a.add(this.d);
        new h$c(this.i, p2, p3, r6, r7);
        this.d = new h$c(this.i, p2, p3, r6, r7);
        this.h = 0;
        return;
    }

    public void b(float p0, float p1) {
        if (this.h == null || this.h == 0) {
            // jump to target [offset 29]
        }
        Object var4 = this.a.get(this.g);
        this.d.b(var4);
        Object var6 = this.a.set(this.g, this.d);
        this.h = 0;
        if (this.d == null || this.d == 0) {
            // jump to target [offset 7]
        }
        boolean var11 = this.a.add(this.d);
        this.b = p0;
        this.c = p1;
        new h$c(this.i, p0, p1, 0, 0);
        this.d = new h$c(this.i, p0, p1, 0, 0);
        int var16 = this.a.size();
        this.g = var16;
        return;
    }

    public void c(float p0, float p1, float p2, float p3, float p4, float p5) {
        if (this.f != null && this.f != 0) {
            // jump to target [offset 6]
        }
        if (this.e == null || this.e == 0) {
            // jump to target [offset 16]
        }
        this.d.a(p0, p1);
        boolean var8 = this.a.add(this.d);
        this.e = 0;
        new h$c(this.i, p4, p5, r6, r7);
        this.d = new h$c(this.i, p4, p5, r6, r7);
        this.h = 0;
        return;
    }

    public void close() {
        boolean var1 = this.a.add(this.d);
        this.e(this.b, this.c);
        this.h = 1;
        return;
    }

    public void d(float p0, float p1, float p2, boolean p3, boolean p4, float p5, float p6) {
        this.e = 1;
        this.f = 0;
        h.f(this.d.a, this.d.b, p0, p1, p2, p3, p4, p5, p6, this);
        this.f = 1;
        this.h = 0;
        return;
    }

    public void e(float p0, float p1) {
        this.d.a(p0, p1);
        boolean var2 = this.a.add(this.d);
        new h$c(this.i, p0, p1, r6, r7);
        this.d = new h$c(this.i, p0, p1, r6, r7);
        this.h = 0;
        return;
    }

    public List f() {
        return this.a;
    }
}
