// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k9.h$f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k9;

class h$f extends h$j {

    float b;
    float c;
    final h d;

    public h$f(h p0, float p1, float p2) {
        this.d = p0;
        new h$j(p0, 0);
        new h$j(p0, 0).b = p1;
        new h$j(p0, 0).c = p2;
        return;
    }

    public void b(String p0) {
        h.a("TextSequence render", new Object[0]);
        boolean var2 = h.b(this.d);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 64]
        }
        h$h var6 = h.c(this.d);
        if (var6.b == null || var6.b == 0) {
            // jump to target [offset 23]
        }
        Canvas var10 = h.d(this.d);
        h$h var11 = h.c(this.d);
        var10.drawText(p0, this.b, this.c, var11.d);
        h$h var13 = h.c(this.d);
        if (var13.c == null || var13.c == 0) {
            // jump to target [offset 23]
        }
        Canvas var17 = h.d(this.d);
        h$h var18 = h.c(this.d);
        var17.drawText(p0, this.b, this.c, var18.e);
        h$h var20 = h.c(this.d);
        float var21 = var20.d.measureText(p0);
        this.b = var21;
        return;
    }
}
