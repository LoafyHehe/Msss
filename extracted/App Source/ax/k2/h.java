// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k2.h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k2;

import java.nio.ByteBuffer;

public abstract class h implements f {

    protected f$a b;
    protected f$a c;
    private f$a d;
    private f$a e;
    private ByteBuffer f;
    private ByteBuffer g;
    private boolean h;

    public h() {
        new Object();
        new Object().f = f.a;
        new Object().g = f.a;
        new Object().d = f$a.e;
        new Object().e = f$a.e;
        new Object().b = f$a.e;
        new Object().c = f$a.e;
        return;
    }

    public ByteBuffer a() {
        this.g = f.a;
        return this.g;
    }

    public boolean b() {
        if (this.h == null || this.h == 0) {
            // jump to target [offset 10]
        }
        if (this.g != f.a) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean d() {
        if (this.e == f$a.e) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public final f$a e(f$a p0) {
        this.d = p0;
        f$a var2 = this.h(p0);
        this.e = var2;
        boolean var4 = this.d();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 5]
        }
        return this.e;
        return f$a.e;
    }

    public final void f() {
        this.h = 1;
        this.j();
        return;
    }

    public final void flush() {
        this.g = f.a;
        this.h = 0;
        this.b = this.d;
        this.c = this.e;
        this.i();
        return;
    }

    public final boolean g() {
        boolean var1 = this.g.hasRemaining();
        return var1;
    }

    public abstract f$a h(f$a p0);

    public void i() {
        return;
    }

    public void j() {
        return;
    }

    public void k() {
        return;
    }

    public final ByteBuffer l(int p0) {
        int var1 = this.f.capacity();
        if (var1 >= p0) {
            // jump to target [offset 17]
        }
        ByteBuffer var5 = ByteBuffer.allocateDirect(p0);
        ByteOrder var6 = ByteOrder.nativeOrder();
        ByteBuffer var7 = var5.order(var6);
        this.f = var7;
        Buffer var9 = this.f.clear();
        this.g = this.f;
        return this.f;
    }

    public final void reset() {
        this.g = f.a;
        this.h = 0;
        this.f = f.a;
        this.d = f$a.e;
        this.e = f$a.e;
        this.b = f$a.e;
        this.c = f$a.e;
        this.k();
        return;
    }
}
