// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.viewer.VideoPlayerActivity$q (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

import android.view.animation.Animation;
import android.widget.ImageView;

class VideoPlayerActivity$q implements Animation$AnimationListener {

    final ImageView a;
    final VideoPlayerActivity b;

    public VideoPlayerActivity$q(VideoPlayerActivity p0, ImageView p1) {
        this.a = p1;
        this.b = p0;
        super();
        return;
    }

    public void onAnimationEnd(Animation p0) {
        this.a.setVisibility(8);
        AlphaAnimation var1 = new AlphaAnimation(1065353216, 0);
        var1.setDuration(750L, 0);
        DecelerateInterpolator var2 = new DecelerateInterpolator();
        var1.setInterpolator(var2);
        this.a.startAnimation(var1);
        return;
    }

    public void onAnimationRepeat(Animation p0) {
        return;
    }

    public void onAnimationStart(Animation p0) {
        return;
    }
}
