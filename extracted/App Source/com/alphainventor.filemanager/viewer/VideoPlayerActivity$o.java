// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.viewer.VideoPlayerActivity$o (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

import android.os.Bundle;
import ax.w1.q;

class VideoPlayerActivity$o implements q {

    final VideoPlayerActivity q;

    public VideoPlayerActivity$o(VideoPlayerActivity p0) {
        this.q = p0;
        super();
        return;
    }

    public void a(String p0, Bundle p1) {
        boolean var1 = p1.getBoolean("result");
        if (var1 == null || var1 == 0) {
            // jump to target [offset 41]
        }
        if (this.q.b3 == null || this.q.b3 == 0) {
            // jump to target [offset 30]
        }
        ExoPlayer var8 = VideoPlayerActivity.B1(this.q);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 24]
        }
        ExoPlayer var12 = VideoPlayerActivity.B1(this.q);
        boolean var13 = var12.m();
        if (var13 != null && var13 != 0) {
            // jump to target [offset 12]
        }
        ExoPlayer var17 = VideoPlayerActivity.B1(this.q);
        var17.Q(1);
        VideoPlayerActivity.O1(this.q);
        return;
    }
}
