// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        File var1 = ArchiveActivity.X0(p0, p3);
        this.j = var1;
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
        this.k.k0(true);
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
        if (var2 != null) {
            return Boolean.TRUE;
            b var9 = c.h();
            b var10 = var9.f();
            b var11 = var10.d("!! openFileDescriptor SQLiteException in ArchiveActivity !!");
            b var12 = var11.l(var3);
            StringBuilder var13 = new StringBuilder(Boolean.TRUE);
            var13.append(this.i);
            String var14 = var13.toString();
            b var15 = var12.g(var14);
            var15.h();
            b var16 = c.h();
            b var17 = var16.f();
            b var18 = var17.d("!! openFileDescriptor in ArchiveActivity !!");
            b var19 = var18.l(var4);
            StringBuilder var20 = new StringBuilder(Boolean.TRUE);
            var20.append(this.i);
            String var21 = var20.toString();
            b var22 = var19.g(var21);
            var22.h();
            var8.printStackTrace();
        }
        String var23 = this.j.getAbsolutePath();
        j var24 = this.k.A(var23);
        boolean var25 = var24.h();
        if (var25) {
            this.k.Q(var24);
        } else {
            InputStream var27 = var1.openInputStream(this.i);
            this.l = var28;
            this.l = var29;
            b var34 = c.h();
            b var35 = var34.d("ARCHTEMP2");
            b var36 = var35.l(var29);
            StringBuilder var37 = new StringBuilder("Restored:");
            boolean var38 = ArchiveActivity.Y0(this.q);
            var37.append(var38);
            var37.append(",uri=");
            String var39 = this.i.toString();
            var37.append(var39);
            String var40 = var37.toString();
            b var41 = var36.g(var40);
            var41.h();
            this.l = var33;
            String var42 = this.i.toString();
            if (var42 != null) {
                boolean var43 = var42.startsWith("content://downloads/");
                if (!var43) {
                    b var44 = c.h();
                    b var45 = var44.d("ARCHTEMP1");
                    String var46 = this.i.toString();
                    b var47 = var45.g(var46);
                    var47.h();
                }
            }
            if (0 == 0) {
                return Boolean.FALSE;
            }
            String var48 = this.j.getAbsolutePath();
            j var49 = this.k.A(var48);
            z0 var50 = new z0(null, -1L, var48);
            String var51 = var49.m();
            this.k.K(var49, var50, var51, this.m, r8, null, false, 1, this, 0);
            var50.d();
            boolean var52 = t.b2();
            if (var52) {
                boolean var53 = this.k.Y();
                if (var53) {
                    this.k.n(null);
                }
            }
            return Boolean.TRUE;
            var55.printStackTrace();
            boolean var57 = t.b2();
            if (var57) {
                boolean var58 = this.k.Y();
                if (var58) {
                    this.k.n(null);
                    var56.printStackTrace();
                    boolean var59 = t.b2();
                    if (var59) {
                        boolean var60 = this.k.Y();
                        if (var60) {
                            continue;
                        }
                    }
                }
            }
            return Boolean.FALSE;
            boolean var61 = t.b2();
            if (var61) {
                boolean var62 = this.k.Y();
                if (var62) {
                    this.k.n(null);
                }
            }
            throw var54;
        }
        var26.printStackTrace();
        return Boolean.FALSE;
    }

    public void x(Boolean p0) {
        this.k.k0(true);
        boolean var1 = p0.booleanValue();
        if (!var1) {
            if (this.l != null) {
                if ((this.l instanceof FileNotFoundException)) {
                    Toast var2 = Toast.makeText(this.q, 2131952569, 1);
                    var2.show();
                } else {
                    Toast var3 = Toast.makeText(this.q, 2131951952, 1);
                    var3.show();
                }
            }
            this.q.finish();
            return;
        }
        if (this.n != null) {
            ArrayList var4 = ArchiveActivity.Z0(this.q);
            boolean var5 = var4.add(this.n);
            ArchiveActivity.a1(this.q, this.i, this.o, this.n, this.p);
            return;
        }
        ArchiveActivity.b1(this.q, this.o, this.j, 2, this.p);
        return;
    }
}
