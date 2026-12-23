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
        Paint var1 = new Paint();
        this.o0 = var1;
        float var2 = v.s(p0);
        this.s0 = var2;
        TypedArray var3 = p0.obtainStyledAttributes(p1, p.U1);
        int var4 = b.b(p0, 2131100786);
        int var5 = var3.getColor(0, var4);
        this.p0 = var5;
        int var6 = Math.round((1082130432 * var2));
        int var7 = var3.getDimensionPixelSize(1, var6);
        this.q0 = var7;
        int var8 = Math.round((var2 * 1077936128));
        int var9 = var3.getDimensionPixelSize(2, var8);
        this.r0 = var9;
        var3.recycle();
        ValueAnimator var10 = new ValueAnimator();
        this.n0 = var10;
        var10.setFloatValues(new float[2]);
        var10.setRepeatCount(-1);
        RefreshProgressBar$b var11 = new RefreshProgressBar$b(null);
        var10.setInterpolator(var11);
        var1.setColor(var5);
        GradientDrawable var12 = new GradientDrawable(GradientDrawable$Orientation.TOP_BOTTOM, void);
        this.q = var12;
        return;
        var12.recycle();
        throw var13;
    }

    private void a() {
        if (this.n0 != null) {
            boolean var1 = this.n0.isStarted();
            if (!var1) {
                RefreshProgressBar$a var2 = new RefreshProgressBar$a(this);
                this.n0.addUpdateListener(var2);
                this.n0.start();
            }
        }
        return;
    }

    private void b() {
        if (this.n0 == null) {
            return;
        }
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
        if (var1) {
            this.q.draw(p0);
            Object var2 = this.n0.getAnimatedValue();
            float var3 = var2.floatValue();
            int var4 = this.getWidth();
            if (0 < this.t0) {
                if (!(true)) {
                }
                p0.drawRect((((((float) (var4 >> (0 + 1))) * var3) + ((float) this.r0)) - ((float) (var4 >> (this.t0 + -1)))), 0, ((1073741824 * (((float) (var4 >> (0 + 1))) * var3)) - ((float) (var4 >> (this.t0 + -1)))), ((float) this.q0), this.o0);
                continue;
            }
        }
        return;
    }

    public void onLayout(boolean p0, int p1, int p2, int p3, int p4) {
        if (p0) {
            int var1 = this.getWidth();
            int var2 = this.getHeight();
            this.q.setBounds(0, this.q0, var1, (var2 - this.q0));
            ValueAnimator var3 = this.n0.setDuration(((long) ((int) (((1050253722 * (((((float) var1) / this.s0) / 1134559232) - 1065353216)) + 1065353216) * 1153138688))));
            this.t0 = ((int) ((((((((float) var1) / this.s0) / 1134559232) - 1065353216) * 1036831949) + 1065353216) * 1084227584));
        }
        return;
    }

    public void onVisibilityChanged(View p0, int p1) {
        super.onVisibilityChanged(p0, p1);
        if (p1 == 0) {
            int var1 = this.getVisibility();
            if (var1 == 0) {
                this.a();
            }
            return;
        }
        this.b();
        return;
    }

    public void onWindowVisibilityChanged(int p0) {
        super.onWindowVisibilityChanged(p0);
        return;
    }
}
