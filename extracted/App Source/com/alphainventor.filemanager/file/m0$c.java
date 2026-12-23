// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.m0$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import android.webkit.ValueCallback;
import androidx.fragment.app.Fragment;

class m0$c implements ValueCallback {

    final Activity a;
    final String b;
    final int c;
    final Fragment d;
    final c$a e;
    final m0 f;

    public m0$c(m0 p0, Activity p1, String p2, int p3, Fragment p4, c$a p5) {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p0;
        super();
        return;
    }

    public void a(Boolean p0) {
        m0$c$a var1 = new m0$c$a(this, this.c, this.a, this.d, this.e);
        m0.E0(this.a, this.b, var1);
        return;
    }

    public void onReceiveValue(Object p0) {
        this.a(p0);
        return;
    }
}
