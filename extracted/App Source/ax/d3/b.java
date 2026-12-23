// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d3.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d3;

import android.net.Uri;
import ax.j2.s;
import ax.o2.f;
import ax.o2.j;
import ax.o2.x;
import java.util.Map;

public abstract class b implements m$e {

    public final long a;
    public final j b;
    public final int c;
    public final s d;
    public final int e;
    public final Object f;
    public final long g;
    public final long h;
    protected final x i;

    public b(f p0, j p1, int p2, s p3, int p4, Object p5, long p6, long p7) {
        super();
        x var1 = new x(p0);
        this.i = var1;
        Object var2 = a.e(p1);
        this.b = var2;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        this.f = p5;
        this.g = p6;
        this.h = p7;
        long var3 = y.a();
        this.a = var3;
        return;
    }

    public final long a() {
        long var1 = this.i.o();
        return var1;
    }

    public final long d() {
        return (this.h - this.g);
    }

    public final Map e() {
        Map var1 = this.i.q();
        return var1;
    }

    public final Uri f() {
        Uri var1 = this.i.p();
        return var1;
    }
}
