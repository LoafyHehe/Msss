// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k9.h$g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k9;

import android.graphics.Path;

class h$g extends h$j {

    float b;
    float c;
    Path d;
    final h e;

    public h$g(h p0, float p1, float p2, Path p3) {
        this.e = p0;
        new h$j(p0, 0);
        new h$j(p0, 0).b = p1;
        new h$j(p0, 0).c = p2;
        new h$j(p0, 0).d = p3;
        return;
    }

    public boolean a(g$y0 p0) {
        if ((p0 instanceof g$z0) == null || (p0 instanceof g$z0) == 0) {
            // jump to target [offset 11]
        }
        h.g("Using <textPath> elements in a clip path is not supported.", new Object[0]);
        return 0;
        return 1;
    }

    public void b(String p0) {
        boolean var1 = h.b(this.e);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 34]
        }
        new Path();
        h$h var6 = h.c(this.e);
        int var7 = p0.length();
        var6.d.getTextPath(p0, 0, var7, this.b, this.c, new Path());
        this.d.addPath(new Path());
        h$h var10 = h.c(this.e);
        float var11 = var10.d.measureText(this.d);
        this.b = var11;
        return;
    }
}
