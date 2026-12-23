// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c5.s (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c5;

import android.view.MotionEvent;

final class s extends r {

    private final o Z;
    private final u n0;
    private final w o0;
    private final j p0;
    private boolean q0;
    private boolean r0;

    public s(i0 p0, p p1, o p2, u p3, w p4, j p5) {
        super(p0, p1, p5);
        if (p2 != null) {
        } else {
        }
        t0.b(false);
        if (p3 != null) {
        } else {
        }
        t0.b(false);
        if (p4 != null) {
        }
        t0.b(true);
        this.Z = p2;
        this.n0 = p3;
        this.o0 = p4;
        this.p0 = p5;
        return;
    }

    private void h(MotionEvent p0, o$a p1) {
        boolean var1 = this.q.j();
        if (!var1) {
            int var2 = Log.e("MouseInputHandler", "Call to onItemClick w/o selection.");
            return;
        }
        if (p1 != null) {
        } else {
        }
        t0.b(false);
        boolean var3 = this.g(p0);
        if (var3) {
            this.a(p1);
            return;
        }
        boolean var4 = this.f(p0, p1);
        if (var4) {
            boolean var5 = this.q.d();
        }
        Object var6 = p1.b();
        boolean var7 = this.q.l(var6);
        if (var7) {
            Object var8 = p1.b();
            boolean var9 = this.q.e(var8);
            if (var9) {
                this.p0.a();
            }
            return;
        }
        this.j(p1, p0);
        return;
    }

    private boolean i(MotionEvent p0) {
        boolean var1 = this.Z.f(p0);
        if (var1) {
            o$a var2 = this.Z.a(p0);
            if (var2 != null) {
                Object var3 = var2.b();
                boolean var4 = this.q.l(var3);
                if (!var4) {
                    boolean var5 = this.q.d();
                    boolean var6 = this.e(var2);
                }
            }
        }
        boolean var7 = this.n0.onContextClick(p0);
        return var7;
    }

    private void j(o$a p0, MotionEvent p1) {
        boolean var1 = p0.e(p1);
        if (!var1) {
            boolean var2 = q.j(p1);
            if (var2) {
            } else {
                boolean var3 = this.b(p0);
                return;
            }
        }
        boolean var4 = this.e(p0);
        return;
    }

    public boolean onDoubleTap(MotionEvent p0) {
        this.q0 = false;
        boolean var1 = this.Z.f(p0);
        if (!var1) {
            return false;
        }
        boolean var2 = q.p(p0);
        if (var2) {
            return false;
        }
        o$a var3 = this.Z.a(p0);
        if (var3 != null) {
            boolean var4 = this.o0.a(var3, p0);
            if (var4) {
                return true;
            }
        }
        return false;
    }

    public boolean onDown(MotionEvent p0) {
        boolean var1 = q.h(p0);
        if (var1) {
            boolean var2 = q.m(p0);
            if (var2) { break; }
        }
        boolean var3 = q.n(p0);
        if (var3) {
            this.r0 = true;
            boolean var4 = this.i(p0);
            return var4;
        }
        return false;
    }

    public boolean onScroll(MotionEvent p0, MotionEvent p1, float p2, float p3) {
        boolean var1 = q.q(p1);
        return (var1 ^ var1);
    }

    public boolean onSingleTapConfirmed(MotionEvent p0) {
        if (this.q0) {
            this.q0 = false;
            return false;
        }
        boolean var1 = this.q.j();
        if (var1) {
            return false;
        }
        boolean var2 = this.Z.e(p0);
        if (!var2) {
            return false;
        }
        boolean var3 = q.p(p0);
        if (var3) {
            return false;
        }
        o$a var4 = this.Z.a(p0);
        if (var4 != null) {
            boolean var5 = var4.c();
            if (!var5) {
            } else {
                boolean var6 = this.p0.d();
                if (var6) {
                    boolean var7 = q.o(p0);
                    if (var7) {
                        int var8 = this.p0.c();
                        this.q.q(var8);
                        int var9 = var4.a();
                        this.q.g(var9);
                    } else {
                        this.j(var4, p0);
                    }
                }
                return true;
            }
        }
        return false;
    }

    public boolean onSingleTapUp(MotionEvent p0) {
        if (this.r0) {
            this.r0 = false;
            return false;
        }
        boolean var1 = this.Z.f(p0);
        if (!var1) {
            boolean var2 = this.q.d();
            this.p0.a();
            return false;
        }
        boolean var3 = q.p(p0);
        if (var3) {
            return false;
        }
        boolean var4 = this.q.j();
        if (var4) {
            o$a var5 = this.Z.a(p0);
            this.h(p0, var5);
            this.q0 = true;
            return true;
        }
        return false;
    }
}
