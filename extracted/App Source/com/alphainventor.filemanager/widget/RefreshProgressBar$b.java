// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.widget.RefreshProgressBar$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.widget;

import android.view.animation.Interpolator;

class RefreshProgressBar$b implements Interpolator {

    private RefreshProgressBar$b() {
        super();
        return;
    }

    public RefreshProgressBar$b(RefreshProgressBar$a p0) {
        this();
        return;
    }

    public float getInterpolation(float p0) {
        double var1 = Math.pow(4611686018427387904L, ((double) p0));
        return (((float) var1) - 1065353216);
    }
}
