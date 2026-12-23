// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.viewer.ImageViewerActivity$p (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

class ImageViewerActivity$p implements e$g {

    final ImageViewerActivity a;

    public ImageViewerActivity$p(ImageViewerActivity p0) {
        this.a = p0;
        super();
        return;
    }

    public void a() {
        b var1 = this.a.Q0();
        String var2 = var1.X0();
        j var3 = ImageViewerActivity.d0(this.a, var2);
        if (var3 != null) {
            boolean var4 = d0.Q(var3);
        } else {
        }
        this.a.F0.v(2131362546, false);
        if (0 != 0) {
            boolean var5 = d0.R(var3);
            Intent var6 = b.Y0(this.a, var3, true, var5);
            if (var6 != null) {
                ImageViewerActivity$s var7 = ImageViewerActivity.e0(this.a, var6);
                if (var7 != null) {
                    this.a.F0.u(2131362544, var7.a);
                    this.a.F0.s(2131362544, var7.b);
                } else {
                }
            }
        }
        this.a.F0.v(2131362544, false);
        this.a.F0.v(2131362572, true);
        this.a.F0.v(2131362529, false);
        return;
    }

    public void b(boolean p0) {
        b var1 = ImageViewerActivity.Y(this.a);
        var1.onMenuVisibilityChanged(p0);
        return;
    }
}
