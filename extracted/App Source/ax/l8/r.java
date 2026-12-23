// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l8.r (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l8;

import ax.h9.b;
import ax.x0.d;

final class r implements s, a$f {

    private static final d n0;
    private s X;
    private boolean Y;
    private boolean Z;
    private final b q;

    static {
        new r$a();
        d var2 = a.e(20, new r$a());
        r.n0 = var2;
        return;
    }

    public r() {
        new Object();
        b var2 = b.a();
        new Object().q = var2;
        return;
    }

    private void a(s p0) {
        this.Z = 0;
        this.Y = 1;
        this.X = p0;
        return;
    }

    public static r c(s p0) {
        Object var1 = r.n0.b();
        var1.a(p0);
        return var1;
    }

    private void d() {
        this.X = 0;
        boolean var2 = r.n0.a(this);
        return;
    }

    public Class b() {
        Class var1 = this.X.b();
        return var1;
    }

    public void e() {
        this.q.c();
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 17]
        }
        this.Y = 0;
        if (this.Z == null || this.Z == 0) {
            // jump to target [offset 8]
        }
        this.recycle();
        return;
        new IllegalStateException("Already unlocked");
        throw new IllegalStateException("Already unlocked");
        throw new IllegalStateException("Already unlocked");
    }

    public Object get() {
        Object var1 = this.X.get();
        return var1;
    }

    public int getSize() {
        int var1 = this.X.getSize();
        return var1;
    }

    public b i() {
        return this.q;
    }

    public void recycle() {
        this.q.c();
        this.Z = 1;
        if (this.Y != null && this.Y != 0) {
            // jump to target [offset 13]
        }
        this.X.recycle();
        this.d();
        return;
        throw this.X;
    }
}
