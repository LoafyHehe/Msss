// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.widget.NoChildScrollViewPager (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;

public class NoChildScrollViewPager extends ViewPager {

    private int u1;
    private float v1;

    public NoChildScrollViewPager(Context p0, AttributeSet p1) {
        super(p0, p1);
        this.U(p0);
        return;
    }

    public void U(Context p0) {
        ViewConfiguration var1 = ViewConfiguration.get(p0);
        int var2 = var1.getScaledTouchSlop();
        this.u1 = var2;
        return;
    }

    public boolean onInterceptTouchEvent(MotionEvent p0) {
        boolean var1 = super.onInterceptTouchEvent(p0);
        float var2 = p0.getX();
        int var3 = p0.getActionMasked();
        if (var3 != 0) {
            if (var3 == 2) {
                float var4 = Math.abs((var2 - this.v1));
                if (Float.compare(var4, ((float) this.u1)) > 0) {
                    return true;
                }
            }
            return var1;
        }
        this.v1 = var2;
        return var1;
        return false;
    }
}
