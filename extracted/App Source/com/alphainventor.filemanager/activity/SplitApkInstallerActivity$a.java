// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.activity.SplitApkInstallerActivity$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import android.content.Context;
import android.net.Uri;
import ax.q7.o;

class SplitApkInstallerActivity$a extends o {

    private Context h;
    private Uri i;
    private String j;
    final SplitApkInstallerActivity k;

    public SplitApkInstallerActivity$a(SplitApkInstallerActivity p0, Context p1, Uri p2) {
        this.k = p0;
        super(o$e.Z);
        this.h = p1;
        this.i = p2;
        return;
    }

    public Object g(Object[] p0) {
        Boolean var1 = this.w(p0);
        return var1;
    }

    public void q(Object p0) {
        this.x(p0);
        return;
    }

    public void r() {
        if (this.k.q == null || this.k.q == 0) {
            // jump to target [offset 6]
        }
        this.k.q.setVisibility(0);
        return;
    }

    public Boolean w(String[] p0) {
        File var1 = a.n(this.h, "apks-tmp");
        StringBuilder var2 = new StringBuilder();
        int var3 = this.i.hashCode();
        String var4 = String.valueOf(var3);
        StringBuilder var5 = var2.append(var4);
        StringBuilder var6 = var2.append(".spliatapk");
        String var7 = var2.toString();
        File var8 = new File(var1, var7);
        if (this.i == null || this.i == 0) {
            // jump to target [offset 94]
        }
        Context var12 = this.h.getApplicationContext();
        ContentResolver var13 = var12.getContentResolver();
        AssetFileDescriptor var14 = var13.openAssetFileDescriptor(this.i, "r");
        AssetFileDescriptor$AutoCloseInputStream var15 = new AssetFileDescriptor$AutoCloseInputStream(var14);
        FileOutputStream var16 = new FileOutputStream(var8);
        long var17 = j0.b(var15, var16);
        j0.a(var15);
        j0.a(var16);
        boolean var20 = j.o(this.h);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 8]
        }
        String var24 = var15.getMessage();
        this.j = var24;
        boolean var26 = var8.delete();
        j0.a(var15);
        j0.a(var15);
        return Boolean.FALSE;
        j0.a(var24);
        j0.a(var15);
        throw Boolean.FALSE;
        k var33 = z.f(Boolean.FALSE);
        String var34 = Boolean.FALSE.getAbsolutePath();
        j var35 = var33.A(var34);
        boolean var36 = b.O(this.h, var35);
        Boolean var37 = Boolean.valueOf(var36);
        boolean var38 = Boolean.FALSE.delete();
        return var37;
        String var40 = var37.getMessage();
        if (var40 == null || var40 == 0) {
            // jump to target [offset 20]
        }
        String var44 = var37.getMessage();
        boolean var45 = var44.contains("FRP");
        if (var45 == null || var45 == 0) {
            // jump to target [offset 8]
        }
        String var49 = var37.getMessage();
        this.j = var49;
        boolean var51 = Boolean.FALSE.delete();
        return Boolean.FALSE;
        if ((Boolean.FALSE instanceof s) == null || (Boolean.FALSE instanceof s) == 0) {
            // jump to target [offset 13]
        }
        String var56 = this.k.getString(2131951959);
        this.j = var56;
        boolean var58 = Boolean.FALSE.delete();
        return Boolean.FALSE;
        boolean var60 = Boolean.FALSE.delete();
        throw Boolean.FALSE;
        boolean var62 = j.o(this.h);
        if (var62 == null || var62 == 0) {
            // jump to target [offset 8]
        }
        String var66 = Boolean.FALSE.getMessage();
        this.j = var66;
        return Boolean.FALSE;
    }

    public void x(Boolean p0) {
        if (this.k.q == null || this.k.q == 0) {
            // jump to target [offset 7]
        }
        this.k.q.setVisibility(8);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 8]
        }
        boolean var8 = p0.booleanValue();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 55]
        }
        if (this.j == null || this.j == 0) {
            // jump to target [offset 38]
        }
        StringBuilder var15 = new StringBuilder();
        String var16 = this.h.getString(2131951934);
        StringBuilder var17 = var15.append(var16);
        StringBuilder var18 = var15.append(":");
        StringBuilder var19 = var15.append(this.j);
        String var20 = var15.toString();
        Toast var21 = Toast.makeText(this.h, var20, 1);
        var21.show();
        Toast var23 = Toast.makeText(this.h, 2131951934, 1);
        var23.show();
        this.k.finish();
        return;
    }
}
