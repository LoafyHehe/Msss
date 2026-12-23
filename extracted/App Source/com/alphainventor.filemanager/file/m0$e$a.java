// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.m0$e$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import android.webkit.ValueCallback;
import ax.c7.k;

class m0$e$a implements ValueCallback {

    final Activity a;
    final k b;
    final m0$e c;

    public m0$e$a(m0$e p0, Activity p1, k p2) {
        this.a = p1;
        this.b = p2;
        this.c = p0;
        super();
        return;
    }

    public void a(Boolean p0) {
        m0$e$a$a var1 = new m0$e$a$a(this, this.b);
        m0.E0(this.a, null, var1);
        return;
    }

    public void onReceiveValue(Object p0) {
        this.a(p0);
        return;
    }
}
