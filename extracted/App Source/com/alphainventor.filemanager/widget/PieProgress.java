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
        Resources$Theme var1 = p0.getTheme();
        TypedArray var2 = var1.obtainStyledAttributes(p1, p.E1, 0, 0);
        int var3 = var2.getDimensionPixelOffset(0, 0);
        this.r0 = var3;
        int var4 = var2.getColor(1, -1);
        this.p0 = var4;
        if (var4 == -1) {
            this.q0 = -1996488705;
        } else {
            int var6 = Color.alpha(var4);
            this.q0 = (((var6 / 2) << 24) | (this.p0 & 16777215));
            if (this.r0 > 0) {
                this.s0 = 1;
            } else {
                this.s0 = 2;
            }
            var2.recycle();
            this.a();
            return;
        }
        var2.recycle();
        throw var5;
    }

    private void a() {
        Paint var1 = new Paint();
        this.q = var1;
        var1.setAntiAlias(true);
        RectF var2 = new RectF();
        this.n0 = var2;
        return;
    }

    public void b(int p0, int p1) {
        this.p0 = p0;
        int var1 = Color.alpha(p0);
        this.q0 = ((p0 & 16777215) | ((var1 / p1) << 24));
        this.invalidate();
        return;
    }

    public void onDraw(Canvas p0) {
        int var1 = p0.save();
        int var2 = this.getWidth();
        int var3 = this.getHeight();
        int var4 = this.getPaddingTop();
        int var5 = this.getPaddingBottom();
        if (var2 >= ((var3 - var4) - var5)) {
        }
        int var6 = this.getPaddingLeft();
        int var7 = this.getPaddingTop();
        if (this.s0 == 1) {
            this.n0.set((((float) var6) + (((float) this.r0) / 1073741824)), (((float) var7) + (((float) this.r0) / 1073741824)), (((float) (var6 + ((var3 - var4) - var5))) - (((float) this.r0) / 1073741824)), (((float) (var7 + ((var3 - var4) - var5))) - (((float) this.r0) / 1073741824)));
            this.q.setStyle(Paint$Style.STROKE);
            this.q.setStrokeWidth(((float) this.r0));
            this.q.setColor(this.q0);
            p0.drawArc(this.n0, 0, 1135869952, false, this.q);
            this.q.setColor(this.p0);
            p0.drawArc(this.n0, -1028390912, ((float) this.o0), false, this.q);
        } else {
            this.n0.set(((float) var6), ((float) var7), ((float) (var6 + ((var3 - var4) - var5))), ((float) (var7 + ((var3 - var4) - var5))));
            this.q.setStyle(Paint$Style.FILL);
            this.q.setColor(this.q0);
            float var8 = this.n0.centerX();
            float var9 = this.n0.centerY();
            float var10 = this.n0.width();
            p0.drawCircle(var8, var9, (var10 / 1073741824), this.q);
            this.q.setColor(this.p0);
            p0.drawArc(this.n0, -1028390912, ((float) this.o0), true, this.q);
            if (this.s0 == 3) {
                this.n0.set((((float) var6) + (((float) this.r0) / 1073741824)), (((float) var7) + (((float) this.r0) / 1073741824)), (((float) (var6 + ((var3 - var4) - var5))) - (((float) this.r0) / 1073741824)), (((float) (var7 + ((var3 - var4) - var5))) - (((float) this.r0) / 1073741824)));
                this.q.setStyle(Paint$Style.STROKE);
                this.q.setStrokeWidth(((float) this.r0));
                float var11 = this.n0.centerX();
                float var12 = this.n0.centerY();
                float var13 = this.n0.width();
                p0.drawCircle(var11, var12, (var13 / 1073741824), this.q);
            }
        }
        p0.restore();
        return;
    }

    public void setProgressAngle(int p0) {
        this.o0 = p0;
        this.invalidate();
        return;
    }

    public void setProgressPercent(int p0) {
        this.o0 = ((p0 * 360) / 100);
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
