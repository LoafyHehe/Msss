// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (var1 == 0) {
            if (0 < this.n0.length) {
                boolean var2 = this.n0[0].isShown();
                if (!var2) {
                } else {
                    this.n0[0].getLocationOnScreen(this.o0);
                    float var3 = p0.getRawX();
                    float var4 = p0.getRawY();
                    if (1 >= 0) {
                        int var5 = this.n0[0].getWidth();
                        if ((var3 - this.o0[0]) < 0) {
                            if ((var3 - this.o0[0]) >= 0) {
                                int var6 = this.n0[0].getHeight();
                                if (var6 >= 0) { break; }
                                return false;
                            }
                        }
                    }
                }
                continue;
            }
        }
        boolean var7 = super.dispatchTouchEvent(p0);
        return var7;
    }

    public void setExcludedViews(View[] p0) {
        this.n0 = p0;
        return;
    }
}
