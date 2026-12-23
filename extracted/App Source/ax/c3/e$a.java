// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.e$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import ax.p2.g;
import ax.s2.p;

final class e$a implements b1 {

    public final b1 a;
    private boolean b;
    final e c;

    public e$a(e p0, b1 p1) {
        this.c = p0;
        super();
        this.a = p1;
        return;
    }

    public void a() {
        this.a.a();
        return;
    }

    public int b(long p0) {
        boolean var1 = this.c.s();
        if (var1) {
            return -3;
        }
        int var2 = this.a.b(p0);
        return var2;
    }

    public int c(p p0, g p1, int p2) {
        boolean var1 = this.c.s();
        if (var1) {
            return -3;
        }
        if (this.b) {
            p1.s(4);
            return -4;
        }
        long var2 = this.c.d();
        int var3 = this.a.c(p0, p1, p2);
        if (var3 == -5) {
            Object var4 = a.e(p0.b);
            if (var4.J == 0) {
                if (var4.K == 0) { break; }
            }
            if (Long.compare(this.c.n0, 0L) != 0) {
            }
            if (Long.compare(this.c.o0, -9223372036854775808L) == 0) {
            }
            s$b var5 = var4.b();
            s$b var6 = var5.d0(0);
            s$b var7 = var6.e0(var4.K);
            s var8 = var7.P();
            p0.b = var8;
            return -5;
        }
        if (Long.compare(this.c.o0, -9223372036854775808L) != 0) {
            if (var3 == -4) {
                if (Long.compare(p1.o0, this.c.o0) >= 0) { break; }
            }
            if (var3 == -3) {
                if (Long.compare(var2, -9223372036854775808L) == 0) {
                    if (!p1.n0) {
                        p1.j();
                        p1.s(4);
                        this.b = true;
                        return -4;
                    }
                }
            }
        }
        return var3;
    }

    public void d() {
        this.b = false;
        return;
    }

    public boolean isReady() {
        boolean var1 = this.c.s();
        if (!var1) {
            boolean var2 = this.a.isReady();
            if (var2) {
                return true;
            }
        }
        return false;
    }
}
