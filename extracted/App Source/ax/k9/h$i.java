// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k9.h$i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k9;

import android.graphics.RectF;

class h$i extends h$j {

    float b;
    float c;
    RectF d;
    final h e;

    public h$i(h p0, float p1, float p2) {
        this.e = p0;
        new h$j(p0, 0);
        new RectF();
        new h$j(p0, 0).d = new RectF();
        new h$j(p0, 0).b = p1;
        new h$j(p0, 0).c = p2;
        return;
    }

    public boolean a(g$y0 p0) {
        if ((p0 instanceof g$z0) == null || (p0 instanceof g$z0) == 0) {
            // jump to target [offset 64]
        }
        g$n0 var4 = p0.a.r(p0.o);
        if (var4 != null && var4 != 0) {
            // jump to target [offset 14]
        }
        array[idx] = p0.o;
        h.e("TextPath path reference '%s' not found", new Object[1]);
        return 0;
        new h$d(this.e, "TextPath path reference '%s' not found".o);
        Path var12 = new h$d(this.e, "TextPath path reference '%s' not found".o).f();
        if ("TextPath path reference '%s' not found".n == null || "TextPath path reference '%s' not found".n == 0) {
            // jump to target [offset 5]
        }
        var12.transform("TextPath path reference '%s' not found".n);
        new RectF();
        var12.computeBounds(new RectF(), 1);
        this.d.union(new RectF());
        return 0;
        return 1;
    }

    public void b(String p0) {
        boolean var1 = h.b(this.e);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 40]
        }
        new Rect();
        h$h var6 = h.c(this.e);
        int var7 = p0.length();
        var6.d.getTextBounds(p0, 0, var7, new Rect());
        new RectF(new Rect());
        new RectF(new Rect()).offset(this.b, this.c);
        this.d.union(new RectF(new Rect()));
        h$h var12 = h.c(this.e);
        float var13 = var12.d.measureText(p0);
        this.b = var13;
        return;
    }
}
