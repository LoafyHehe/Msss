// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.viewer.ImageViewerActivity$j (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

class ImageViewerActivity$j implements Runnable {

    final ImageViewerActivity q;

    public ImageViewerActivity$j(ImageViewerActivity p0) {
        this.q = p0;
        super();
        return;
    }

    public void run() {
        boolean var1 = ImageViewerActivity.k0(this.q);
        if (var1) {
            boolean var2 = this.q.isFinishing();
            if (!var2) {
                boolean var3 = ImageViewerActivity.n0(this.q);
                if (var3) {
                } else {
                    boolean var4 = ImageViewerActivity.m0(this.q, false);
                    ImageViewerActivity.o0(this.q);
                }
            }
        }
        return;
    }
}
