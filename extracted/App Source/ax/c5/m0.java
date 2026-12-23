// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c5.m0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c5;

import android.view.MotionEvent;

final class m0 extends r {

    private final o Z;
    private final i0$c n0;
    private final w o0;
    private final v p0;
    private final Runnable q0;
    private final Runnable r0;
    private final Runnable s0;

    public m0(i0 p0, p p1, o p2, i0$c p3, Runnable p4, v p5, w p6, j p7, Runnable p8, Runnable p9) {
        super(p0, p1, p7);
        if (p2 != null) {
        } else {
        }
        t0.b(false);
        if (p3 != null) {
        } else {
        }
        t0.b(false);
        if (p4 != null) {
        } else {
        }
        t0.b(false);
        if (p6 != null) {
        } else {
        }
        t0.b(false);
        if (p5 != null) {
        } else {
        }
        t0.b(false);
        if (p8 != null) {
        }
        t0.b(true);
        this.Z = p2;
        this.n0 = p3;
        this.q0 = p4;
        this.o0 = p6;
        this.p0 = p5;
        this.r0 = p8;
        this.s0 = p9;
        return;
    }

    public boolean onDoubleTapEvent(MotionEvent p0) {
        boolean var1 = q.g(p0);
        if (var1) {
            boolean var2 = this.onSingleTapUp(p0);
            if (var2) {
                return true;
            }
        }
        return false;
    }

    public void onLongPress(MotionEvent p0) {
        boolean var1 = this.Z.f(p0);
        if (!var1) {
        } else {
            o$a var2 = this.Z.a(p0);
            if (var2 == null) {
            } else {
                this.s0.run();
                boolean var3 = this.g(p0);
                if (var3) {
                    this.a(var2);
                    this.r0.run();
                    return;
                }
                Object var4 = var2.b();
                boolean var5 = this.q.l(var4);
                if (var5) {
                    boolean var6 = this.p0.a(p0);
                    if (!var6) { break; }
                    this.r0.run();
                    return;
                }
                Object var7 = var2.b();
                boolean var8 = this.n0.c(var7, true);
                if (var8) {
                    boolean var9 = this.e(var2);
                    if (var9) {
                        boolean var10 = this.n0.a();
                        if (var10) {
                            boolean var11 = this.q.k();
                            if (var11) {
                                this.q0.run();
                            }
                        }
                        this.r0.run();
                    }
                }
            }
        }
        return;
    }

    public boolean onSingleTapUp(MotionEvent p0) {
        o$a var1 = this.Z.a(p0);
        if (var1 != null) {
            boolean var2 = var1.c();
            if (!var2) {
            } else {
                boolean var3 = this.q.j();
                if (var3) {
                    boolean var4 = this.g(p0);
                    if (var4) {
                        this.a(var1);
                    } else {
                        Object var5 = var1.b();
                        boolean var6 = this.q.l(var5);
                        if (var6) {
                            Object var7 = var1.b();
                            boolean var8 = this.q.e(var7);
                        } else {
                            boolean var9 = this.e(var1);
                        }
                    }
                    return true;
                }
                boolean var10 = var1.e(p0);
                if (var10) {
                    boolean var11 = this.e(var1);
                    return var11;
                }
                boolean var12 = this.o0.a(var1, p0);
                return var12;
            }
        }
        boolean var13 = this.q.d();
        return var13;
    }
}
