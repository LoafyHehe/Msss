// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.activity.MainActivity$g0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import android.view.View;
import android.view.animation.Animation;

class MainActivity$g0 implements Animation$AnimationListener {

    final View a;
    final MainActivity b;

    public MainActivity$g0(MainActivity p0, View p1) {
        this.a = p1;
        this.b = p0;
        super();
        return;
    }

    public void onAnimationEnd(Animation p0) {
        View var1 = MainActivity.r1(this.b);
        if (var1 != this.a) {
            // jump to target [offset 23]
        }
        this.a.setVisibility(8);
        View var6 = MainActivity.s1(this.b, 0);
        String var7 = MainActivity.p1(this.b, 0);
        this.b.K0();
        return;
    }

    public void onAnimationRepeat(Animation p0) {
        return;
    }

    public void onAnimationStart(Animation p0) {
        return;
    }
}
