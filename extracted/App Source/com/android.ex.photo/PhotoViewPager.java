// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.android.ex.photo.PhotoViewPager (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.android.ex.photo;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;

public class PhotoViewPager extends ViewPager {

    private float u1;
    private int v1;
    private float w1;
    private float x1;
    private PhotoViewPager$c y1;

    public PhotoViewPager(Context p0, AttributeSet p1) {
        super(p0, p1);
        this.U();
        return;
    }

    private void U() {
        PhotoViewPager$a var1 = new PhotoViewPager$a(this);
        this.Q(1, var1);
        return;
    }

    public boolean onInterceptTouchEvent(MotionEvent p0) {
        if (this.y1 == null || this.y1 == 0) {
            // jump to target [offset 11]
        }
        PhotoViewPager$b var4 = this.y1.a(this.w1, this.x1);
        if (PhotoViewPager$b.q == PhotoViewPager$b.Z) {
            // jump to target [offset 9]
        }
        if (PhotoViewPager$b.q != PhotoViewPager$b.X) {
            // jump to target [offset 3]
        }
        if (PhotoViewPager$b.q == PhotoViewPager$b.Z) {
            // jump to target [offset 9]
        }
        if (PhotoViewPager$b.q != PhotoViewPager$b.Y) {
            // jump to target [offset 3]
        }
        int var17 = p0.getAction();
        if (var17 == 3) {
            // jump to target [offset 4]
        }
        if (var17 != 1) {
            // jump to target [offset 4]
        }
        this.v1 = -1;
        if (var17 == null || var17 == 0) {
            // jump to target [offset 84]
        }
        if (var17 == 2) {
            // jump to target [offset 35]
        }
        if (var17 == 6) {
            // jump to target [offset 3]
        }
        int var34 = p0.getActionIndex();
        int var35 = p0.getPointerId(var34);
        if (var35 != this.v1) {
            // jump to target [offset 89]
        }
        if (var34 != null && var34 != 0) {
            // jump to target [offset 3]
        }
        float var42 = p0.getX(0);
        this.u1 = var42;
        int var44 = p0.getPointerId(0);
        this.v1 = var44;
        if (this.v1 != null && this.v1 != 0) {
            // jump to target [offset 4]
        }
        if (var44 == null || var44 == 0) {
            // jump to target [offset 68]
        }
        if (this.v1 != -1) {
            // jump to target [offset 3]
        }
        int var55 = p0.findPointerIndex(this.v1);
        float var56 = p0.getX(var55);
        if (this.v1 == null || this.v1 == 0) {
            // jump to target [offset 7]
        }
        if (var44 == null || var44 == 0) {
            // jump to target [offset 5]
        }
        this.u1 = var56;
        return 0;
        if (this.v1 == null || this.v1 == 0) {
            // jump to target [offset 11]
        }
        if (this.u1 <= 0) {
            // jump to target [offset 5]
        }
        this.u1 = var56;
        return 0;
        if (var44 == null || var44 == 0) {
            // jump to target [offset 35]
        }
        if (this.u1 >= 0) {
            // jump to target [offset 29]
        }
        this.u1 = var56;
        return 0;
        float var81 = p0.getX();
        this.u1 = var81;
        float var83 = p0.getRawX();
        this.w1 = var83;
        float var85 = p0.getRawY();
        this.x1 = var85;
        int var87 = p0.getPointerId(0);
        this.v1 = var87;
        boolean var89 = super.onInterceptTouchEvent(p0);
        return var89;
        var89.printStackTrace();
        return 0;
    }

    public boolean onTouchEvent(MotionEvent p0) {
        boolean var1 = super.onTouchEvent(p0);
        return var1;
        var1.printStackTrace();
        return 0;
    }

    public void setOnInterceptTouchListener(PhotoViewPager$c p0) {
        this.y1 = p0;
        return;
    }
}
