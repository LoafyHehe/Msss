// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.activity.ArchiveActivity$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import ax.q7.o;
import com.alphainventor.filemanager.file.k;
import com.alphainventor.filemanager.file.t;
import java.io.File;

class ArchiveActivity$b extends o {

    private Context h;
    private File i;
    private k j;
    private long k;
    private ParcelFileDescriptor l;
    private String m;
    private t n;
    private Uri o;
    private Uri p;
    final ArchiveActivity q;

    public ArchiveActivity$b(ArchiveActivity p0, Context p1, Uri p2, t p3, Uri p4) {
        this.q = p0;
        super(o$e.Y);
        this.h = p1;
        String var4 = p3.s();
        this.m = var4;
        File var6 = ArchiveActivity.X0(p0, var4);
        this.i = var6;
        long var8 = p3.i();
        this.k = var8;
        this.n = p3;
        this.o = p2;
        this.p = p4;
        return;
    }

    public Object g(Object[] p0) {
        Boolean var1 = this.w(p0);
        return var1;
    }

    public void o() {
        this.j.k0(1);
        return;
    }

    public void q(Object p0) {
        this.x(p0);
        return;
    }

    public void r() {
        k var1 = z.f(this.i);
        this.j = var1;
        var1.n0();
        return;
    }

    public Boolean w(Void[] p0) {
        i var1 = this.j.u();
        ParcelFileDescriptor var2 = var1.Y0(this.n);
        this.l = var2;
        if (var2 == null || var2 == 0) {
            // jump to target [offset 9]
        }
        return Boolean.TRUE;
        Boolean.TRUE.printStackTrace();
        return Boolean.FALSE;
    }

    public void x(Boolean p0) {
        this.j.k0(1);
        boolean var2 = p0.booleanValue();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 18]
        }
        Toast var6 = Toast.makeText(this.q, 2131951952, 1);
        var6.show();
        this.q.finish();
        return;
        ArrayList var10 = ArchiveActivity.Z0(this.q);
        boolean var11 = var10.add(this.l);
        ArchiveActivity.a1(this.q, this.o, this.m, this.l, this.p);
        return;
    }
}
