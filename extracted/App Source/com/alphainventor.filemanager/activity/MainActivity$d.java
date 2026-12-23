// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.activity.MainActivity$d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import android.content.Intent;

class MainActivity$d implements Runnable {

    final MainActivity X;
    final Intent q;

    public MainActivity$d(MainActivity p0, Intent p1) {
        this.q = p1;
        this.X = p0;
        super();
        return;
    }

    public void run() {
        this.X.startActivity(this.q);
        return;
    }
}
