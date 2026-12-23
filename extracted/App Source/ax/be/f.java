// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.be.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.be;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.c;

public class f extends c {

    public Drawable B0;
    public final Rect C0;
    public final Rect D0;
    public int E0;
    public final boolean F0;
    public boolean G0;

    public f(Context p0, AttributeSet p1) {
        new f(p0, p1, 0);
        return;
    }

    public f(Context p0, AttributeSet p1, int p2) {
        new c(p0, p1, 0);
        new Rect();
        new c(p0, p1, 0).C0 = new Rect();
        new Rect();
        new c(p0, p1, 0).D0 = new Rect();
        new c(p0, p1, 0).E0 = 119;
        new c(p0, p1, 0).F0 = 1;
        new c(p0, p1, 0).G0 = 0;
        k.a(p0, p1, 0, 0);
        k.b(p0, p1, a.m, 0, 0, new int[0]);
        TypedArray var11 = p0.obtainStyledAttributes(p1, a.m, 0, 0);
        int var12 = var11.getInt(1, new c(p0, p1, 0).E0);
        new c(p0, p1, 0).E0 = var12;
        Drawable var14 = var11.getDrawable(0);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 5]
        }
        new c(p0, p1, 0).setForeground(var14);
        boolean var19 = var11.getBoolean(2, 1);
        new c(p0, p1, 0).F0 = var19;
        var11.recycle();
        return;
    }

    public final void draw(Canvas p0) {
        super.draw(p0);
        if (this.B0 == null || this.B0 == 0) {
            // jump to target [offset 79]
        }
        if (this.G0 == null || this.G0 == 0) {
            // jump to target [offset 72]
        }
        this.G0 = 0;
        int var9 = this.getRight();
        int var10 = this.getLeft();
        int var11 = this.getBottom();
        int var12 = this.getTop();
        if (this.F0 == null || this.F0 == 0) {
            // jump to target [offset 6]
        }
        this.C0.set(0, 0, var9, var11);
        int var17 = this.getPaddingLeft();
        int var18 = this.getPaddingTop();
        int var19 = this.getPaddingRight();
        int var20 = this.getPaddingBottom();
        this.C0.set(var17, var18, var9, var11);
        int var22 = this.B0.getIntrinsicWidth();
        int var23 = this.B0.getIntrinsicHeight();
        Gravity.apply(this.E0, var22, var23, this.C0, this.D0);
        this.B0.setBounds(this.D0);
        this.B0.draw(p0);
        return;
    }

    public final void drawableHotspotChanged(float p0, float p1) {
        super.drawableHotspotChanged(p0, p1);
        if (this.B0 == null || this.B0 == 0) {
            // jump to target [offset 5]
        }
        this.B0.setHotspot(p0, p1);
        return;
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        if (this.B0 == null || this.B0 == 0) {
            // jump to target [offset 17]
        }
        boolean var5 = this.B0.isStateful();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 11]
        }
        int[] var9 = this.getDrawableState();
        boolean var10 = this.B0.setState(var9);
        return;
    }

    public Drawable getForeground() {
        return this.B0;
    }

    public int getForegroundGravity() {
        return this.E0;
    }

    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        if (this.B0 == null || this.B0 == 0) {
            // jump to target [offset 5]
        }
        this.B0.jumpToCurrentState();
        return;
    }

    public final void onLayout(boolean p0, int p1, int p2, int p3, int p4) {
        super.onLayout(p0, p1, p2, p3, p4);
        this.G0 = p0;
        return;
    }

    public final void onSizeChanged(int p0, int p1, int p2, int p3) {
        super.onSizeChanged(p0, p1, p2, p3);
        this.G0 = 1;
        return;
    }

    public void setForeground(Drawable p0) {
        if (this.B0 == p0) {
            // jump to target [offset 64]
        }
        if (this.B0 == null || this.B0 == 0) {
            // jump to target [offset 11]
        }
        this.B0.setCallback(0);
        this.unscheduleDrawable(this.B0);
        this.B0 = p0;
        this.G0 = 1;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 37]
        }
        this.setWillNotDraw(0);
        p0.setCallback(this);
        boolean var16 = p0.isStateful();
        if (var16 == null || var16 == 0) {
            // jump to target [offset 9]
        }
        int[] var20 = this.getDrawableState();
        boolean var21 = p0.setState(var20);
        if (this.E0 != 119) {
            // jump to target [offset 14]
        }
        new Rect();
        boolean var26 = p0.getPadding(new Rect());
        this.setWillNotDraw(new Rect());
        this.requestLayout();
        this.invalidate();
        return;
    }

    public void setForegroundGravity(int p0) {
        if (this.E0 == p0) {
            // jump to target [offset 41]
        }
        if (8388615 != null && 8388615 != 0) {
            // jump to target [offset 6]
        }
        if (8388611 != null && 8388611 != 0) {
            // jump to target [offset 4]
        }
        this.E0 = p0;
        if (p0 != 119) {
            // jump to target [offset 16]
        }
        if (this.B0 == null || this.B0 == 0) {
            // jump to target [offset 12]
        }
        new Rect();
        boolean var18 = this.B0.getPadding(new Rect());
        this.requestLayout();
        return;
    }

    public final boolean verifyDrawable(Drawable p0) {
        boolean var1 = super.verifyDrawable(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 9]
        }
        if (p0 != this.B0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }
}
