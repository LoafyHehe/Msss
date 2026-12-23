// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.OneDriveFileHelper$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.nk.c;
import ax.ok.d;
import ax.x6.g1;
import ax.y6.x0;
import com.microsoft.graph.extensions.User;

class OneDriveFileHelper$a implements c {

    final g1 a;
    final x0 b;
    final OneDriveFileHelper c;

    public OneDriveFileHelper$a(OneDriveFileHelper p0, g1 p1, x0 p2) {
        this.a = p1;
        this.b = p2;
        this.c = p0;
        super();
        return;
    }

    public void b(d p0) {
        return;
    }

    public void c(Object p0) {
        this.d(p0);
        return;
    }

    public void d(User p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 20]
        }
        b var4 = c.h();
        b var5 = var4.f();
        b var6 = var5.d("OneDrive Null User");
        var6.h();
        return;
        Context var9 = this.c.p();
        SharedPreferences var10 = var9.getSharedPreferences("OneDrivePrefs", 0);
        int var11 = this.c.t();
        String var12 = d.q("display_name_", var11, var10, 0);
        String var13 = OneDriveFileHelper.o0(var10, this.a, var11);
        if (var6.q == null || var6.q == 0) {
            // jump to target [offset 41]
        }
        boolean var17 = var6.q.equals(var12);
        if (var17 != null && var17 != 0) {
            // jump to target [offset 35]
        }
        SharedPreferences$Editor var21 = var10.edit();
        StringBuilder var22 = new StringBuilder("display_name_");
        int var23 = this.c.t();
        StringBuilder var24 = var22.append(var23);
        String var25 = var22.toString();
        SharedPreferences$Editor var26 = var21.putString(var25, var6.q);
        boolean var27 = var26.commit();
        if (var6.M == null || var6.M == 0) {
            // jump to target [offset 62]
        }
        boolean var31 = var6.M.equals(var13);
        if (var31 != null && var31 != 0) {
            // jump to target [offset 56]
        }
        SharedPreferences$Editor var35 = var10.edit();
        int var36 = i.d("version_", var11, var10, 0);
        if (var36 < 4) {
            // jump to target [offset 28]
        }
        String var40 = d.c(var11, "email_");
        a var41 = a.a();
        String var42 = var41.b(i.X0);
        String var43 = this.a.e(var42, var6.M);
        SharedPreferences$Editor var44 = var35.putString(var40, var43);
        String var45 = d.c(this.a, i.X0);
        SharedPreferences$Editor var46 = var35.putString(var45, var43.M);
        boolean var47 = var35.commit();
        if (var35 == null || var35 == 0) {
            // jump to target [offset 9]
        }
        if (this.b == null || this.b == 0) {
            // jump to target [offset 5]
        }
        this.b.kb();
        return;
    }
}
