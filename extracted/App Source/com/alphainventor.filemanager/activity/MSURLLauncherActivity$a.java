// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.activity.MSURLLauncherActivity$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import android.content.Context;
import android.net.Uri;
import ax.q7.o;

class MSURLLauncherActivity$a extends o {

    private Context h;
    private Uri i;
    private String j;
    final MSURLLauncherActivity k;

    public MSURLLauncherActivity$a(MSURLLauncherActivity p0, Context p1, Uri p2) {
        this.k = p0;
        super(o$e.Z);
        this.h = p1;
        this.i = p2;
        return;
    }

    private String y(String p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        Scanner var5 = new Scanner(p0);
        boolean var6 = var5.hasNextLine();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 32]
        }
        String var10 = var5.nextLine();
        if (var10 == null || var10 == 0) {
            // jump to target [offset -10]
        }
        boolean var14 = var10.startsWith("InternetShortcut");
        if (var14 == null || var14 == 0) {
            // jump to target [offset 3]
        }
        boolean var18 = var10.startsWith("URL=");
        if (var18 == null || var18 == 0) {
            // jump to target [offset -27]
        }
        String var22 = var10.substring(4);
        var5.close();
        return var22;
    }

    public Object g(Object[] p0) {
        String var1 = this.w(p0);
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

    public String w(String[] p0) {
        if (this.i == null || this.i == 0) {
            // jump to target [offset 68]
        }
        Context var4 = this.h.getApplicationContext();
        ContentResolver var5 = var4.getContentResolver();
        AssetFileDescriptor var6 = var5.openAssetFileDescriptor(this.i, "r");
        AssetFileDescriptor$AutoCloseInputStream var7 = new AssetFileDescriptor$AutoCloseInputStream(var6);
        String var8 = j0.j(var7, 256, 10240L, r3);
        j0.a(var7);
        boolean var10 = j.o(this.h);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 8]
        }
        String var14 = var8.getMessage();
        this.j = var14;
        j0.a(var7);
        return var7;
        j0.a(var7);
        throw var14;
        if (var7 == null || var7 == 0) {
            // jump to target [offset 7]
        }
        String var23 = this.y(var7);
        return var23;
        return var7;
    }

    public void x(String p0) {
        if (this.k.q == null || this.k.q == 0) {
            // jump to target [offset 7]
        }
        this.k.q.setVisibility(8);
        if (p0 != null && p0 != 0) {
            // jump to target [offset 55]
        }
        if (this.j == null || this.j == 0) {
            // jump to target [offset 38]
        }
        StringBuilder var11 = new StringBuilder();
        String var12 = this.h.getString(2131951941);
        StringBuilder var13 = var11.append(var12);
        StringBuilder var14 = var11.append(":");
        StringBuilder var15 = var11.append(this.j);
        String var16 = var11.toString();
        Toast var17 = Toast.makeText(this.h, var16, 1);
        var17.show();
        Toast var19 = Toast.makeText(this.h, 2131951941, 1);
        var19.show();
        Uri var21 = Uri.parse(var19);
        String var22 = var21.getScheme();
        boolean var23 = e0.P(var22);
        if (var23 == null || var23 == 0) {
            // jump to target [offset 14]
        }
        String var27 = var21.getPath();
        w.b0(this.k, var27);
        Intent var29 = w.n(var27, 0, 1, 0);
        w.r0(this.k, var29);
        var29.printStackTrace();
        Toast var32 = Toast.makeText(this.h, 2131951934, 1);
        var32.show();
        this.k.finish();
        return;
    }
}
