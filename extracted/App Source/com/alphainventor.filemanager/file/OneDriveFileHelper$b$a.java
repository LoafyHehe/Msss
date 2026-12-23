// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.OneDriveFileHelper$b$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import androidx.fragment.app.Fragment;
import ax.nk.c;
import ax.ok.d;
import ax.pk.d1;
import ax.x6.g1;
import com.microsoft.graph.extensions.Drive;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

class OneDriveFileHelper$b$a implements c {

    final d1 a;
    final g1 b;
    final Fragment c;
    final c$a d;
    final AtomicBoolean e;
    final AtomicInteger f;
    final OneDriveFileHelper$b g;

    public OneDriveFileHelper$b$a(OneDriveFileHelper$b p0, d1 p1, g1 p2, Fragment p3, c$a p4, AtomicBoolean p5, AtomicInteger p6) {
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
        OneDriveFileHelper$b$a$b var1 = new OneDriveFileHelper$b$a$b(this, this.e, this.f, this.d, p0);
        v.b0(var1);
        return;
    }

    public void c(Object p0) {
        this.d(p0);
        return;
    }

    public void d(Drive p0) {
        Drive var1 = OneDriveFileHelper.r0(this.g.g, p0);
        OneDriveFileHelper.s0(this.g.g, this.a, this.b, this.c);
        if (this.d == null || this.d == 0) {
            // jump to target [offset 14]
        }
        OneDriveFileHelper$b$a$a var6 = new OneDriveFileHelper$b$a$a(this, this.e, this.f, this.d);
        v.b0(var6);
        return;
    }
}
