// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k9.h$h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k9;

import android.graphics.Paint;

class h$h {

    g$e0 a;
    boolean b;
    boolean c;
    Paint d;
    Paint e;
    g$b f;
    g$b g;
    boolean h;
    final h i;

    public h$h(h p0) {
        this.i = p0;
        new Object();
        new Paint();
        new Object().d = new Paint();
        new Paint().setFlags(193);
        new Object().d.setHinting(0);
        new Object().d.setStyle(Paint$Style.FILL);
        Typeface var8 = new Object().d.setTypeface(Typeface.DEFAULT);
        new Paint();
        new Object().e = new Paint();
        new Paint().setFlags(193);
        new Object().e.setHinting(0);
        new Object().e.setStyle(Paint$Style.STROKE);
        Typeface var14 = new Object().e.setTypeface(Typeface.DEFAULT);
        g$e0 var15 = g$e0.a();
        new Object().a = var15;
        return;
    }

    public h$h(h p0, h$h p1) {
        this.i = p0;
        new Object();
        new Object().b = p1.b;
        new Object().c = p1.c;
        new Paint(p1.d);
        new Object().d = new Paint(p1.d);
        new Paint(p1.e);
        new Object().e = new Paint(p1.e);
        if (p1.f == null || p1.f == 0) {
            // jump to target [offset 9]
        }
        new g$b(p1.f);
        new Object().f = new g$b(p1.f);
        if (p1.g == null || p1.g == 0) {
            // jump to target [offset 9]
        }
        new g$b(p1.g);
        new Object().g = new g$b(p1.g);
        new Object().h = p1.h;
        Object var20 = p1.a.clone();
        new Object().a = var20;
        return;
        int var23 = Log.e("SVGAndroidRenderer", "Unexpected clone error", var20);
        g$e0 var24 = g$e0.a();
        new Object().a = var24;
        return;
    }
}
