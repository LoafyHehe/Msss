// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.widget.WindowInsetsFrameLayout (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import ax.q0.b;
import ax.y0.d1;

public class WindowInsetsFrameLayout extends FrameLayout {

    private int n0;
    private int o0;
    private int p0;
    private int q;
    private int q0;
    private int r0;
    private int s0;
    private int t0;
    private int u0;
    private b v0;
    private Paint w0;

    public WindowInsetsFrameLayout(Context p0, AttributeSet p1) {
        super(p0, p1);
        this.p0 = -16777216;
        this.b();
        return;
    }

    public static int a(b p0) {
        if (p0.a <= 0) {
            // jump to target [offset 4]
        }
        return 3;
        if (3.c <= 0) {
            // jump to target [offset 4]
        }
        return 5;
        if (5.b <= 0) {
            // jump to target [offset 5]
        }
        return 48;
        return 80;
    }

    private void b() {
        Paint var1 = new Paint();
        this.w0 = var1;
        return;
    }

    private void setCutoutGravity(int p0) {
        this.o0 = p0;
        return;
    }

    private void setNavigationGravity(int p0) {
        this.n0 = p0;
        return;
    }

    public void c(int p0, int p1, int p2, int p3) {
        this.r0 = p0;
        this.s0 = p1;
        this.t0 = p2;
        this.u0 = p3;
        this.setPadding(p0, p1, p2, p3);
        return;
    }

    public void d(d1 p0, boolean p1) {
        b var1 = p0.a.f(7);
        b var2 = p0.a.f(128);
        b var3 = b.a(var1, var2);
        b var4 = p0.a.f(2);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 13]
        }
        this.c(var3.a, var3.b, var3.c, 0);
        b var9 = var3.a.f(8);
        b var10 = b.a(var3, var9);
        this.c(var10.a, var10.b, var10.c, var10.d);
        int var12 = WindowInsetsFrameLayout.a(var4);
        this.setNavigationGravity(var12);
        int var14 = WindowInsetsFrameLayout.a(var2);
        this.setCutoutGravity(var14);
        this.v0 = var10;
        return;
    }

    public b getAppliedInsets() {
        return this.v0;
    }

    public void onDraw(Canvas p0) {
        this.w0.setColor(this.q);
        if (this.s0 <= 0) {
            // jump to target [offset 20]
        }
        int var5 = this.getWidth();
        p0.drawRect(0, 0, r4, r5, this.w0);
        this.w0.setColor(this.q0);
        if (this.u0 <= 0) {
            // jump to target [offset 26]
        }
        int var11 = this.getHeight();
        int var12 = this.getWidth();
        int var13 = this.getHeight();
        p0.drawRect(0, r9, r10, r11, this.w0);
        if (this.r0 <= 0) {
            // jump to target [offset 19]
        }
        if (this.n0 != 3) {
            // jump to target [offset 15]
        }
        int var21 = this.getHeight();
        p0.drawRect(0, 0, r10, r11, this.w0);
        if (this.t0 <= 0) {
            // jump to target [offset 30]
        }
        if (this.n0 != 5) {
            // jump to target [offset 26]
        }
        int var29 = this.getWidth();
        int var30 = this.getWidth();
        int var31 = this.getHeight();
        p0.drawRect(0, 0, r10, r11, this.w0);
        this.w0.setColor(this.p0);
        if (this.r0 <= 0) {
            // jump to target [offset 19]
        }
        if (this.o0 != 3) {
            // jump to target [offset 15]
        }
        int var40 = this.getHeight();
        p0.drawRect(0, 0, r10, r11, this.w0);
        if (this.t0 <= 0) {
            // jump to target [offset 30]
        }
        if (this.o0 != 5) {
            // jump to target [offset 26]
        }
        int var48 = this.getWidth();
        int var49 = this.getWidth();
        int var50 = this.getHeight();
        p0.drawRect(0, 0, r10, r11, this.w0);
        return;
    }

    public void setBottomAreaSize(int p0) {
        this.u0 = p0;
        int var2 = this.getPaddingLeft();
        int var3 = this.getPaddingTop();
        int var4 = this.getPaddingRight();
        this.setPadding(var2, var3, var4, p0);
        return;
    }

    public void setCutoutColor(int p0) {
        this.p0 = p0;
        return;
    }

    public void setNavigationBarColor(int p0) {
        this.q0 = p0;
        this.invalidate();
        return;
    }

    public void setStatusBarColor(int p0) {
        this.q = p0;
        this.invalidate();
        return;
    }
}
