// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.x$a$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import ax.f7.c;

class x$a$a implements b$d {

    final int a;
    final String b;
    final Fragment c;
    final c$a d;
    final Activity e;
    final x$a f;

    public x$a$a(x$a p0, int p1, String p2, Fragment p3, c$a p4, Activity p5) {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p0;
        super();
        return;
    }

    public void a(Bundle p0) {
        CookieSyncManager var1 = CookieSyncManager.getInstance();
        var1.sync();
        String var2 = p0.getString("user");
        String var3 = p0.getString("password");
        boolean var4 = p0.getBoolean("invalid_cert");
        if (var2 != null) {
            boolean var5 = var2.contains("@");
            if (var5) {
            } else {
            }
        }
        Context var6 = this.f.f.p();
        x$c var7 = x.k1(var6);
        var7.r(this.a, this.b, var3, var2, var2, var4);
        if ((this.c instanceof t0)) {
            this.c.kb();
        }
        if (this.d != null) {
            Context var8 = this.f.f.p();
            int var9 = this.f.f.t();
            x$b var10 = new x$b(var8, this.e, this.c, this.f.f, var9, this.d);
            this.f.f.o = var10;
            o var11 = this.f.f.o.i(new Object[0]);
        }
        return;
    }

    public void b(c p0) {
        Logger var1 = x.Y0();
        StringBuilder var2 = new StringBuilder("OAUTH ERROR 2:");
        String var3 = p0.getMessage();
        var2.append(var3);
        String var4 = var2.toString();
        var1.severe(var4);
        this.d.W(false, p0);
        return;
    }

    public void onCancel() {
        this.d.W(false, null);
        return;
    }
}
