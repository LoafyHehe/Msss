// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        String var3 = p0.getString("user");
        String var4 = p0.getString("password");
        boolean var5 = p0.getBoolean("invalid_cert");
        if (var3 == null || var3 == 0) {
            // jump to target [offset 14]
        }
        boolean var9 = var3.contains("@");
        if (var9 == null || var9 == 0) {
            // jump to target [offset 6]
        }
        Context var13 = this.f.f.p();
        x$c var14 = x.k1(var13);
        var14.r(this.a, this.b, var4, var3, var3, var5);
        if ((this.c instanceof t0) == null || (this.c instanceof t0) == 0) {
            // jump to target [offset 7]
        }
        this.c.kb();
        if (this.d == null || this.d == 0) {
            // jump to target [offset 47]
        }
        Context var23 = this.f.f.p();
        int var24 = this.f.f.t();
        x$b var25 = new x$b(var23, this.e, this.c, this.f.f, var24, this.d);
        this.f.f.o = var25;
        o var27 = this.f.f.o.i(new Object[0]);
        return;
    }

    public void b(c p0) {
        Logger var1 = x.Y0();
        StringBuilder var2 = new StringBuilder("OAUTH ERROR 2:");
        String var3 = p0.getMessage();
        StringBuilder var4 = var2.append(var3);
        String var5 = var2.toString();
        var1.severe(var5);
        this.d.W(0, p0);
        return;
    }

    public void onCancel() {
        this.d.W(0, 0);
        return;
    }
}
