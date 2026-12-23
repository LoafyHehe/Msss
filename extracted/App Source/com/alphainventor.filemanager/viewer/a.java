// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.viewer.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

import android.content.Context;
import android.os.Handler;
import android.view.MotionEvent;

public class a {

    private int a;
    private float b;
    private final Handler c;
    private final a$b d;
    private boolean e;
    private boolean f;
    private boolean g;
    private MotionEvent h;
    private MotionEvent i;
    private MotionEvent j;
    private float k;
    private float l;
    private float m;
    private float n;
    private int o;
    private boolean p;

    public a(Context p0, float p1, a$b p2) {
        this(p0, p2, null, 0);
        int var1 = ViewConfiguration.getLongPressTimeout();
        this.o = ((int) (((float) var1) * p1));
        return;
    }

    public a(Context p0, a$b p1, Handler p2, int p3) {
        super();
        if (p2 != null) {
            a$a var1 = new a$a(this, p2);
            this.c = var1;
        } else {
            a$a var2 = new a$a(this);
            this.c = var2;
        }
        this.d = p1;
        this.f(p0);
        return;
    }

    public static void a(a p0) {
        p0.d();
        return;
    }

    private void b() {
        this.c.removeMessages(2);
        this.e = false;
        this.g = false;
        this.f = false;
        return;
    }

    private void c() {
        this.c.removeMessages(2);
        this.g = false;
        this.f = false;
        return;
    }

    private void d() {
        this.f = true;
        this.d.a(this.h);
        return;
    }

    private int e() {
        return this.o;
    }

    private void f(Context p0) {
        if (this.d != null) {
            this.p = true;
            ViewConfiguration var1 = ViewConfiguration.get(p0);
            int var2 = var1.getScaledTouchSlop();
            if (Build$VERSION.SDK_INT >= 30) {
                float var3 = var1.getScaledAmbiguousGestureMultiplier();
                this.b = var3;
            } else {
                if (Build$VERSION.SDK_INT >= 29) {
                    float var4 = ViewConfiguration.getAmbiguousGestureMultiplier();
                    this.b = var4;
                } else {
                    this.b = 1065353216;
                }
            }
            this.a = (var2 * var2);
            return;
        }
        g.i("OnGestureListener must not be null");
        return;
    }

    public boolean g(MotionEvent p0) {
        int var1 = p0.getAction();
        if (this.i != null) {
            this.i.recycle();
        }
        MotionEvent var2 = MotionEvent.obtain(p0);
        this.i = var2;
        if ((var1 & 255) != 6) {
        }
        if (false) {
            int var3 = p0.getActionIndex();
        }
        int var4 = p0.getPointerCount();
        if (0 < var4) {
            if (-1 != 0) {
                float var5 = p0.getX(0);
                float var6 = p0.getY(0);
            }
            continue;
        }
        if (!(false)) {
        }
        if ((var1 & 255) != 0) {
            if ((var1 & 255) != 1) {
                if ((var1 & 255) != 2) {
                    if ((var1 & 255) != 3) {
                        if ((var1 & 255) != 5) {
                            if ((var1 & 255) == 6) {
                                this.k = (0 / ((float) var4));
                                this.m = (0 / ((float) var4));
                                this.l = (0 / ((float) var4));
                                this.n = (0 / ((float) var4));
                                if (var4 != 2) { break; }
                                this.c();
                                return false;
                                this.k = (0 / ((float) var4));
                                this.m = (0 / ((float) var4));
                                this.l = (0 / ((float) var4));
                                this.n = (0 / ((float) var4));
                                if (var4 != 2) { break; }
                                if (!this.p) { break; }
                                this.c.removeMessages(2);
                                if (this.h == null) { break; }
                                long var7 = this.h.getDownTime();
                                int var8 = this.e();
                                long var9 = SystemClock.uptimeMillis();
                                int var10 = this.e();
                                continue;
                                Message var11 = this.c.obtainMessage(2, 0, 0);
                                boolean var12 = this.c.sendMessageAtTime(var11, (var7 + ((long) var8)));
                                return false;
                                this.c();
                                return false;
                                this.b();
                                return false;
                                if (!this.f) { break; }
                                if (!this.g) { break; }
                                if (Build$VERSION.SDK_INT < 29) { break; }
                                int var13 = p0.getClassification();
                                boolean var14 = this.c.hasMessages(2);
                                if (var13 != 1) { break; }
                                if (!var14) { break; }
                                if (true) { break; }
                                if (((((int) ((0 / ((float) var4)) - this.n)) * ((int) ((0 / ((float) var4)) - this.n))) + (((int) ((0 / ((float) var4)) - this.m)) * ((int) ((0 / ((float) var4)) - this.m)))) <= this.a) { break; }
                                this.c.removeMessages(2);
                                int var15 = this.e();
                                Message var16 = this.c.obtainMessage(2, 0, 0);
                                long var17 = p0.getDownTime();
                                boolean var18 = this.c.sendMessageAtTime(var16, (var17 + ((long) (((float) ((long) var15)) * this.b))));
                                if (((((int) ((0 / ((float) var4)) - this.n)) * ((int) ((0 / ((float) var4)) - this.n))) + (((int) ((0 / ((float) var4)) - this.m)) * ((int) ((0 / ((float) var4)) - this.m)))) <= ((int) ((this.b * this.b) * ((float) this.a)))) { break; }
                                this.k = (0 / ((float) var4));
                                this.l = (0 / ((float) var4));
                                this.g = false;
                                this.c.removeMessages(2);
                            }
                        }
                    }
                }
                return false;
            }
            this.e = false;
            MotionEvent var19 = MotionEvent.obtain(p0);
            if (this.f) {
                this.f = false;
            }
            if (this.j != null) {
                this.j.recycle();
            }
            this.j = var19;
            this.c.removeMessages(2);
            return false;
        }
        this.k = (0 / ((float) var4));
        this.m = (0 / ((float) var4));
        this.l = (0 / ((float) var4));
        this.n = (0 / ((float) var4));
        if (this.h != null) {
            this.h.recycle();
        }
        MotionEvent var20 = MotionEvent.obtain(p0);
        this.h = var20;
        this.g = true;
        this.e = true;
        this.f = false;
        return false;
    }
}
