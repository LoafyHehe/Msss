// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        if (var3 == null || var3 == 0) {
            // jump to target [offset 7]
        }
        boolean var7 = d0.Q(var3);
        this.a.F0.v(2131362546, 0);
        if (0 == null || 0 == 0) {
            // jump to target [offset 40]
        }
        boolean var12 = d0.R(var3);
        Intent var13 = b.Y0(this.a, var3, 1, var12);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 30]
        }
        ImageViewerActivity$s var17 = ImageViewerActivity.e0(this.a, var13);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 22]
        }
        this.a.F0.u(2131362544, var17.a);
        this.a.F0.s(2131362544, var17.b);
        this.a.F0.v(2131362544, 0);
        this.a.F0.v(2131362572, 1);
        this.a.F0.v(2131362529, 0);
        return;
    }

    public void b(boolean p0) {
        b var1 = ImageViewerActivity.Y(this.a);
        var1.onMenuVisibilityChanged(p0);
        return;
    }
}
