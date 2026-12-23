// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.activity.FileProgressActivity$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import ax.r6.i;

class FileProgressActivity$c implements Runnable {

    final i X;
    final FileProgressActivity Y;
    final int q;

    public FileProgressActivity$c(FileProgressActivity p0, int p1, i p2) {
        this.q = p1;
        this.X = p2;
        this.Y = p0;
        super();
        return;
    }

    public void run() {
        ListView var1 = FileProgressActivity.P(this.Y);
        ListView var2 = FileProgressActivity.P(this.Y);
        int var3 = var2.getFirstVisiblePosition();
        View var4 = var1.getChildAt((this.q - var3));
        if (var4 != null) {
            Object var5 = var4.getTag();
            var5.a(this.X, this.q);
        }
        return;
    }
}
