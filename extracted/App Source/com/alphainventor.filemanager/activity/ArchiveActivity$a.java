// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.activity.ArchiveActivity$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import ax.q7.o;
import com.alphainventor.filemanager.file.k;
import java.io.File;

class ArchiveActivity$a extends o {

    private Context h;
    private Uri i;
    private File j;
    private k k;
    private Throwable l;
    private long m;
    private ParcelFileDescriptor n;
    private String o;
    private Uri p;
    final ArchiveActivity q;

    public ArchiveActivity$a(ArchiveActivity p0, Context p1, Uri p2, String p3, long p4, Uri p5) {
        this.q = p0;
        super(o$e.Y);
        this.h = p1;
        this.i = p2;
        File var5 = ArchiveActivity.X0(p0, p3);
        this.j = var5;
        this.m = p4;
        this.o = p3;
        this.p = p5;
        return;
    }

    public Object g(Object[] p0) {
        Boolean var1 = this.w(p0);
        return var1;
    }

    public void o() {
        this.k.k0(1);
        return;
    }

    public void q(Object p0) {
        this.x(p0);
        return;
    }

    public void r() {
        k var1 = z.f(this.j);
        this.k = var1;
        var1.n0();
        return;
    }

    public Boolean w(Void[] p0) {
        ContentResolver var1 = this.h.getContentResolver();
        ParcelFileDescriptor var2 = var1.openFileDescriptor(this.i, "r");
        this.n = var2;
        if (var2 == null || var2 == 0) {
            // jump to target [offset 101]
        }
        return Boolean.TRUE;
        b var8 = c.h();
        b var9 = var8.f();
        b var10 = var9.d("!! openFileDescriptor SQLiteException in ArchiveActivity !!");
        b var11 = var10.l(var2);
        StringBuilder var12 = new StringBuilder(var2);
        StringBuilder var13 = var12.append(this.i);
        String var14 = var12.toString();
        b var15 = var11.g(var14);
        var15.h();
        b var17 = c.h();
        b var18 = var17.f();
        b var19 = var18.d("!! openFileDescriptor in ArchiveActivity !!");
        b var20 = var19.l(var11);
        StringBuilder var21 = new StringBuilder(var15);
        StringBuilder var22 = var21.append(this.i);
        String var23 = var21.toString();
        b var24 = var20.g(var23);
        var24.h();
        var24.printStackTrace();
        String var27 = this.j.getAbsolutePath();
        j var28 = this.k.A(var27);
        boolean var29 = var28.h();
        if (var29 == null || var29 == 0) {
            // jump to target [offset 12]
        }
        this.k.Q(var28);
        InputStream var34 = var1.openInputStream(this.i);
        this.l = var34;
        this.l = var34;
        b var37 = c.h();
        b var38 = var37.d("ARCHTEMP2");
        b var39 = var38.l(var34);
        StringBuilder var40 = new StringBuilder("Restored:");
        boolean var41 = ArchiveActivity.Y0(this.q);
        StringBuilder var42 = var40.append(var41);
        StringBuilder var43 = var40.append(",uri=");
        String var44 = this.i.toString();
        StringBuilder var45 = var40.append(var44);
        String var46 = var40.toString();
        b var47 = var39.g(var46);
        var47.h();
        this.l = var47;
        String var50 = this.i.toString();
        if (var50 == null || var50 == 0) {
            // jump to target [offset 33]
        }
        boolean var54 = var50.startsWith("content://downloads/");
        if (var54 != null && var54 != 0) {
            // jump to target [offset 25]
        }
        b var58 = c.h();
        b var59 = var58.d("ARCHTEMP1");
        String var60 = this.i.toString();
        b var61 = var59.g(var60);
        var61.h();
        if (0 != null && 0 != 0) {
            // jump to target [offset 5]
        }
        return Boolean.FALSE;
        String var67 = this.j.getAbsolutePath();
        j var68 = this.k.A(var67);
        z0 var69 = new z0(0, -1L, var67);
        String var70 = var68.m();
        this.k.K(var68, var69, var70, this.m, r8, 0, 0, 1, this, 0);
        var69.d();
        boolean var73 = t.b2();
        if (var73 == null || var73 == 0) {
            // jump to target [offset 15]
        }
        boolean var77 = this.k.Y();
        if (var77 == null || var77 == 0) {
            // jump to target [offset 7]
        }
        this.k.n(Boolean.FALSE);
        return Boolean.TRUE;
        Boolean.TRUE.printStackTrace();
        boolean var84 = t.b2();
        if (var84 == null || var84 == 0) {
            // jump to target [offset 34]
        }
        boolean var88 = this.k.Y();
        if (var88 == null || var88 == 0) {
            // jump to target [offset 26]
        }
        this.k.n(Boolean.FALSE);
        this.k.printStackTrace();
        boolean var94 = t.b2();
        if (var94 == null || var94 == 0) {
            // jump to target [offset 11]
        }
        boolean var98 = this.k.Y();
        if (var98 == null || var98 == 0) {
            // jump to target [offset 3]
        }
        return Boolean.FALSE;
        boolean var103 = t.b2();
        if (var103 == null || var103 == 0) {
            // jump to target [offset 15]
        }
        boolean var107 = this.k.Y();
        if (var107 == null || var107 == 0) {
            // jump to target [offset 7]
        }
        this.k.n(Boolean.FALSE);
        throw var98;
        Boolean.FALSE.printStackTrace();
        return Boolean.FALSE;
    }

    public void x(Boolean p0) {
        this.k.k0(1);
        boolean var2 = p0.booleanValue();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 41]
        }
        if (this.l == null || this.l == 0) {
            // jump to target [offset 19]
        }
        if ((this.l instanceof FileNotFoundException) == null || (this.l instanceof FileNotFoundException) == 0) {
            // jump to target [offset 15]
        }
        Toast var12 = Toast.makeText(this.q, 2131952569, 1);
        var12.show();
        Toast var14 = Toast.makeText(this.q, 2131951952, 1);
        var14.show();
        this.q.finish();
        return;
        if (this.n == null || this.n == 0) {
            // jump to target [offset 25]
        }
        ArrayList var21 = ArchiveActivity.Z0(this.q);
        boolean var22 = var21.add(this.n);
        ArchiveActivity.a1(this.q, this.i, this.o, this.n, this.p);
        return;
        ArchiveActivity.b1(this.i, this.o, this.j, 2, this.p);
        return;
    }
}
