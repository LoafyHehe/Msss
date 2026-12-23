// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.widget.RefreshProgressBar$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.widget;

import android.animation.ValueAnimator;

class RefreshProgressBar$a implements ValueAnimator$AnimatorUpdateListener {

    final RefreshProgressBar a;

    public RefreshProgressBar$a(RefreshProgressBar p0) {
        this.a = p0;
        super();
        return;
    }

    public void onAnimationUpdate(ValueAnimator p0) {
        this.a.invalidate();
        return;
    }
}
