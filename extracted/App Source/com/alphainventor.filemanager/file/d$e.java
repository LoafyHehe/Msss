// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.d$e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import com.box.androidsdk.content.requests.BoxResponse;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

class d$e implements h$b {

    final AtomicBoolean a;
    final AtomicInteger b;
    final c$a c;
    final d d;

    public d$e(d p0, AtomicBoolean p1, AtomicInteger p2, c$a p3) {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p0;
        super();
        return;
    }

    public void a(BoxResponse p0) {
        boolean var1 = this.a.get();
        if (!var1) {
            this.a.set(true);
            this.b.set(3);
            boolean var2 = this.d.a();
            if (!var2) {
                d$e$a var3 = new d$e$a(this, this.c);
                this.d.i0(var3);
            }
        }
        return;
    }
}
