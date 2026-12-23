// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.OneDriveFileHelper$j$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.c7.k;
import ax.nk.c;
import ax.ok.d;
import ax.pk.d1;

class OneDriveFileHelper$j$a implements c {

    final k a;
    final OneDriveFileHelper$j b;

    public OneDriveFileHelper$j$a(OneDriveFileHelper$j p0, k p1) {
        this.a = p1;
        this.b = p0;
        super();
        return;
    }

    public void b(d p0) {
        if (this.a == null || this.a == 0) {
            // jump to target [offset 10]
        }
        OneDriveFileHelper$j$a$b var4 = new OneDriveFileHelper$j$a$b(this, this.a);
        v.b0(var4);
        return;
    }

    public void c(Object p0) {
        this.d(p0);
        return;
    }

    public void d(d1 p0) {
        a var1 = p0.c();
        String var2 = var1.f();
        int var3 = this.b.q();
        this.b.r(var3, var2, "", "");
        if (this.a == null || this.a == 0) {
            // jump to target [offset 10]
        }
        OneDriveFileHelper$j$a$a var8 = new OneDriveFileHelper$j$a$a(this, this.a, var3);
        v.b0(var8);
        return;
    }
}
