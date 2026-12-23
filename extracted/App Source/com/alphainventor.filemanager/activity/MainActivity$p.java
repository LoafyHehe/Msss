// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.activity.MainActivity$p (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import ax.y6.j;
import com.alphainventor.filemanager.bookmark.Bookmark;

class MainActivity$p implements Runnable {

    final Bookmark X;
    final MainActivity Y;
    final j q;

    public MainActivity$p(MainActivity p0, j p1, Bookmark p2) {
        this.q = p1;
        this.X = p2;
        this.Y = p0;
        super();
        return;
    }

    public void run() {
        String var1 = this.X.w();
        this.q.g4(var1);
        return;
    }
}
