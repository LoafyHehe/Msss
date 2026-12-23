// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.x$c$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.webkit.ValueCallback;
import ax.c7.k;
import com.alphainventor.filemanager.activity.a;

class x$c$a implements ValueCallback {

    final a a;
    final String b;
    final k c;
    final x$c d;

    public x$c$a(x$c p0, a p1, String p2, k p3) {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p0;
        super();
        return;
    }

    public void a(Boolean p0) {
        x$c$a$a var1 = new x$c$a$a(this, this.b, this.c);
        x.u1(this.a, this.b, var1);
        return;
    }

    public void onReceiveValue(Object p0) {
        this.a(p0);
        return;
    }
}
