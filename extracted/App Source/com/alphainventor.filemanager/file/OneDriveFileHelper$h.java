// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        d1 var2 = OneDriveFileHelper.u0(this.c);
        a var3 = var2.c();
        if (this.d != null && this.d != 0) {
            // jump to target [offset 9]
        }
        this.a.b(0);
        return;
        OneDriveFileHelper$h$a var9 = new OneDriveFileHelper$h$a(this, this.a, this.a);
        0.i(this.d, this.e, var9);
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
