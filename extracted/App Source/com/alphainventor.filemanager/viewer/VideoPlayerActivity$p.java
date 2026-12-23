// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        if (var1 == null || var1 == 0) {
            // jump to target [offset 20]
        }
        boolean var5 = VideoPlayerActivity.T(this.d);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 12]
        }
        PlayerView var9 = VideoPlayerActivity.f0(this.d);
        var9.X();
        return;
        this.d.finish();
        return;
    }
}
