// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.viewer.ImageViewerActivity$r (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

import ax.q7.o;

class ImageViewerActivity$r extends o {

    final ImageViewerActivity h;

    public ImageViewerActivity$r(ImageViewerActivity p0) {
        this.h = p0;
        super(o$e.Z);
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

    public Boolean w(Void[] p0) {
        t var1 = t.b();
        var1.a();
        boolean var2 = ImageViewerActivity.i0(this.h);
        if (var2) {
            boolean var3 = ImageViewerActivity.j0(this.h);
            if (!var3) {
                String var4 = ImageViewerActivity.l0(this.h);
                File var5 = new File(var4);
                boolean var6 = var5.delete();
            }
        }
        return Boolean.TRUE;
    }

    public void x(Boolean p0) {
        return;
    }
}
