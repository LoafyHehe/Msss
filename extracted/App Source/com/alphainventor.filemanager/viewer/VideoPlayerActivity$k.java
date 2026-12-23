// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.viewer.VideoPlayerActivity$k (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

import android.view.SurfaceHolder;

class VideoPlayerActivity$k implements SurfaceHolder$Callback {

    final VideoPlayerActivity q;

    public VideoPlayerActivity$k(VideoPlayerActivity p0) {
        this.q = p0;
        super();
        return;
    }

    public void surfaceChanged(SurfaceHolder p0, int p1, int p2, int p3) {
        return;
    }

    public void surfaceCreated(SurfaceHolder p0) {
        boolean var1 = VideoPlayerActivity.Q(this.q, 1);
        Runnable var2 = VideoPlayerActivity.R(this.q);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 17]
        }
        Runnable var6 = VideoPlayerActivity.R(this.q);
        var6.run();
        Runnable var8 = VideoPlayerActivity.W(this.q, 0);
        return;
    }

    public void surfaceDestroyed(SurfaceHolder p0) {
        boolean var1 = VideoPlayerActivity.Q(this.q, 0);
        return;
    }
}
