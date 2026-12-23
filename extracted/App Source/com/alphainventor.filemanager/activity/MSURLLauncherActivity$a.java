// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (p0 == null) {
            return null;
        }
        Scanner var1 = new Scanner(p0);
        boolean var2 = var1.hasNextLine();
        if (var2) {
            String var3 = var1.nextLine();
            if (var3 == null) { continue; }
            boolean var4 = var3.startsWith("InternetShortcut");
            if (var4) {
                continue;
            }
            boolean var5 = var3.startsWith("URL=");
            if (!var5) { continue; }
            String var6 = var3.substring(4);
            continue;
        }
        var1.close();
        return null;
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
        if (this.k.q != null) {
            this.k.q.setVisibility(0);
        }
        return;
    }

    public String w(String[] p0) {
        if (this.i != null) {
            Context var1 = this.h.getApplicationContext();
            ContentResolver var2 = var1.getContentResolver();
            AssetFileDescriptor var3 = var2.openAssetFileDescriptor(this.i, "r");
            AssetFileDescriptor$AutoCloseInputStream var4 = new AssetFileDescriptor$AutoCloseInputStream(var3);
            String var5 = j0.j(var4, 256, 10240L, r3);
            j0.a(var4);
            boolean var10 = j.o(this.h);
            if (var10) {
                String var11 = var7.getMessage();
                this.j = var11;
            }
            j0.a(var4);
            return var4;
            j0.a(var4);
            throw var6;
        }
        if (0 != 0) {
            String var12 = this.y(null);
            return var12;
        }
        return null;
    }

    public void x(String p0) {
        if (this.k.q != null) {
            this.k.q.setVisibility(8);
        }
        if (p0 == null) {
            if (this.j != null) {
                StringBuilder var1 = new StringBuilder();
                String var2 = this.h.getString(2131951941);
                var1.append(var2);
                var1.append(":");
                var1.append(this.j);
                String var3 = var1.toString();
                Toast var4 = Toast.makeText(this.h, var3, 1);
                var4.show();
            } else {
                Toast var5 = Toast.makeText(this.h, 2131951941, 1);
                var5.show();
                Uri var6 = Uri.parse(p0);
                String var7 = var6.getScheme();
                boolean var8 = e0.P(var7);
                if (var8) {
                    String var9 = var6.getPath();
                    w.b0(this.k, var9);
                } else {
                    Intent var11 = w.n(var6, null, true, false);
                    w.r0(this.k, var11);
                }
                var10.printStackTrace();
                Toast var12 = Toast.makeText(this.h, 2131951934, 1);
                var12.show();
            }
        }
        this.k.finish();
        return;
    }
}
