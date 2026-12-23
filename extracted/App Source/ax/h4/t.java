// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.h4.t (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.h4;

import ax.j2.h;
import ax.j2.s;
import ax.k3.m0;
import ax.m2.a0;

final class t implements m0 {

    private final m0 a;
    private final q$a b;
    private final c c;
    private final a0 d;
    private int e;
    private int f;
    private byte[] g;
    private q h;
    private s i;
    private boolean j;

    public t(m0 p0, q$a p1) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new c();
        new Object().c = new c();
        new Object().e = 0;
        new Object().f = 0;
        new Object().g = l0.f;
        new a0();
        new Object().d = new a0();
        return;
    }

    public static void h(t p0, long p1, int p2, d p3) {
        p0.j(p1, r2, p2, p3);
        return;
    }

    private void i(int p0) {
        if (this.g < p0) {
            // jump to target [offset 3]
        }
        return;
        int var5 = Math.max(this.e, p0);
        if (var5 > r2) {
            // jump to target [offset 4]
        }
        System.arraycopy(this.g, this.e, new byte[this.g], 0, this.f);
        this.e = 0;
        this.f = this.f;
        this.g = new byte[this.g];
        return;
    }

    private void j(long p0, int p1, d p2) {
        this.k(p2, p0, r2, p1);
        return;
    }

    private void k(d p0, long p1, int p2) {
        Object var1 = a.i(this.i);
        byte[] var2 = this.c.a(p0.a, p0.c, r3);
        this.d.Y(var2);
        this.a.g(this.d, r3);
        if (r7 != null && r7 != 0) {
            // jump to target [offset 16]
        }
        if (this.i != null && this.i != 0) {
            // jump to target [offset 4]
        }
        a.g(0);
        if (r7 != null && r7 != 0) {
            // jump to target [offset 4]
        }
        this.a.d(p1, this.i.t, r4, 9223372036854775807L, 0, 0);
        return;
    }

    public void a(s p0) {
        Object var1 = a.e(p0.o);
        int var2 = z.k(p0.o);
        if (var2 != 3) {
            // jump to target [offset 4]
        }
        a.a(0);
        boolean var7 = p0.equals(this.i);
        if (var7 != null && var7 != 0) {
            // jump to target [offset 22]
        }
        this.i = p0;
        boolean var12 = this.b.a(p0);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 9]
        }
        q var16 = this.b.c(p0);
        this.h = 0;
        if (this.h != null && this.h != 0) {
            // jump to target [offset 6]
        }
        this.a.a(p0);
        return;
        s$b var23 = p0.b();
        s$b var24 = var23.y0("application/x-media3-cues");
        s$b var25 = var24.U(p0.o);
        s$b var26 = var25.C0(9223372036854775807L, r3);
        int var27 = this.b.b(p0);
        s$b var28 = var26.Y(var27);
        s var29 = var28.P();
        this.a.a(var29);
        return;
    }

    public int b(h p0, int p1, boolean p2, int p3) {
        if (this.h != null && this.h != 0) {
            // jump to target [offset 9]
        }
        int var4 = this.a.b(p0, p1, p2, p3);
        return var4;
        this.i(p1);
        int var7 = var4.read(this.g, this.f, p1);
        if (var7 != -1) {
            // jump to target [offset 10]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 3]
        }
        return -1;
        b.i();
        return 0;
        this.f = this.f;
        return 0;
    }

    public final void c(long p0) {
        return;
    }

    public void d(long p0, int p1, int p2, int p3, m0$a p4) {
        if (this.h != null && this.h != 0) {
            // jump to target [offset 13]
        }
        this.a.d(p0, r3, p1, p2, p3, p4);
        return;
        if (p4 != null && p4 != 0) {
            // jump to target [offset 4]
        }
        a.b(0, "DRM on subtitles is not supported");
        q$b var10 = q$b.b();
        new s(this, p0, r3, p1);
        this.h.b(this.g, p1, p2, var10, new s(this, p0, r3, p1));
        if (this.j == null || this.j == 0) {
            // jump to target [offset 21]
        }
        s.i("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", this.h);
        this.e = p1;
        if (p1 != this.f) {
            // jump to target [offset 6]
        }
        this.e = 0;
        this.f = 0;
        return;
        throw this.f;
    }

    public final int e(h p0, int p1, boolean p2) {
        int var1 = this.b(p0, p1, p2, 0);
        return var1;
    }

    public void f(a0 p0, int p1, int p2) {
        if (this.h != null && this.h != 0) {
            // jump to target [offset 8]
        }
        this.a.f(p0, p1, p2);
        return;
        this.i(p1);
        p0.q(this.g, this.f, p1);
        this.f = this.f;
        return;
    }

    public final void g(a0 p0, int p1) {
        this.f(p0, p1, 0);
        return;
    }

    public void l(boolean p0) {
        this.j = p0;
        return;
    }
}
