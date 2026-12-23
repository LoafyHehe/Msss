// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.viewer.ImageViewerActivity$g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

import java.util.ArrayList;

class ImageViewerActivity$g implements g$a {

    final j$q a;
    final ImageViewerActivity b;

    public ImageViewerActivity$g(ImageViewerActivity p0, j$q p1) {
        this.a = p1;
        this.b = p0;
        super();
        return;
    }

    public void a(g$b p0, String p1, String p2, ArrayList p3, Object p4) {
        boolean var1 = ImageViewerActivity.f0(this.b, true);
        if (p0 == g$b.X) {
            this.a.a();
            return;
        }
        if (p0 != g$b.Y) {
            if (p0 == g$b.Z) {
            } else {
                return;
            }
        }
        Toast var2 = Toast.makeText(this.b, p1, 1);
        var2.show();
        return;
    }

    public void b() {
        return;
    }
}
