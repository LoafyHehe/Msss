// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.viewer.ImageViewerActivity$k (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

class ImageViewerActivity$k implements d0$d {

    final ImageViewerActivity a;

    public ImageViewerActivity$k(ImageViewerActivity p0) {
        this.a = p0;
        super();
        return;
    }

    public void a(boolean p0) {
        ImageViewerActivity.p0(this.a);
        b var1 = this.a.Q0();
        boolean var2 = var1.d1();
        if (var2) {
            ImageViewerActivity.q0(this.a);
        }
        return;
    }

    public void b(boolean p0) {
        ImageViewerActivity.p0(this.a);
        if (p0) {
            b var1 = ImageViewerActivity.Y(this.a);
            var1.n1(false);
        }
        b var2 = ImageViewerActivity.Y(this.a);
        boolean var3 = var2.q();
        if (var3) {
            b var4 = ImageViewerActivity.Y(this.a);
            var4.m();
        }
        Window var5 = this.a.getWindow();
        if (var5 != null) {
            Window var6 = this.a.getWindow();
            var6.clearFlags(128);
        }
        return;
    }

    public void c(boolean p0) {
        ImageViewerActivity.p0(this.a);
        if (p0) {
            b var1 = ImageViewerActivity.Y(this.a);
            var1.n1(false);
        }
        Window var2 = this.a.getWindow();
        if (var2 != null) {
            Window var3 = this.a.getWindow();
            var3.clearFlags(128);
        }
        return;
    }

    public void d(boolean p0) {
        if (p0) {
            b var1 = ImageViewerActivity.Y(this.a);
            var1.n1(true);
        }
        b var2 = this.a.Q0();
        boolean var3 = var2.d1();
        if (var3) {
            ImageViewerActivity.o0(this.a);
        }
        Window var4 = this.a.getWindow();
        if (var4 != null) {
            Window var5 = this.a.getWindow();
            var5.addFlags(128);
        }
        return;
    }
}
