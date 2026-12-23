// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.viewer.VideoPlayerActivity$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

import android.view.View;
import ax.c7.c;

class VideoPlayerActivity$a extends c {

    final VideoPlayerActivity Y;

    public VideoPlayerActivity$a(VideoPlayerActivity p0) {
        this.Y = p0;
        super();
        return;
    }

    public static void b(VideoPlayerActivity$a p0, Integer p1) {
        p0.c(p1);
        return;
    }

    private void c(Integer p0) {
        View var1 = VideoPlayerActivity.B0(this.Y);
        var1.setVisibility(8);
        int var3 = p0.intValue();
        if (var3 != a.j) {
            // jump to target [offset 8]
        }
        this.Y.d4();
        return;
        int var9 = this.Y.intValue();
        if (var9 != a.k) {
            // jump to target [offset 10]
        }
        VideoPlayerActivity.C0(this.Y, 2131951934);
        return;
    }

    public void a(View p0) {
        View var1 = VideoPlayerActivity.B0(this.Y);
        var1.setVisibility(0);
        f var3 = new f(this);
        a var4 = new a(this.Y, var3);
        o var5 = var4.i(new Void[0]);
        return;
    }
}
