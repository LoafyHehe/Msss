// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (var1 != null) {
            b var2 = ImageViewerActivity.Y(this.q);
            boolean var3 = var2.q();
            if (var3) {
                if (this.q.H0) {
                    this.q.I0 = true;
                    ImageViewerActivity.Z(this.q);
                }
            }
        }
        return;
    }
}
