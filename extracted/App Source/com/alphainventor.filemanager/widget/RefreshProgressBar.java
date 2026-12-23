// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.widget.RefreshProgressBar (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;

public class RefreshProgressBar extends View {

    final ValueAnimator n0;
    private final Paint o0;
    private final int p0;
    private final GradientDrawable q;
    private final int q0;
    private final int r0;
    private final float s0;
    private int t0;

    public RefreshProgressBar(Context p0, AttributeSet p1) {
        super(p0, p1);
        Paint var2 = new Paint();
        this.o0 = var2;
        float var4 = v.s(p0);
        this.s0 = var4;
        TypedArray var6 = p0.obtainStyledAttributes(p1, p.U1);
        int var7 = b.b(p0, 2131100786);
        int var8 = var6.getColor(0, var7);
        this.p0 = var8;
        int var10 = Math.round(1082130432);
        int var11 = var6.getDimensionPixelSize(1, var10);
        this.q0 = var11;
        int var13 = Math.round(var4);
        int var14 = var6.getDimensionPixelSize(2, var13);
        this.r0 = var14;
        var6.recycle();
        ValueAnimator var17 = new ValueAnimator();
        this.n0 = var17;
        var17.setFloatValues(new float[2]);
        var17.setRepeatCount(-1);
        RefreshProgressBar$b var21 = new RefreshProgressBar$b(0);
        var17.setInterpolator(var21);
        var2.setColor(var8);
        GradientDrawable var24 = new GradientDrawable(GradientDrawable$Orientation.TOP_BOTTOM, void);
        this.q = var24;
        return;
        var24.recycle();
        throw void;
    }

    private void a() {
        if (this.n0 != null && this.n0 != 0) {
            // jump to target [offset 3]
        }
        boolean var4 = this.n0.isStarted();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 17]
        }
        RefreshProgressBar$a var8 = new RefreshProgressBar$a(this);
        this.n0.addUpdateListener(var8);
        this.n0.start();
        return;
    }

    private void b() {
        if (this.n0 != null && this.n0 != 0) {
            // jump to target [offset 3]
        }
        return;
        this.n0.cancel();
        this.n0.removeAllUpdateListeners();
        return;
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b();
        return;
    }

    public void onDraw(Canvas p0) {
        boolean var1 = this.n0.isStarted();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        this.q.draw(p0);
        Object var6 = this.n0.getAnimatedValue();
        float var7 = var6.floatValue();
        int var8 = this.getWidth();
        if (0 >= this.t0) {
            // jump to target [offset 40]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 6]
        }
        p0.drawRect(r8, 0, r10, r11, this.o0);
        return;
    }

    public void onLayout(boolean p0, int p1, int p2, int p3, int p4) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 62]
        }
        int var4 = this.getWidth();
        int var5 = this.getHeight();
        this.q.setBounds(0, this.q0, var4, var5);
        ValueAnimator var7 = this.n0.setDuration(1050253722, 1153138688);
        this.t0 = var4;
        return;
    }

    public void onVisibilityChanged(View p0, int p1) {
        super.onVisibilityChanged(p0, p1);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 12]
        }
        int var5 = this.getVisibility();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 5]
        }
        this.a();
        return;
        this.b();
        return;
    }

    public void onWindowVisibilityChanged(int p0) {
        super.onWindowVisibilityChanged(p0);
        return;
    }
}
