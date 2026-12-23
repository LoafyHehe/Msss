// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.viewer.VideoPlayerActivity$x$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

class VideoPlayerActivity$x$a implements Runnable {

    final VideoPlayerActivity$x q;

    public VideoPlayerActivity$x$a(VideoPlayerActivity$x p0) {
        this.q = p0;
        super();
        return;
    }

    public void run() {
        boolean var1 = this.q.a.isFinishing();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return;
        this.q.a.setRequestedOrientation(-1);
        return;
    }
}
