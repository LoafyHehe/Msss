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
        this(p0, p2, 0, 0);
        int var2 = ViewConfiguration.getLongPressTimeout();
        this.o = var2;
        return;
    }

    public a(Context p0, a$b p1, Handler p2, int p3) {
        super();
        if (p2 == null || p2 == 0) {
            // jump to target [offset 10]
        }
        a$a var5 = new a$a(this, p2);
        this.c = var5;
        a$a var7 = new a$a(this);
        this.c = var7;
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
        this.e = 0;
        this.g = 0;
        this.f = 0;
        return;
    }

    private void c() {
        this.c.removeMessages(2);
        this.g = 0;
        this.f = 0;
        return;
    }

    private void d() {
        this.f = 1;
        this.d.a(this.h);
        return;
    }

    private int e() {
        return this.o;
    }

    private void f(Context p0) {
        if (this.d == null || this.d == 0) {
            // jump to target [offset 46]
        }
        this.p = 1;
        ViewConfiguration var5 = ViewConfiguration.get(p0);
        int var6 = var5.getScaledTouchSlop();
        if (Build$VERSION.SDK_INT < 30) {
            // jump to target [offset 9]
        }
        float var10 = var5.getScaledAmbiguousGestureMultiplier();
        this.b = var10;
        if (Build$VERSION.SDK_INT < 29) {
            // jump to target [offset 9]
        }
        float var15 = ViewConfiguration.getAmbiguousGestureMultiplier();
        this.b = var15;
        this.b = 1065353216;
        this.a = var6;
        return;
        g.i("OnGestureListener must not be null");
        return;
    }

    public boolean g(MotionEvent p0) {
        int var1 = p0.getAction();
        if (this.i == null || this.i == 0) {
            // jump to target [offset 5]
        }
        this.i.recycle();
        MotionEvent var6 = MotionEvent.obtain(p0);
        this.i = var6;
        if (var1 != 6) {
            // jump to target [offset 4]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 7]
        }
        int var14 = p0.getActionIndex();
        int var15 = p0.getPointerCount();
        if (0 >= var15) {
            // jump to target [offset 20]
        }
        if (-1 != 0) {
            // jump to target [offset 3]
        }
        float var22 = p0.getX(0);
        float var23 = p0.getY(0);
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        if (var1 == null || var1 == 0) {
            // jump to target [offset 223]
        }
        if (var1 == 1) {
            // jump to target [offset 193]
        }
        if (var1 == 2) {
            // jump to target [offset 87]
        }
        if (var1 == 3) {
            // jump to target [offset 80]
        }
        if (var1 == 5) {
            // jump to target [offset 20]
        }
        if (var1 == 6) {
            // jump to target [offset 4]
        }
        this.k = var22;
        this.m = var22;
        this.l = var23;
        this.n = var23;
        if (var15 != 2) {
            // jump to target [offset 170]
        }
        this.c();
        return 0;
        this.k = var22;
        this.m = var22;
        this.l = var23;
        this.n = var23;
        if (var15 != 2) {
            // jump to target [offset 45]
        }
        if (this.p == null || this.p == 0) {
            // jump to target [offset 152]
        }
        this.c.removeMessages(2);
        if (this.h == null || this.h == 0) {
            // jump to target [offset 13]
        }
        long var68 = this.h.getDownTime();
        int var69 = this.e();
        long var70 = SystemClock.uptimeMillis();
        int var71 = this.e();
        Message var72 = this.c.obtainMessage(2, 0, 0);
        boolean var73 = this.c.sendMessageAtTime(var72, var70, 6);
        return 0;
        this.c();
        return 0;
        this.b();
        return 0;
        if (this.f == null || this.f == 0) {
            // jump to target [offset 3]
        }
        if (this.g == null || this.g == 0) {
            // jump to target [offset 96]
        }
        if (Build$VERSION.SDK_INT < 29) {
            // jump to target [offset 60]
        }
        int var88 = this.c.getClassification();
        boolean var89 = this.c.hasMessages(2);
        if (var88 != var72) {
            // jump to target [offset 3]
        }
        if (var89 == null || var89 == 0) {
            // jump to target [offset 44]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 42]
        }
        if (this.n <= this.a) {
            // jump to target [offset 32]
        }
        this.c.removeMessages(2);
        int var103 = this.e();
        Message var104 = this.c.obtainMessage(2, 0, 0);
        long var105 = this.c.getDownTime();
        boolean var106 = this.c.sendMessageAtTime(var104, var105, r11);
        if (this.n <= this.b) {
            // jump to target [offset 13]
        }
        this.k = var22;
        this.l = var23;
        this.g = 0;
        this.c.removeMessages(2);
        return 0;
        this.e = 0;
        MotionEvent var116 = MotionEvent.obtain(this.c);
        if (this.f == null || this.f == 0) {
            // jump to target [offset 4]
        }
        this.f = 0;
        // ... (21 additional opcodes)
    }
}
