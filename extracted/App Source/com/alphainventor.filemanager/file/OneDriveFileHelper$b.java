// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.OneDriveFileHelper$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import androidx.fragment.app.Fragment;
import ax.nk.c;
import ax.ok.d;
import ax.pk.d1;
import ax.x6.g1;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

class OneDriveFileHelper$b implements c {

    final String a;
    final g1 b;
    final Fragment c;
    final c$a d;
    final AtomicBoolean e;
    final AtomicInteger f;
    final OneDriveFileHelper g;

    public OneDriveFileHelper$b(OneDriveFileHelper p0, String p1, g1 p2, Fragment p3, c$a p4, AtomicBoolean p5, AtomicInteger p6) {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p0;
        super();
        return;
    }

    public void b(d p0) {
        if (this.d == null || this.d == 0) {
            // jump to target [offset 14]
        }
        OneDriveFileHelper$b$b var4 = new OneDriveFileHelper$b$b(this, this.e, this.f, this.d);
        v.b0(var4);
        return;
    }

    public void c(Object p0) {
        this.d(p0);
        return;
    }

    public void d(d1 p0) {
        AtomicReference var1 = OneDriveFileHelper.p0(this.g);
        var1.set(p0);
        OneDriveFileHelper.q0(this.g, p0, this.a);
        d2 var4 = p0.d();
        a1 var5 = var4.j();
        z0 var6 = var5.a();
        OneDriveFileHelper$b$a var7 = new OneDriveFileHelper$b$a(this, p0, this.b, this.c, this.d, this.e, this.f);
        var6.b(var7);
        return;
    }
}
