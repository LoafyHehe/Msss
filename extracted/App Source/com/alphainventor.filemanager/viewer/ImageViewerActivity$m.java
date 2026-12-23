// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.viewer.ImageViewerActivity$m (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

class ImageViewerActivity$m implements Runnable {

    final ImageViewerActivity q;

    public ImageViewerActivity$m(ImageViewerActivity p0) {
        this.q = p0;
        super();
        return;
    }

    public void run() {
        this.q.K0.setAlpha(1065353216);
        if (this.q.I0 == null || this.q.I0 == 0) {
            // jump to target [offset 29]
        }
        b var5 = ImageViewerActivity.Y(this.q);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 23]
        }
        b var9 = ImageViewerActivity.Y(this.q);
        boolean var10 = var9.q();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 11]
        }
        this.q.K0.setVisibility(8);
        return;
    }
}
