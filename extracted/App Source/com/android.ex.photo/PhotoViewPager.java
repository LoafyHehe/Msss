// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        this.Q(true, var1);
        return;
    }

    public boolean onInterceptTouchEvent(MotionEvent p0) {
        if (this.y1 != null) {
            PhotoViewPager$b var1 = this.y1.a(this.w1, this.x1);
        } else {
        }
        if (PhotoViewPager$b.q != PhotoViewPager$b.Z) {
            if (PhotoViewPager$b.q == PhotoViewPager$b.X) {
            } else {
            }
        }
        if (PhotoViewPager$b.q != PhotoViewPager$b.Z) {
            if (PhotoViewPager$b.q == PhotoViewPager$b.Y) {
            } else {
            }
        }
        int var2 = p0.getAction();
        if ((var2 & var2) != 3) {
            if ((var2 & var2) != 1) { break; }
        }
        this.v1 = -1;
        if ((var2 & var2) != 0) {
            if ((var2 & var2) != 2) {
                if ((var2 & var2) != 6) {
                } else {
                    int var3 = p0.getActionIndex();
                    int var4 = p0.getPointerId(var3);
                    if (var4 == this.v1) {
                        if (var3 == 0) {
                        } else {
                        }
                        float var5 = p0.getX(0);
                        this.u1 = var5;
                        int var6 = p0.getPointerId(0);
                        this.v1 = var6;
                        if (1 == 0) {
                            if (1 == 0) { break; }
                        }
                        if (this.v1 == -1) {
                        } else {
                            int var7 = p0.findPointerIndex(this.v1);
                            float var8 = p0.getX(var7);
                            if (1 != 0) {
                                if (1 == 0) { break; }
                                this.u1 = var8;
                                return false;
                            }
                            if (1 != 0) {
                                if (this.u1 <= 0) { break; }
                                this.u1 = var8;
                                return false;
                            }
                            if (1 != 0) {
                                if (this.u1 >= 0) { break; }
                                this.u1 = var8;
                                return false;
                                float var9 = p0.getX();
                                this.u1 = var9;
                                float var10 = p0.getRawX();
                                this.w1 = var10;
                                float var11 = p0.getRawY();
                                this.x1 = var11;
                                int var12 = p0.getPointerId(0);
                                this.v1 = var12;
                            }
                        }
                    }
                }
            }
        }
        boolean var13 = super.onInterceptTouchEvent(p0);
        return var13;
        var14.printStackTrace();
        return false;
    }

    public boolean onTouchEvent(MotionEvent p0) {
        boolean var1 = super.onTouchEvent(p0);
        return var1;
        var2.printStackTrace();
        return false;
    }

    public void setOnInterceptTouchListener(PhotoViewPager$c p0) {
        this.y1 = p0;
        return;
    }
}
