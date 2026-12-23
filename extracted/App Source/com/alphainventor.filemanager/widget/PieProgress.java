// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.widget.PieProgress (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

public class PieProgress extends View {

    private RectF n0;
    private int o0;
    private int p0;
    private Paint q;
    private int q0;
    private int r0;
    private int s0;

    public PieProgress(Context p0, AttributeSet p1) {
        this(p0, p1, 0);
        return;
    }

    public PieProgress(Context p0, AttributeSet p1, int p2) {
        super(p0, p1, p2);
        this.p0 = -1;
        this.q0 = -1996488705;
        this.r0 = 0;
        Resources$Theme var5 = p0.getTheme();
        TypedArray var6 = var5.obtainStyledAttributes(p1, p.E1, 0, 0);
        int var7 = var6.getDimensionPixelOffset(0, 0);
        this.r0 = var7;
        int var9 = var6.getColor(1, -1);
        this.p0 = var9;
        if (var9 != -1) {
            // jump to target [offset 7]
        }
        this.q0 = -1996488705;
        int var15 = Color.alpha(var9);
        this.q0 = var15;
        if (this.r0 <= 0) {
            // jump to target [offset 5]
        }
        this.s0 = 1;
        this.s0 = 2;
        var6.recycle();
        this.a();
        return;
        var6.recycle();
        throw 1;
    }

    private void a() {
        Paint var1 = new Paint();
        this.q = var1;
        var1.setAntiAlias(1);
        RectF var4 = new RectF();
        this.n0 = var4;
        return;
    }

    public void b(int p0, int p1) {
        this.p0 = p0;
        int var2 = Color.alpha(p0);
        this.q0 = p0;
        this.invalidate();
        return;
    }

    public void onDraw(Canvas p0) {
        int var1 = p0.save();
        int var2 = this.getWidth();
        int var3 = this.getHeight();
        int var4 = this.getPaddingTop();
        int var5 = this.getPaddingBottom();
        if (var2 >= var3) {
            // jump to target [offset 3]
        }
        int var9 = this.getPaddingLeft();
        int var10 = this.getPaddingTop();
        if (this.s0 != 1) {
            // jump to target [offset 71]
        }
        this.n0.set(1073741824, this.s0, var9, var3);
        this.q.setStyle(Paint$Style.STROKE);
        this.q.setStrokeWidth(this.r0);
        this.q.setColor(this.q0);
        p0.drawArc(this.n0, 0, 1135869952, 0, this.q);
        this.q.setColor(this.p0);
        p0.drawArc(this.n0, -1028390912, r11, 0, this.q);
        0.set(this.o0, 1135869952, this.q0, this.p0);
        this.q.setStyle(Paint$Style.FILL);
        this.q.setColor(this.q0);
        float var24 = this.n0.centerX();
        float var25 = this.n0.centerY();
        float var26 = this.n0.width();
        this.o0.drawCircle(var24, var25, var26, this.q);
        this.q.setColor(this.p0);
        this.o0.drawArc(this.n0, -1028390912, r11, 1, this.q);
        if (this.s0 != 3) {
            // jump to target [offset 50]
        }
        this.n0.set(this.o0, 1135869952, this.q0, this.p0);
        this.q.setStyle(Paint$Style.STROKE);
        this.q.setStrokeWidth(this.r0);
        float var36 = this.n0.centerX();
        float var37 = this.n0.centerY();
        float var38 = this.n0.width();
        this.o0.drawCircle(var36, var37, var38, this.q);
        this.o0.restore();
        return;
    }

    public void setProgressAngle(int p0) {
        this.o0 = p0;
        this.invalidate();
        return;
    }

    public void setProgressPercent(int p0) {
        this.o0 = p0;
        this.invalidate();
        return;
    }

    public void setStrokeWidth(int p0) {
        this.r0 = p0;
        this.invalidate();
        return;
    }

    public void setStyle(int p0) {
        this.s0 = p0;
        this.invalidate();
        return;
    }
}
