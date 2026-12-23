// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.y0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import ax.g3.b;
import ax.j2.h;
import ax.m2.a0;
import ax.p2.g;
import java.nio.ByteBuffer;

class y0 {

    private final b a;
    private final int b;
    private final a0 c;
    private y0$a d;
    private y0$a e;
    private y0$a f;
    private long g;

    public y0(b p0) {
        super();
        this.a = p0;
        int var1 = p0.e();
        this.b = var1;
        a0 var2 = new a0(32);
        this.c = var2;
        y0$a var3 = new y0$a(0L, var1);
        this.d = var3;
        this.e = var3;
        this.f = var3;
        return;
    }

    private void a(y0$a p0) {
        if (p0.c == null) {
            return;
        }
        this.a.d(p0);
        y0$a var1 = p0.b();
        return;
    }

    private static y0$a d(y0$a p0, long p1) {
        if (Long.compare(p1, p0.b) >= 0) {
            continue;
        }
        return p0;
    }

    private void g(int p0) {
        this.g = (this.g + ((long) p0));
        if (Long.compare((this.g + ((long) p0)), this.f.b) == 0) {
            this.f = this.f.d;
        }
        return;
    }

    private int h(int p0) {
        if (this.f.c == null) {
            a var1 = this.a.a();
            y0$a var2 = new y0$a(this.f.b, this.b);
            this.f.c(var1, var2);
        }
        int var3 = Math.min(p0, ((int) (this.f.b - this.g)));
        return var3;
    }

    private static y0$a i(y0$a p0, long p1, ByteBuffer p2, int p3) {
        y0$a var1 = y0.d(p0, p1);
        if (p3 > 0) {
            int var2 = Math.min(p3, ((int) (var1.b - p1)));
            int var3 = var1.e(p1);
            ByteBuffer var4 = p2.put(var1.c.a, var3, var2);
            if (Long.compare((p1 + ((long) var2)), var1.b) != 0) { continue; }
            continue;
        }
        return var1;
    }

    private static y0$a j(y0$a p0, long p1, byte[] p2, int p3) {
        y0$a var1 = y0.d(p0, p1);
        if (p3 > 0) {
            int var2 = Math.min(p3, ((int) (var1.b - p1)));
            int var3 = var1.e(p1);
            System.arraycopy(var1.c.a, var3, p2, (p3 - p3), var2);
            if (Long.compare((p1 + ((long) var2)), var1.b) != 0) { continue; }
            continue;
        }
        return var1;
    }

    private static y0$a k(y0$a p0, g p1, a1$b p2, a0 p3) {
        p3.X(1);
        byte[] var1 = p3.f();
        y0$a var2 = y0.j(p0, p2.b, var1, 1);
        byte[] var3 = p3.f();
        if ((var3[0] & 128) == 0) {
        }
        if (p1.Y.a == null) {
            p1.Y.a = new byte[16];
        } else {
            Arrays.fill(p1.Y.a, 0);
        }
        y0$a var4 = y0.j(var2, (p2.b + 1L), p1.Y.a, (var3[0] & 127));
        if (false) {
            p3.X(2);
            byte[] var5 = p3.f();
            y0$a var6 = y0.j(var4, ((p2.b + 1L) + ((long) (var3[0] & 127))), var5, 2);
            int var7 = p3.U();
        }
        if (p1.Y.d != null) {
            if (p1.Y.d.length >= 1) {
            }
        }
        continue;
        if (p1.Y.e != null) {
            if (p1.Y.e.length >= 1) {
            }
        }
        continue;
        if (false) {
            p3.X((1 * 6));
            byte[] var8 = p3.f();
            y0$a var9 = y0.j(var4, ((p2.b + 1L) + ((long) (var3[0] & 127))), var8, (1 * 6));
            p3.b0(0);
            if (0 >= 1) { break; }
            int var10 = p3.U();
            p1.Y.d[0] = var10;
            int var11 = p3.Q();
            p1.Y.e[0] = var11;
            continue;
        }
        p1.Y.d[0] = 0;
        p1.Y.e[0] = (p2.a - ((int) (((p2.b + 1L) + ((long) (var3[0] & 127))) - p2.b)));
        Object var12 = l0.i(p2.c);
        p1.Y.c(1, p1.Y.d, p1.Y.e, var12.b, p1.Y.a, var12.a, var12.c, var12.d);
        p2.b = (p2.b + ((long) ((int) (((p2.b + 1L) + ((long) (var3[0] & 127))) - p2.b))));
        p2.a = (p2.a - ((int) (((p2.b + 1L) + ((long) (var3[0] & 127))) - p2.b)));
        return var4;
    }

    private static y0$a l(y0$a p0, g p1, a1$b p2, a0 p3) {
        boolean var1 = p1.w();
        if (var1) {
            y0$a var2 = y0.k(p0, p1, p2, p3);
        }
        boolean var3 = p1.m();
        if (var3) {
            p3.X(4);
            byte[] var4 = p3.f();
            y0$a var5 = y0.j(var2, p2.b, var4, 4);
            int var6 = p3.Q();
            p2.b = (p2.b + 4L);
            p2.a = (p2.a - 4);
            p1.u(var6);
            y0$a var7 = y0.i(var5, p2.b, p1.Z, var6);
            p2.b = (p2.b + ((long) var6));
            p2.a = (p2.a - var6);
            p1.y((p2.a - var6));
            y0$a var8 = y0.i(var7, p2.b, p1.p0, p2.a);
            return var8;
        }
        p1.u(p2.a);
        y0$a var9 = y0.i(var2, p2.b, p1.Z, p2.a);
        return var9;
    }

    public void b(long p0) {
        if (Long.compare(p0, -1L) != 0) {
            if (Long.compare(p0, this.d.b) >= 0) {
                this.a.c(this.d.c);
                y0$a var1 = this.d.b();
                this.d = var1;
                continue;
            }
            if (Long.compare(this.e.a, this.d.a) < 0) {
                this.e = this.d;
            }
        }
        return;
    }

    public void c(long p0) {
        if (Long.compare(p0, this.g) > 0) {
        }
        a.a(false);
        this.g = p0;
        if (Long.compare(p0, 0L) != 0) {
            if (Long.compare(p0, this.d.a) != 0) {
                if (Long.compare(this.g, this.d.b) > 0) {
                    continue;
                }
                Object var1 = a.e(this.d.d);
                this.a(var1);
                y0$a var2 = new y0$a(this.d.b, this.b);
                this.d.d = var2;
                if (Long.compare(this.g, this.d.b) == 0) {
                }
                this.f = var2;
                if (this.e == var1) {
                    this.e = var2;
                }
                return;
            }
        }
        this.a(this.d);
        y0$a var3 = new y0$a(this.g, this.b);
        this.d = var3;
        this.e = var3;
        this.f = var3;
        return;
    }

    public long e() {
        return this.g;
    }

    public void f(g p0, a1$b p1) {
        y0$a var1 = y0.l(this.e, p0, p1, this.c);
        return;
    }

    public void m(g p0, a1$b p1) {
        y0$a var1 = y0.l(this.e, p0, p1, this.c);
        this.e = var1;
        return;
    }

    public void n() {
        this.a(this.d);
        this.d.d(0L, this.b);
        this.e = this.d;
        this.f = this.d;
        this.g = 0L;
        this.a.b();
        return;
    }

    public void o() {
        this.e = this.d;
        return;
    }

    public int p(h p0, int p1, boolean p2) {
        int var1 = this.h(p1);
        int var2 = this.f.e(this.g);
        int var3 = p0.read(this.f.c.a, var2, var1);
        if (var3 == -1) {
            if (p2) {
                return -1;
            }
            b.i();
            return 0;
        }
        this.g(var3);
        return var3;
    }

    public void q(a0 p0, int p1) {
        if (p1 > 0) {
            int var1 = this.h(p1);
            int var2 = this.f.e(this.g);
            p0.q(this.f.c.a, var2, var1);
            this.g(var1);
            continue;
        }
        return;
    }
}
