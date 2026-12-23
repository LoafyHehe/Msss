// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.viewer.VideoPlayerActivity$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

import androidx.media3.ui.g0;

class VideoPlayerActivity$c implements g0$a {

    final VideoPlayerActivity X;
    private long q;

    public VideoPlayerActivity$c(VideoPlayerActivity p0) {
        this.X = p0;
        super();
        return;
    }

    public void H(g0 p0, long p1) {
        boolean var1 = VideoPlayerActivity.t0(this.X);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 9]
        }
        VideoPlayerActivity.Q1(this.X);
        this.q = p1;
        return;
    }

    public void K(g0 p0, long p1) {
        if (r3 <= 0) {
            // jump to target [offset 4]
        }
        VideoPlayerActivity.R1(this.X, p1, r7, 0, 0);
        this.q = p1;
        return;
    }

    public void M(g0 p0, long p1, boolean p2) {
        boolean var1 = VideoPlayerActivity.t0(this.X);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 12]
        }
        long var5 = VideoPlayerActivity.S1(this.X, p1, r3);
        VideoPlayerActivity.u0(this.X);
        return;
    }
}
