// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.f1$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import ax.o2.f;
import ax.o2.j;
import ax.o2.x;

final class f1$c implements m$e {

    public final long a;
    public final j b;
    private final x c;
    private byte[] d;

    public f1$c(j p0, f p1) {
        new Object();
        long var2 = y.a();
        new Object().a = var2;
        new Object().b = p0;
        new x(p1);
        new Object().c = new x(p1);
        return;
    }

    public static x a(f1$c p0) {
        return p0.c;
    }

    public static byte[] d(f1$c p0) {
        return p0.d;
    }

    public void b() {
        this.c.r();
        long var2 = this.c.b(this.b);
        if (0 == -1) {
            // jump to target [offset 41]
        }
        long var6 = this.c.o();
        if (this.d != null && this.d != 0) {
            // jump to target [offset 11]
        }
        this.d = new byte[1024];
        if (this.c != -1) {
            // jump to target [offset 11]
        }
        byte[] var14 = Arrays.copyOf(new byte[1024], -1);
        this.d = var14;
        int var16 = this.c.read(var14, this.c, r3);
        i.a(this.c);
        return;
        i.a(this.c);
        throw var16;
    }

    public void c() {
        return;
    }
}
