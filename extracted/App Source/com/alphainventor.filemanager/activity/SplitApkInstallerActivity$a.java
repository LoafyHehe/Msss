// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (this.k.q != null) {
            this.k.q.setVisibility(0);
        }
        return;
    }

    public Boolean w(String[] p0) {
        File var1 = a.n(this.h, "apks-tmp");
        StringBuilder var2 = new StringBuilder();
        int var3 = this.i.hashCode();
        String var4 = String.valueOf(var3);
        var2.append(var4);
        var2.append(".spliatapk");
        String var5 = var2.toString();
        File var6 = new File(var1, var5);
        if (this.i != null) {
            Context var7 = this.h.getApplicationContext();
            ContentResolver var8 = var7.getContentResolver();
            AssetFileDescriptor var9 = var8.openAssetFileDescriptor(this.i, "r");
            AssetFileDescriptor$AutoCloseInputStream var10 = new AssetFileDescriptor$AutoCloseInputStream(var9);
            FileOutputStream var11 = new FileOutputStream(var6);
            long var12 = j0.b(var10, var11);
            j0.a(var10);
            j0.a(var11);
            continue;
            boolean var19 = j.o(this.h);
            if (var19) {
                String var20 = var14.getMessage();
                this.j = var20;
            }
            boolean var21 = var13.delete();
            j0.a(var10);
            j0.a(var11);
            return Boolean.FALSE;
            j0.a(var10);
            j0.a(var11);
            throw var13;
        }
        k var22 = z.f(var6);
        String var23 = var6.getAbsolutePath();
        j var24 = var22.A(var23);
        boolean var25 = b.O(this.h, var24);
        Boolean var26 = Boolean.valueOf(var25);
        boolean var27 = var6.delete();
        return var26;
        String var31 = var29.getMessage();
        if (var31 != null) {
            String var32 = var29.getMessage();
            boolean var33 = var32.contains("FRP");
            if (var33) {
                String var34 = var29.getMessage();
                this.j = var34;
            }
        }
        boolean var35 = var6.delete();
        return Boolean.FALSE;
        if ((var30 instanceof s)) {
            String var36 = this.k.getString(2131951959);
            this.j = var36;
        }
        boolean var37 = var6.delete();
        return Boolean.FALSE;
        boolean var38 = var6.delete();
        throw var28;
        boolean var40 = j.o(this.h);
        if (var40) {
            String var41 = var39.getMessage();
            this.j = var41;
        }
        return Boolean.FALSE;
    }

    public void x(Boolean p0) {
        if (this.k.q != null) {
            this.k.q.setVisibility(8);
        }
        if (p0 != null) {
            boolean var1 = p0.booleanValue();
            if (var1) { break; }
        }
        if (this.j != null) {
            StringBuilder var2 = new StringBuilder();
            String var3 = this.h.getString(2131951934);
            var2.append(var3);
            var2.append(":");
            var2.append(this.j);
            String var4 = var2.toString();
            Toast var5 = Toast.makeText(this.h, var4, 1);
            var5.show();
        } else {
            Toast var6 = Toast.makeText(this.h, 2131951934, 1);
            var6.show();
        }
        this.k.finish();
        return;
    }
}
