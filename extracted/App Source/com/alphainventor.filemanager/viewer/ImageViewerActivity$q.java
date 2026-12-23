// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.viewer.ImageViewerActivity$q (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

import java.util.ArrayList;

class ImageViewerActivity$q implements g$a {

    final ArrayList a;
    final int b;
    final ArrayList c;
    final ImageViewerActivity d;

    public ImageViewerActivity$q(ImageViewerActivity p0, ArrayList p1, int p2, ArrayList p3) {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p0;
        super();
        return;
    }

    public void a(g$b p0, String p1, String p2, ArrayList p3, Object p4) {
        if (p0 != g$b.X) {
            // jump to target [offset 99]
        }
        boolean var4 = this.d.x0.removeAll(this.a);
        boolean var5 = this.d.x0.isEmpty();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 15]
        }
        Toast var9 = Toast.makeText(this.d, p1, 1);
        var9.show();
        this.d.finish();
        return;
        f var13 = this.d.j();
        int var14 = this.d.x0.size();
        int var15 = Math.min(this.b, var14);
        var13.y0(var15);
        f var17 = this.d.j();
        var17.k1();
        if (p3 == null || p3 == 0) {
            // jump to target [offset 24]
        }
        int var22 = p3.size();
        int var23 = this.a.size();
        if (var22 != var23) {
            // jump to target [offset 12]
        }
        this.d.B1(this.a, this.c, p1, p3);
        return;
        this.d.A1(p1, -1);
        return;
        this.c.A1(p1, 0);
        return;
    }

    public void b() {
        f var1 = this.d.j();
        var1.r0();
        return;
    }
}
