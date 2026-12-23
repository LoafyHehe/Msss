// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (p0 == null) {
            b var1 = c.h();
            b var2 = var1.f();
            b var3 = var2.d("OneDrive Null User");
            var3.h();
            return;
        }
        Context var4 = this.c.p();
        SharedPreferences var5 = var4.getSharedPreferences("OneDrivePrefs", 0);
        int var6 = this.c.t();
        String var7 = d.q("display_name_", var6, var5, null);
        String var8 = OneDriveFileHelper.o0(var5, this.a, var6);
        if (p0.q != null) {
            boolean var9 = p0.q.equals(var7);
            if (!var9) {
                SharedPreferences$Editor var10 = var5.edit();
                StringBuilder var11 = new StringBuilder("display_name_");
                int var12 = this.c.t();
                var11.append(var12);
                String var13 = var11.toString();
                SharedPreferences$Editor var14 = var10.putString(var13, p0.q);
                boolean var15 = var14.commit();
            } else {
            }
        }
        if (p0.M != null) {
            boolean var16 = p0.M.equals(var8);
            if (!var16) {
                SharedPreferences$Editor var17 = var5.edit();
                int var18 = i.d("version_", var6, var5, 0);
                if (var18 >= 4) {
                    String var19 = d.c(var6, "email_");
                    a var20 = a.a();
                    String var21 = var20.b(i.X0);
                    String var22 = this.a.e(var21, p0.M);
                    SharedPreferences$Editor var23 = var17.putString(var19, var22);
                } else {
                    String var24 = d.c(var6, "email_");
                    SharedPreferences$Editor var25 = var17.putString(var24, p0.M);
                }
                boolean var26 = var17.commit();
            } else {
            }
        }
        if (0 != 0) {
            if (this.b != null) {
                this.b.kb();
            }
        }
        return;
    }
}
