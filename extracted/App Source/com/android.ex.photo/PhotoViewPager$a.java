// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.android.ex.photo.PhotoViewPager$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.android.ex.photo;

import android.view.View;

class PhotoViewPager$a implements ViewPager$k {

    final PhotoViewPager a;

    public PhotoViewPager$a(PhotoViewPager p0) {
        this.a = p0;
        super();
        return;
    }

    public void a(View p0, float p1) {
        if (Float.compare(p1, 0) >= 0) {
            if (Float.compare(p1, 1065353216) < 0) {
                int var1 = p0.getWidth();
                p0.setTranslationX(((-p1) * ((float) var1)));
                float var2 = Math.max(0, (1065353216 - p1));
                p0.setAlpha(var2);
                float var3 = Math.max(0, (1065353216 - (p1 * 1050253722)));
                p0.setScaleX(var3);
                p0.setScaleY(var3);
                return;
                p0.setTranslationX(0);
                p0.setAlpha(1065353216);
                p0.setScaleX(1065353216);
                p0.setScaleY(1065353216);
                return;
            }
        }
        p0.setTranslationX(0);
        p0.setAlpha(1065353216);
        p0.setScaleX(1065353216);
        p0.setScaleY(1065353216);
        return;
    }
}
