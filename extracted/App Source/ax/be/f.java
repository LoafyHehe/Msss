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
        this(p0, p1, 0);
        return;
    }

    public f(Context p0, AttributeSet p1, int p2) {
        super(p0, p1, 0);
        Rect var1 = new Rect();
        this.C0 = var1;
        Rect var2 = new Rect();
        this.D0 = var2;
        this.E0 = 119;
        this.F0 = true;
        this.G0 = false;
        k.a(p0, p1, 0, 0);
        k.b(p0, p1, a.m, 0, 0, new int[0]);
        TypedArray var3 = p0.obtainStyledAttributes(p1, a.m, 0, 0);
        int var4 = var3.getInt(1, this.E0);
        this.E0 = var4;
        Drawable var5 = var3.getDrawable(0);
        if (var5 != null) {
            this.setForeground(var5);
        }
        boolean var6 = var3.getBoolean(2, true);
        this.F0 = var6;
        var3.recycle();
        return;
    }

    public final void draw(Canvas p0) {
        super.draw(p0);
        if (this.B0 != null) {
            if (this.G0) {
                this.G0 = false;
                int var1 = this.getRight();
                int var2 = this.getLeft();
                int var3 = this.getBottom();
                int var4 = this.getTop();
                if (this.F0) {
                    this.C0.set(0, 0, (var1 - var2), (var3 - var4));
                } else {
                    int var5 = this.getPaddingLeft();
                    int var6 = this.getPaddingTop();
                    int var7 = this.getPaddingRight();
                    int var8 = this.getPaddingBottom();
                    this.C0.set(var5, var6, ((var1 - var2) - var7), ((var3 - var4) - var8));
                }
                int var9 = this.B0.getIntrinsicWidth();
                int var10 = this.B0.getIntrinsicHeight();
                Gravity.apply(this.E0, var9, var10, this.C0, this.D0);
                this.B0.setBounds(this.D0);
            }
            this.B0.draw(p0);
        }
        return;
    }

    public final void drawableHotspotChanged(float p0, float p1) {
        super.drawableHotspotChanged(p0, p1);
        if (this.B0 != null) {
            this.B0.setHotspot(p0, p1);
        }
        return;
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        if (this.B0 != null) {
            boolean var1 = this.B0.isStateful();
            if (var1) {
                int[] var2 = this.getDrawableState();
                boolean var3 = this.B0.setState(var2);
            }
        }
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
        if (this.B0 != null) {
            this.B0.jumpToCurrentState();
        }
        return;
    }

    public final void onLayout(boolean p0, int p1, int p2, int p3, int p4) {
        super.onLayout(p0, p1, p2, p3, p4);
        this.G0 = (p0 | this.G0);
        return;
    }

    public final void onSizeChanged(int p0, int p1, int p2, int p3) {
        super.onSizeChanged(p0, p1, p2, p3);
        this.G0 = true;
        return;
    }

    public void setForeground(Drawable p0) {
        if (this.B0 != p0) {
            if (this.B0 != null) {
                this.B0.setCallback(null);
                this.unscheduleDrawable(this.B0);
            }
            this.B0 = p0;
            this.G0 = true;
            if (p0 != null) {
                this.setWillNotDraw(false);
                p0.setCallback(this);
                boolean var1 = p0.isStateful();
                if (var1) {
                    int[] var2 = this.getDrawableState();
                    boolean var3 = p0.setState(var2);
                }
                if (this.E0 != 119) { break; }
                Rect var4 = new Rect();
                boolean var5 = p0.getPadding(var4);
            } else {
                this.setWillNotDraw(true);
            }
            this.requestLayout();
            this.invalidate();
        }
        return;
    }

    public void setForegroundGravity(int p0) {
        if (this.E0 != p0) {
            if ((8388615 & p0) == 0) {
            }
            if ((8388611 & (p0 | 8388611)) == 0) {
            }
            this.E0 = ((p0 | 8388611) | (p0 | 8388611));
            if (((p0 | 8388611) | (p0 | 8388611)) == 119) {
                if (this.B0 != null) {
                    Rect var1 = new Rect();
                    boolean var2 = this.B0.getPadding(var1);
                }
            }
            this.requestLayout();
        }
        return;
    }

    public final boolean verifyDrawable(Drawable p0) {
        boolean var1 = super.verifyDrawable(p0);
        if (!var1) {
            if (p0 == this.B0) {
            } else {
                return false;
            }
        }
        return true;
    }
}
