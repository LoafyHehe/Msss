// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.viewer.a$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

import android.os.Handler;
import android.os.Message;

class a$a extends Handler {

    final a a;

    public a$a(a p0) {
        this.a = p0;
        super();
        return;
    }

    public a$a(a p0, Handler p1) {
        this.a = p0;
        Looper var2 = p1.getLooper();
        super(var2);
        return;
    }

    public void handleMessage(Message p0) {
        if (p0.what != 2) {
            // jump to target [offset 8]
        }
        a.a(this.a);
        return;
        a.i(this.a, "Unknown message ");
        return;
    }
}
