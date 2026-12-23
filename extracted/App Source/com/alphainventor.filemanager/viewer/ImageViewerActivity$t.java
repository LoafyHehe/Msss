// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.viewer.ImageViewerActivity$t (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

import ax.q7.o;
import com.alphainventor.filemanager.file.j;

class ImageViewerActivity$t extends o {

    private j h;
    final ImageViewerActivity i;

    public ImageViewerActivity$t(ImageViewerActivity p0, j p1) {
        this.i = p0;
        super(o$e.Z);
        this.h = p1;
        return;
    }

    public Object g(Object[] p0) {
        Boolean var1 = this.w(p0);
        return var1;
    }

    public void o() {
        return;
    }

    public void q(Object p0) {
        this.x(p0);
        return;
    }

    public void r() {
        super.r();
        return;
    }

    public Boolean w(Void[] p0) {
        boolean var1 = ImageViewerActivity.h0(this.i, this.h);
        Boolean var2 = Boolean.valueOf(var1);
        return var2;
    }

    public void x(Boolean p0) {
        boolean var1 = p0.booleanValue();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 12]
        }
        f var5 = this.i.j();
        var5.l1();
        return;
        Toast var8 = Toast.makeText(this.i, 2131951934, 0);
        var8.show();
        return;
    }
}
