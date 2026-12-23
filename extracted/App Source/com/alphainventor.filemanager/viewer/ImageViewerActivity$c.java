// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.viewer.ImageViewerActivity$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

import java.util.ArrayList;

class ImageViewerActivity$c implements g$a {

    final j$q a;
    final ImageViewerActivity b;

    public ImageViewerActivity$c(ImageViewerActivity p0, j$q p1) {
        this.a = p1;
        this.b = p0;
        super();
        return;
    }

    public void a(g$b p0, String p1, String p2, ArrayList p3, Object p4) {
        boolean var1 = ImageViewerActivity.f0(this.b, true);
        int var2 = p0.ordinal();
        if (ImageViewerActivity$h.a[var2] != 1) {
            if (ImageViewerActivity$h.a[var2] != 2) {
                if (ImageViewerActivity$h.a[var2] != 3) {
                    return;
                }
            }
            e var3 = this.b.u();
            Toast var4 = Toast.makeText(var3, p1, 1);
            var4.show();
            return;
        }
        this.a.a();
        return;
    }

    public void b() {
        return;
    }
}
