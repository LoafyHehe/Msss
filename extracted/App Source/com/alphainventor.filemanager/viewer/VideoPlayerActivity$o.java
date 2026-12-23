// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (var1) {
            if (this.q.b3) {
                ExoPlayer var2 = VideoPlayerActivity.B1(this.q);
                if (var2 != null) {
                    ExoPlayer var3 = VideoPlayerActivity.B1(this.q);
                    boolean var4 = var3.m();
                    if (!var4) {
                        ExoPlayer var5 = VideoPlayerActivity.B1(this.q);
                        var5.Q(true);
                    }
                }
            }
            VideoPlayerActivity.O1(this.q);
        }
        return;
    }
}
