// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.viewer.ImageViewerActivity$e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

import com.alphainventor.filemanager.file.j;
import java.io.File;

class ImageViewerActivity$e implements j$q {

    final j a;
    final File b;
    final ImageViewerActivity c;

    public ImageViewerActivity$e(ImageViewerActivity p0, j p1, File p2) {
        this.a = p1;
        this.b = p2;
        this.c = p0;
        super();
        return;
    }

    public void a() {
        e var1 = this.c.u();
        if (var1 != null) {
            e var2 = this.c.u();
            String var3 = this.a.m();
            w.m0(var2, var3, this.b);
        }
        return;
    }
}
