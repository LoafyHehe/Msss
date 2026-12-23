// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.viewer.ImageViewerActivity$b$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

import java.util.ArrayList;
import java.util.List;

class ImageViewerActivity$b$a implements g$a {

    final List a;
    final List b;
    final ImageViewerActivity$b c;

    public ImageViewerActivity$b$a(ImageViewerActivity$b p0, List p1, List p2) {
        this.a = p1;
        this.b = p2;
        this.c = p0;
        super();
        return;
    }

    public void a(g$b p0, String p1, String p2, ArrayList p3, Object p4) {
        if (p0 == g$b.X) {
            int var1 = this.c.o0.x0.size();
            int var2 = this.a.size();
            if (0 < var2) {
                Object var3 = this.b.get(0);
                int var4 = var3.intValue();
                if (var4 < 0) {
                    int var5 = this.c.o0.x0.size();
                } else {
                    int var6 = this.c.o0.x0.size();
                    int var7 = Math.min(var4, var6);
                }
                Object var8 = this.a.get(0);
                this.c.o0.x0.add(var7, var8);
                int var9 = Math.min(var1, var7);
                continue;
            }
            f var10 = this.c.o0.j();
            var10.y0(var1);
            f var11 = this.c.o0.j();
            var11.k1();
            this.c.o0.A1(p1, -1);
            return;
        }
        this.c.o0.A1(p1, 0);
        return;
    }

    public void b() {
        return;
    }
}
