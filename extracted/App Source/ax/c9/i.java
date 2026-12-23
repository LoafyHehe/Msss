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
        super();
        this.Y = p0;
        return;
    }

    private boolean i() {
        if (this.Y != null) {
            boolean var1 = this.Y.a(this);
            if (var1) {
            } else {
                return false;
            }
        }
        return true;
    }

    private boolean k() {
        if (this.Y != null) {
            boolean var1 = this.Y.c(this);
            if (var1) {
            } else {
                return false;
            }
        }
        return true;
    }

    private boolean l() {
        if (this.Y != null) {
            boolean var1 = this.Y.b();
            if (var1) {
                return true;
            }
        }
        return false;
    }

    public boolean a(b p0) {
        boolean var1 = this.i();
        if (var1) {
            boolean var2 = p0.equals(this.q);
            if (var2) {
                boolean var3 = this.b();
                if (!var3) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean b() {
        boolean var1 = this.l();
        if (!var1) {
            boolean var2 = this.d();
            if (var2) {
            } else {
                return false;
            }
        }
        return true;
    }

    public boolean c(b p0) {
        boolean var1 = this.k();
        if (var1) {
            boolean var2 = p0.equals(this.q);
            if (!var2) {
                boolean var3 = this.q.d();
                if (var3) { break; }
            }
            return true;
        }
        return false;
    }

    public void clear() {
        this.Z = false;
        this.X.clear();
        this.q.clear();
        return;
    }

    public boolean d() {
        boolean var1 = this.q.d();
        if (!var1) {
            boolean var2 = this.X.d();
            if (var2) {
            } else {
                return false;
            }
        }
        return true;
    }

    public void e(b p0) {
        boolean var1 = p0.equals(this.X);
        if (var1) {
        } else {
            if (this.Y != null) {
                this.Y.e(this);
            }
            boolean var2 = this.X.h();
            if (!var2) {
                this.X.clear();
            }
        }
        return;
    }

    public void f() {
        this.Z = false;
        this.q.f();
        this.X.f();
        return;
    }

    public void g() {
        this.Z = true;
        boolean var1 = this.X.isRunning();
        if (!var1) {
            this.X.g();
        }
        if (this.Z) {
            boolean var2 = this.q.isRunning();
            if (!var2) {
                this.q.g();
            }
        }
        return;
    }

    public boolean h() {
        boolean var1 = this.q.h();
        if (!var1) {
            boolean var2 = this.X.h();
            if (var2) {
            } else {
                return false;
            }
        }
        return true;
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
        if ((p0 instanceof i)) {
            if (this.q == null) {
                if (p0.q != null) { break; }
            } else {
                boolean var1 = this.q.j(p0.q);
                if (!var1) { break; }
            }
            if (this.X == null) {
                if (p0.X != null) { break; }
            } else {
                boolean var2 = this.X.j(p0.X);
                if (!var2) { break; }
            }
            return true;
        }
        return false;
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
