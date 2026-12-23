// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.viewer.VideoPlayerActivity$p (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

import ax.i.m;

class VideoPlayerActivity$p extends m {

    final VideoPlayerActivity d;

    public VideoPlayerActivity$p(VideoPlayerActivity p0, boolean p1) {
        this.d = p0;
        super(p1);
        return;
    }

    public void d() {
        boolean var1 = VideoPlayerActivity.Z1(this.d);
        if (var1) {
            boolean var2 = VideoPlayerActivity.T(this.d);
            if (!var2) {
                PlayerView var3 = VideoPlayerActivity.f0(this.d);
                var3.X();
                return;
            }
        }
        this.d.finish();
        return;
    }
}
