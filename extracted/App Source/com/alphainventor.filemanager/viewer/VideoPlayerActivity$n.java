// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.viewer.VideoPlayerActivity$n (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

class VideoPlayerActivity$n implements View$OnSystemUiVisibilityChangeListener {

    final VideoPlayerActivity a;

    public VideoPlayerActivity$n(VideoPlayerActivity p0) {
        this.a = p0;
        super();
        return;
    }

    public void onSystemUiVisibilityChange(int p0) {
        if (p0 == 0) {
            int var1 = VideoPlayerActivity.o1(this.a);
            if (var1 == 3846) {
                this.a.q4(false);
            }
        }
        return;
    }
}
