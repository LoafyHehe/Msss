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
        if (var3 == null || var3 == 0) {
            // jump to target [offset 23]
        }
        if (var3 == 2) {
            // jump to target [offset 3]
        }
        float var10 = Math.abs(var2);
        if (var10 <= 0) {
            // jump to target [offset 4]
        }
        return 1;
        return var1;
        this.v1 = this.u1;
        return var1;
        return 0;
    }
}
