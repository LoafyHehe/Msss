// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.OneDriveFileHelper$h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import android.content.Context;
import ax.nk.c;
import ax.ok.d;
import ax.pk.d1;

class OneDriveFileHelper$h implements c {

    final c a;
    final d1 b;
    final Context c;
    final Activity d;
    final String e;

    public OneDriveFileHelper$h(c p0, d1 p1, Context p2, Activity p3, String p4) {
        this.a = p0;
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        super();
        return;
    }

    public void b(d p0) {
        OneDriveFileHelper.t0(this.c);
        d1 var1 = OneDriveFileHelper.u0(this.c);
        a var2 = var1.c();
        if (this.d == null) {
            this.a.b(null);
            return;
        }
        OneDriveFileHelper$h$a var3 = new OneDriveFileHelper$h$a(this, this.a, var1);
        var2.i(this.d, this.e, var3);
        return;
    }

    public void c(Object p0) {
        this.d(p0);
        return;
    }

    public void d(Void p0) {
        this.a.c(this.b);
        return;
    }
}
