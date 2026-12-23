// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.d$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.ab.b;
import com.box.androidsdk.content.requests.BoxResponse;

class d$b implements h$b {

    final b a;
    final d$g b;
    final d c;

    public d$b(d p0, b p1, d$g p2) {
        this.a = p1;
        this.b = p2;
        this.c = p0;
        super();
        return;
    }

    public void a(BoxResponse p0) {
        Logger var1 = d.n0();
        StringBuilder var2 = new StringBuilder("download complete :");
        boolean var3 = p0.c();
        StringBuilder var4 = var2.append(var3);
        String var5 = var2.toString();
        var1.fine(var5);
        boolean var7 = p0.c();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 10]
        }
        this.a.flush();
        Exception var12 = this.a.a();
        this.b.x(var12);
        this.a.close();
        return;
        this.a.close();
        throw this.a;
        this.a.close();
        return;
    }
}
