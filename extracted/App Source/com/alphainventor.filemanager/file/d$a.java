// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.d$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.ab.b;
import com.box.androidsdk.content.requests.BoxResponse;

class d$a implements h$b {

    final b a;
    final d$g b;
    final d c;

    public d$a(d p0, b p1, d$g p2) {
        this.a = p1;
        this.b = p2;
        this.c = p0;
        super();
        return;
    }

    public void a(BoxResponse p0) {
        boolean var1 = p0.c();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 10]
        }
        this.a.flush();
        Exception var6 = this.a.a();
        this.b.x(var6);
        this.a.close();
        return;
        this.a.close();
        throw this.a;
        this.a.close();
        return;
    }
}
