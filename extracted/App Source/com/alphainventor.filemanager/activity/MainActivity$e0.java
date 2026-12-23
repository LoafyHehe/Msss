// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.activity.MainActivity$e0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import android.view.View;
import ax.c7.c;

class MainActivity$e0 extends c {

    final MainActivity Y;

    public MainActivity$e0(MainActivity p0, long p1) {
        this.Y = p0;
        super(p1, r3);
        return;
    }

    public void a(View p0) {
        j var1 = this.Y.J1();
        if ((var1 instanceof a0)) {
            var1.cb("toolbar_back");
            return;
        }
        if ((var1 instanceof i1)) {
            boolean var2 = FtpServerService.x();
            if (var2) {
                var1.k6();
                return;
            }
        }
        this.Y.y2(true, "toolbar_back");
        return;
    }
}
