// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (p0 == g$b.X) {
            boolean var1 = this.d.x0.removeAll(this.a);
            boolean var2 = this.d.x0.isEmpty();
            if (var2) {
                Toast var3 = Toast.makeText(this.d, p1, 1);
                var3.show();
                this.d.finish();
                return;
            }
            f var4 = this.d.j();
            int var5 = this.d.x0.size();
            int var6 = Math.min(this.b, (var5 - 1));
            var4.y0(var6);
            f var7 = this.d.j();
            var7.k1();
            if (p3 != null) {
                int var8 = p3.size();
                int var9 = this.a.size();
                if (var8 == var9) {
                    this.d.B1(this.a, this.c, p1, p3);
                    return;
                }
            }
            this.d.A1(p1, -1);
            return;
        }
        this.d.A1(p1, 0);
        return;
    }

    public void b() {
        f var1 = this.d.j();
        var1.r0();
        return;
    }
}
