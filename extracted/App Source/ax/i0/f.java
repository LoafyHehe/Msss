// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i0.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i0;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.c;
import ax.f0.k;

public abstract class f extends c {

    public boolean u0;
    public boolean v0;

    public f(Context p0, AttributeSet p1) {
        new c(p0, p1);
        return;
    }

    public final void e(ConstraintLayout p0) {
        this.d(p0);
        return;
    }

    public void g(AttributeSet p0) {
        super.g(p0);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 42]
        }
        Context var5 = this.getContext();
        TypedArray var6 = var5.obtainStyledAttributes(p0, d.b);
        int var7 = var6.getIndexCount();
        if (0 >= var7) {
            // jump to target [offset 22]
        }
        int var11 = var6.getIndex(0);
        if (var11 != 6) {
            // jump to target [offset 5]
        }
        this.u0 = 1;
        if (var11 != 22) {
            // jump to target [offset 4]
        }
        this.v0 = 1;
        var6.recycle();
        return;
    }

    public void j(k p0, int p1, int p2) {
        return;
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.u0 != null && this.u0 != 0) {
            // jump to target [offset 6]
        }
        if (this.v0 == null || this.v0 == 0) {
            // jump to target [offset 66]
        }
        ViewParent var8 = this.getParent();
        if ((var8 instanceof ConstraintLayout) == null || (var8 instanceof ConstraintLayout) == 0) {
            // jump to target [offset 58]
        }
        int var12 = this.getVisibility();
        float var13 = this.getElevation();
        if (0 >= this.n0) {
            // jump to target [offset 43]
        }
        Object var17 = var8.q.get(this.q[idx]);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 26]
        }
        if (this.u0 == null || this.u0 == 0) {
            // jump to target [offset 5]
        }
        var17.setVisibility(var12);
        if (this.v0 == null || this.v0 == 0) {
            // jump to target [offset 15]
        }
        if (0 <= 0) {
            // jump to target [offset 10]
        }
        float var31 = var17.getTranslationZ();
        var17.setTranslationZ(var31);
        return;
    }

    public void setElevation(float p0) {
        super.setElevation(p0);
        ViewParent var2 = this.getParent();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 11]
        }
        if ((var2 instanceof ConstraintLayout) == null || (var2 instanceof ConstraintLayout) == 0) {
            // jump to target [offset 7]
        }
        this.d(var2);
        return;
    }

    public void setVisibility(int p0) {
        super.setVisibility(p0);
        ViewParent var2 = this.getParent();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 11]
        }
        if ((var2 instanceof ConstraintLayout) == null || (var2 instanceof ConstraintLayout) == 0) {
            // jump to target [offset 7]
        }
        this.d(var2);
        return;
    }
}
