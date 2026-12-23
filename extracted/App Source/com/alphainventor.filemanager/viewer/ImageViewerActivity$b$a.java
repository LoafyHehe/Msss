// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        if (p0 != g$b.X) {
            // jump to target [offset 112]
        }
        int var4 = this.c.o0.x0.size();
        int var5 = this.a.size();
        if (0 >= var5) {
            // jump to target [offset 63]
        }
        Object var9 = this.b.get(0);
        int var10 = var9.intValue();
        if (var10 >= 0) {
            // jump to target [offset 11]
        }
        int var14 = this.c.o0.x0.size();
        int var15 = this.c.o0.x0.size();
        int var16 = Math.min(var14, var15);
        Object var17 = this.a.get(0);
        this.c.o0.x0.add(var16, var17);
        int var19 = Math.min(var4, var16);
        f var20 = this.c.o0.j();
        var20.y0(var19);
        f var22 = this.c.o0.j();
        var22.k1();
        this.c.o0.A1(p1, -1);
        return;
        this.c.o0.x0.o0.A1(p1, 0);
        return;
    }

    public void b() {
        return;
    }
}
