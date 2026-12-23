// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l8.f$d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l8;

import ax.i8.h;
import ax.i8.j;
import ax.i8.l;

class f$d {

    private h a;
    private l b;
    private r c;

    public f$d() {
        new Object();
        return;
    }

    public void a() {
        this.a = 0;
        this.b = 0;
        this.c = 0;
        return;
    }

    public void b(f$e p0, j p1) {
        Trace.beginSection("DecodeJob.encode");
        a var2 = p0.a();
        new c(this.b, this.c, p1);
        var2.b(this.a, new c(this.b, this.c, p1));
        this.c.e();
        Trace.endSection();
        return;
        this.c.e();
        Trace.endSection();
        throw this.c;
    }

    public boolean c() {
        if (this.c == null || this.c == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void d(h p0, l p1, r p2) {
        this.a = p0;
        this.b = p1;
        this.c = p2;
        return;
    }
}
