// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c9.i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c9;

public class i implements c, b {

    private b X;
    private c Y;
    private boolean Z;
    private b q;

    public i(c p0) {
        new Object();
        new Object().Y = p0;
        return;
    }

    private boolean i() {
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 11]
        }
        boolean var4 = this.Y.a(this);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    private boolean k() {
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 11]
        }
        boolean var4 = this.Y.c(this);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    private boolean l() {
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 10]
        }
        boolean var4 = this.Y.b();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean a(b p0) {
        boolean var1 = this.i();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 18]
        }
        boolean var5 = p0.equals(this.q);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 10]
        }
        boolean var9 = this.b();
        if (var9 != null && var9 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean b() {
        boolean var1 = this.l();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 11]
        }
        boolean var5 = this.d();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public boolean c(b p0) {
        boolean var1 = this.k();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 20]
        }
        boolean var5 = p0.equals(this.q);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 10]
        }
        boolean var9 = this.q.d();
        if (var9 != null && var9 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void clear() {
        this.Z = 0;
        this.X.clear();
        this.q.clear();
        return;
    }

    public boolean d() {
        boolean var1 = this.q.d();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 13]
        }
        boolean var5 = this.X.d();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public void e(b p0) {
        boolean var1 = p0.equals(this.X);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 5]
        }
        this.Y.e(this);
        boolean var9 = this.X.h();
        if (var9 != null && var9 != 0) {
            // jump to target [offset 7]
        }
        this.X.clear();
        return;
    }

    public void f() {
        this.Z = 0;
        this.q.f();
        this.X.f();
        return;
    }

    public void g() {
        this.Z = 1;
        boolean var2 = this.X.isRunning();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 7]
        }
        this.X.g();
        if (this.Z == null || this.Z == 0) {
            // jump to target [offset 15]
        }
        boolean var10 = this.q.isRunning();
        if (var10 != null && var10 != 0) {
            // jump to target [offset 7]
        }
        this.q.g();
        return;
    }

    public boolean h() {
        boolean var1 = this.q.h();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 13]
        }
        boolean var5 = this.X.h();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public boolean isCancelled() {
        boolean var1 = this.q.isCancelled();
        return var1;
    }

    public boolean isRunning() {
        boolean var1 = this.q.isRunning();
        return var1;
    }

    public boolean j(b p0) {
        if ((p0 instanceof i) == null || (p0 instanceof i) == 0) {
            // jump to target [offset 36]
        }
        if (this.q != null && this.q != 0) {
            // jump to target [offset 5]
        }
        if (p0.q != null && p0.q != 0) {
            // jump to target [offset 26]
        }
        boolean var10 = this.q.j(p0.q);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 19]
        }
        if (this.X != null && this.X != 0) {
            // jump to target [offset 5]
        }
        if (p0.X != null && p0.X != 0) {
            // jump to target [offset 11]
        }
        boolean var20 = this.X.j(p0.X);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void m(b p0, b p1) {
        this.q = p0;
        this.X = p1;
        return;
    }

    public void recycle() {
        this.q.recycle();
        this.X.recycle();
        return;
    }
}
