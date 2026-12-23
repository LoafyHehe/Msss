// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.viewer.ImageViewerActivity$i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

class ImageViewerActivity$i implements Runnable {

    final ImageViewerActivity q;

    public ImageViewerActivity$i(ImageViewerActivity p0) {
        this.q = p0;
        super();
        return;
    }

    public void run() {
        b var1 = ImageViewerActivity.Y(this.q);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 26]
        }
        b var5 = ImageViewerActivity.Y(this.q);
        boolean var6 = var5.q();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 14]
        }
        if (this.q.H0 == null || this.q.H0 == 0) {
            // jump to target [offset 8]
        }
        this.q.I0 = 1;
        ImageViewerActivity.Z(this.q);
        return;
    }
}
