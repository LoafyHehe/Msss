// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (this.q.I0) {
            b var1 = ImageViewerActivity.Y(this.q);
            if (var1 != null) {
                b var2 = ImageViewerActivity.Y(this.q);
                boolean var3 = var2.q();
                if (var3) {
                    this.q.K0.setVisibility(8);
                }
            }
        }
        return;
    }
}
