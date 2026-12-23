// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k9.h$d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k9;

import android.graphics.Path;

class h$d implements g$x {

    Path a;
    float b;
    float c;
    final h d;

    public h$d(h p0, g$w p1) {
        this.d = p0;
        new Object();
        new Path();
        new Object().a = new Path();
        if (p1 != null && p1 != 0) {
            // jump to target [offset 3]
        }
        return;
        p1.h(new Object());
        return;
    }

    public void a(float p0, float p1, float p2, float p3) {
        this.a.quadTo(p0, p1, p2, p3);
        this.b = p2;
        this.c = p3;
        return;
    }

    public void b(float p0, float p1) {
        this.a.moveTo(p0, p1);
        this.b = p0;
        this.c = p1;
        return;
    }

    public void c(float p0, float p1, float p2, float p3, float p4, float p5) {
        this.a.cubicTo(p0, p1, p2, p3, p4, p5);
        this.b = p4;
        this.c = p5;
        return;
    }

    public void close() {
        this.a.close();
        return;
    }

    public void d(float p0, float p1, float p2, boolean p3, boolean p4, float p5, float p6) {
        h.f(this.b, this.c, p0, p1, p2, p3, p4, p5, p6, this);
        this.b = p5;
        this.c = p6;
        return;
    }

    public void e(float p0, float p1) {
        this.a.lineTo(p0, p1);
        this.b = p0;
        this.c = p1;
        return;
    }

    public Path f() {
        return this.a;
    }
}
