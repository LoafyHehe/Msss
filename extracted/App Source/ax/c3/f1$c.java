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
        super();
        long var1 = y.a();
        this.a = var1;
        this.b = p0;
        x var2 = new x(p1);
        this.c = var2;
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
        long var1 = this.c.b(this.b);
        if (0 != -1) {
            long var2 = this.c.o();
            if (this.d == null) {
                this.d = new byte[1024];
            } else {
                if (((int) var2) == this.d.length) {
                    byte[] var4 = Arrays.copyOf(this.d, (this.d.length * 2));
                    this.d = var4;
                }
                int var5 = this.c.read(var4, ((int) var2), (var4.length - ((int) var2)));
                continue;
                i.a(this.c);
                return;
            }
        }
        i.a(this.c);
        throw var3;
    }

    public void c() {
        return;
    }
}
