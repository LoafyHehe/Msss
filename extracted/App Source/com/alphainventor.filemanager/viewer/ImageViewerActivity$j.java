// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        if (var1 == null || var1 == 0) {
            // jump to target [offset 30]
        }
        boolean var5 = this.q.isFinishing();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 22]
        }
        boolean var9 = ImageViewerActivity.n0(this.q);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 3]
        }
        boolean var13 = ImageViewerActivity.m0(this.q, 0);
        ImageViewerActivity.o0(this.q);
        return;
    }
}
