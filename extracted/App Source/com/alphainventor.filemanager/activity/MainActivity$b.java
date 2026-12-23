// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.activity.MainActivity$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

class MainActivity$b implements ViewTreeObserver$OnPreDrawListener {

    final MainActivity q;

    public MainActivity$b(MainActivity p0) {
        this.q = p0;
        super();
        return;
    }

    public boolean onPreDraw() {
        u.c(this.q);
        CountDownLatch var1 = MainActivity.X0(this.q);
        var1.countDown();
        DrawerLayout var2 = MainActivity.Y0(this.q);
        ViewTreeObserver var3 = var2.getViewTreeObserver();
        var3.removeOnPreDrawListener(this);
        return true;
    }
}
