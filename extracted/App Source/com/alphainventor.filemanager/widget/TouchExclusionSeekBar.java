// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.widget.TouchExclusionSeekBar (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import ax.u.u;

public class TouchExclusionSeekBar extends u {

    private View[] n0;
    private final int[] o0;

    public TouchExclusionSeekBar(Context p0, AttributeSet p1) {
        super(p0, p1);
        this.n0 = new View[0];
        this.o0 = new int[2];
        return;
    }

    public boolean dispatchTouchEvent(MotionEvent p0) {
        int var1 = p0.getActionMasked();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 75]
        }
        if (0 >= r1) {
            // jump to target [offset 68]
        }
        boolean var8 = this.n0[0].isShown();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 3]
        }
        this.n0[0].getLocationOnScreen(this.o0);
        float var13 = p0.getRawX();
        float var14 = p0.getRawY();
        if (1 < 0) {
            // jump to target [offset 25]
        }
        int var18 = this.n0[0].getWidth();
        if (var13 >= 0) {
            // jump to target [offset 16]
        }
        if (var13 < 0) {
            // jump to target [offset 12]
        }
        int var25 = this.n0[0].getHeight();
        if (var25 >= 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var30 = super.dispatchTouchEvent(p0);
        return var30;
    }

    public void setExcludedViews(View[] p0) {
        this.n0 = p0;
        return;
    }
}
