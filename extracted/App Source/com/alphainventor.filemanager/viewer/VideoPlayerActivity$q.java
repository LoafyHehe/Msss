// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        AlphaAnimation var2 = new AlphaAnimation(1065353216, 0);
        var2.setDuration(750L, 0);
        DecelerateInterpolator var4 = new DecelerateInterpolator();
        var2.setInterpolator(var4);
        this.a.startAnimation(var2);
        return;
    }

    public void onAnimationRepeat(Animation p0) {
        return;
    }

    public void onAnimationStart(Animation p0) {
        return;
    }
}
