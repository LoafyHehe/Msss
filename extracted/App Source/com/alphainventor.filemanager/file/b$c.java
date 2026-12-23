// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.b$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import ax.q7.o;
import ax.x6.o0;
import ax.xr.i1;
import java.io.Closeable;
import java.io.File;

class b$c extends o {

    Context h;
    o0 i;
    i1 j;
    t k;
    File l;
    File m;
    int n;
    Closeable o;
    ParcelFileDescriptor p;

    public b$c(Context p0, o0 p1, ParcelFileDescriptor p2, Closeable p3, t p4, i1 p5, File p6, File p7, int p8) {
        super(o$e.n0);
        this.h = p0;
        this.i = p1;
        this.p = p2;
        this.o = p3;
        this.k = p4;
        this.j = p5;
        this.l = p6;
        this.m = p7;
        this.n = p8;
        return;
    }

    public Object g(Object[] p0) {
        Boolean var1 = this.w(p0);
        return var1;
    }

    public Boolean w(Long[] p0) {
        d.m(this.h, this.i);
        b.n0(this.m);
        if (this.j != null) {
            this.j.close();
            var1.printStackTrace();
        }
        boolean var2 = b.N0(this.l);
        if (this.o != null) {
            this.o.close();
        }
        if (this.p != null) {
            this.p.close();
        }
        if (this.k != null) {
            if (this.n == 2) {
                File var3 = this.k.w0();
                k var4 = z.f(var3);
                var4.Q(this.k);
                String var5 = this.k.K();
                j var6 = var4.A(var5);
                var4.Q(var6);
            }
        }
        return Boolean.TRUE;
    }
}
