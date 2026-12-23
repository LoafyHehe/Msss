// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.h0.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.h0;

import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.c;

public final class c extends c implements d$c {

    public boolean u0;
    public boolean v0;
    public float w0;
    public View[] x0;

    public final void g(AttributeSet p0) {
        super.g(p0);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 51]
        }
        Context var5 = this.getContext();
        TypedArray var6 = var5.obtainStyledAttributes(p0, d.h);
        int var7 = var6.getIndexCount();
        if (0 >= var7) {
            // jump to target [offset 31]
        }
        int var11 = var6.getIndex(0);
        if (var11 != 1) {
            // jump to target [offset 11]
        }
        boolean var15 = var6.getBoolean(var11, this.u0);
        this.u0 = var15;
        if (var15 != null && var15 != 0) {
            // jump to target [offset 10]
        }
        boolean var20 = var6.getBoolean(var15, this.v0);
        this.v0 = var20;
        var6.recycle();
        return;
    }

    public float getProgress() {
        return this.w0;
    }

    public void setProgress(float p0) {
        this.w0 = p0;
        if (this.n0 <= 0) {
            // jump to target [offset 62]
        }
        ViewParent var5 = this.getParent();
        if (this.s0 == null || this.s0 == 0) {
            // jump to target [offset 7]
        }
        if (this.s0 == this.n0) {
            // jump to target [offset 8]
        }
        this.s0 = new View[this.n0];
        if (0 >= this.n0) {
            // jump to target [offset 21]
        }
        Object var16 = var5.q.get(this.q[idx]);
        array[idx] = var16;
        this.x0 = this.s0;
        if (0 >= this.n0) {
            // jump to target [offset 27]
        }
        ViewParent var22 = this.getParent();
        int var23 = var22.getChildCount();
        if (0 >= var23) {
            // jump to target [offset 8]
        }
        View var27 = var22.getChildAt(0);
        return;
    }
}
