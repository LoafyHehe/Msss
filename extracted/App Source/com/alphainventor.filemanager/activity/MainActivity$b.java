// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        CountDownLatch var2 = MainActivity.X0(this.q);
        var2.countDown();
        DrawerLayout var4 = MainActivity.Y0(this.q);
        ViewTreeObserver var5 = var4.getViewTreeObserver();
        var5.removeOnPreDrawListener(this);
        return 1;
    }
}
