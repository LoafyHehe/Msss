// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k9.h$k (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k9;

class h$k extends h$j {

    float b;
    final h c;

    private h$k(h p0) {
        this.c = p0;
        new h$j(p0, 0);
        new h$j(p0, 0).b = 0;
        return;
    }

    public h$k(h p0, h$a p1) {
        new h$k(p0);
        return;
    }

    public void b(String p0) {
        h$h var1 = h.c(this.c);
        float var2 = var1.d.measureText(p0);
        this.b = var2;
        return;
    }
}
