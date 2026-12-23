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
        if (!var1) {
            VideoPlayerActivity.Q1(this.X);
            this.q = p1;
        }
        return;
    }

    public void K(g0 p0, long p1) {
        if (Long.compare(this.q, p1) <= 0) {
        }
        VideoPlayerActivity.R1(this.X, p1, false, false);
        this.q = p1;
        return;
    }

    public void M(g0 p0, long p1, boolean p2) {
        boolean var1 = VideoPlayerActivity.t0(this.X);
        if (var1) {
            long var2 = VideoPlayerActivity.S1(this.X, p1);
            VideoPlayerActivity.u0(this.X);
        }
        return;
    }
}
