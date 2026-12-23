// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k2.j (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k2;

import java.nio.ByteBuffer;
import java.nio.ShortBuffer;

public final class j implements f {

    private final boolean b;
    private int c;
    private float d;
    private float e;
    private f$a f;
    private f$a g;
    private f$a h;
    private f$a i;
    private boolean j;
    private i k;
    private ByteBuffer l;
    private ShortBuffer m;
    private ByteBuffer n;
    private long o;
    private long p;
    private boolean q;

    public j() {
        new j(0);
        return;
    }

    public j(boolean p0) {
        new Object();
        new Object().d = 1065353216;
        new Object().e = 1065353216;
        new Object().f = f$a.e;
        new Object().g = f$a.e;
        new Object().h = f$a.e;
        new Object().i = f$a.e;
        new Object().l = f.a;
        ShortBuffer var9 = f.a.asShortBuffer();
        new Object().m = var9;
        new Object().n = f.a;
        new Object().c = -1;
        new Object().b = p0;
        return;
    }

    private boolean g() {
        float var1 = Math.abs(this.d);
        if (var1 >= 0) {
            // jump to target [offset 25]
        }
        float var5 = Math.abs(this.e);
        if (var5 >= 0) {
            // jump to target [offset 14]
        }
        if (this.g.a != this.f.a) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public ByteBuffer a() {
        if (this.k == null || this.k == 0) {
            // jump to target [offset 67]
        }
        int var4 = this.k.k();
        if (var4 <= 0) {
            // jump to target [offset 61]
        }
        int var8 = this.l.capacity();
        if (var8 >= var4) {
            // jump to target [offset 23]
        }
        ByteBuffer var12 = ByteBuffer.allocateDirect(var4);
        ByteOrder var13 = ByteOrder.nativeOrder();
        ByteBuffer var14 = var12.order(var13);
        this.l = var14;
        ShortBuffer var16 = var14.asShortBuffer();
        this.m = var16;
        Buffer var18 = this.l.clear();
        Buffer var19 = this.m.clear();
        this.k.j(this.m);
        this.p = this.p;
        Buffer var22 = this.l.limit(var4);
        this.n = this.l;
        this.n = f.a;
        return this.n;
    }

    public boolean b() {
        if (this.q == null || this.q == 0) {
            // jump to target [offset 14]
        }
        if (this.k == null || this.k == 0) {
            // jump to target [offset 8]
        }
        int var7 = this.k.k();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void c(ByteBuffer p0) {
        boolean var1 = p0.hasRemaining();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
        Object var6 = a.e(this.k);
        ShortBuffer var7 = p0.asShortBuffer();
        int var8 = p0.remaining();
        this.o = this.o;
        var6.t(var7);
        int var11 = p0.position();
        Buffer var12 = p0.position(var11);
        return;
    }

    public boolean d() {
        if (this.g.a == -1) {
            // jump to target [offset 14]
        }
        if (this.b != null && this.b != 0) {
            // jump to target [offset 8]
        }
        boolean var7 = this.g();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public f$a e(f$a p0) {
        if (p0.c != 2) {
            // jump to target [offset 24]
        }
        if (this.c != -1) {
            // jump to target [offset 4]
        }
        this.f = p0;
        new f$a(p0.a, p0.b, 2);
        this.g = new f$a(p0.a, p0.b, 2);
        this.j = 1;
        return new f$a(p0.a, p0.b, 2);
        new f$b(1);
        throw new f$b(1);
    }

    public void f() {
        if (this.k == null || this.k == 0) {
            // jump to target [offset 5]
        }
        this.k.s();
        this.q = 1;
        return;
    }

    public void flush() {
        boolean var1 = this.d();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 39]
        }
        this.h = this.f;
        this.i = this.g;
        if (this.j == null || this.j == 0) {
            // jump to target [offset 20]
        }
        new i(this.f.a, this.f.b, this.d, this.e, this.g.a);
        this.k = new i(this.f.a, this.f.b, this.d, this.e, this.g.a);
        if (this.k == null || this.k == 0) {
            // jump to target [offset 5]
        }
        this.k.i();
        this.n = f.a;
        this.o = 0L;
        this.p = 0L;
        this.q = 0;
        return;
    }

    public long h(long p0) {
        if (r4 < 0) {
            // jump to target [offset 51]
        }
        Object var4 = a.e(this.k);
        int var5 = var4.l();
        if (this.i.a != this.h.a) {
            // jump to target [offset 8]
        }
        long var9 = l0.r1(p0, r5, r6, r7, this.p, r9);
        return var9;
        long var11 = l0.r1(var9, this.h.a, var5, r3, this.p, r5);
        return var11;
        return this.d;
    }

    public void i(float p0) {
        if (0 <= 0) {
            // jump to target [offset 4]
        }
        a.a(0);
        if (this.e == null || this.e == 0) {
            // jump to target [offset 6]
        }
        this.e = p0;
        this.j = 1;
        return;
    }

    public void j(float p0) {
        if (0 <= 0) {
            // jump to target [offset 4]
        }
        a.a(0);
        if (this.d == null || this.d == 0) {
            // jump to target [offset 6]
        }
        this.d = p0;
        this.j = 1;
        return;
    }

    public void reset() {
        this.d = 1065353216;
        this.e = 1065353216;
        this.f = f$a.e;
        this.g = f$a.e;
        this.h = f$a.e;
        this.i = f$a.e;
        this.l = f.a;
        ShortBuffer var8 = f.a.asShortBuffer();
        this.m = var8;
        this.n = f.a;
        this.c = -1;
        this.j = 0;
        this.k = 0;
        this.o = 0L;
        this.p = 0L;
        this.q = 0;
        return;
    }
}
