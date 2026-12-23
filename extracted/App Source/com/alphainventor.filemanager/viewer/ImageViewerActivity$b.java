// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.viewer.ImageViewerActivity$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

import android.view.View;
import ax.c7.c;
import java.util.List;

class ImageViewerActivity$b extends c {

    final List Y;
    final List Z;
    final List n0;
    final ImageViewerActivity o0;

    public ImageViewerActivity$b(ImageViewerActivity p0, List p1, List p2, List p3) {
        this.Y = p1;
        this.Z = p2;
        this.n0 = p3;
        this.o0 = p0;
        super();
        return;
    }

    public void a(View p0) {
        a var1 = a.i();
        a$b var2 = var1.m("menu_image_viewer", "undo_delete");
        a$b var3 = var2.c("loc", "image_viewer");
        var3.e();
        ImageViewerActivity$b$a var4 = new ImageViewerActivity$b$a(this, this.Z, this.n0);
        y.n(this.o0, this.o0.D0, this.Y, var4);
        return;
    }
}
