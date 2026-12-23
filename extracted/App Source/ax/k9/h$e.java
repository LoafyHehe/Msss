// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k9.h$e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k9;

import android.graphics.Path;

class h$e extends h$f {

    private Path e;
    final h f;

    public h$e(h p0, Path p1, float p2, float p3) {
        this.f = p0;
        new h$f(p0, p2, p3);
        new h$f(p0, p2, p3).e = p1;
        return;
    }

    public void b(String p0) {
        boolean var1 = h.b(this.f);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 73]
        }
        h$h var5 = h.c(this.f);
        if (var5.b == null || var5.b == 0) {
            // jump to target [offset 27]
        }
        Canvas var9 = h.d(this.f);
        h$h var10 = h.c(this.f);
        var9.drawTextOnPath(p0, this.e, this.b, this.c, var10.d);
        h$h var12 = h.c(this.f);
        if (var12.c == null || var12.c == 0) {
            // jump to target [offset 28]
        }
        Canvas var16 = h.d(this.f);
        h$h var17 = h.c(this.f);
        var16.drawTextOnPath(p0, this.e, this.b, this.c, var17.e);
        h$h var19 = h.c(this.f);
        float var20 = var19.d.measureText(var17);
        this.b = var20;
        return;
    }
}
