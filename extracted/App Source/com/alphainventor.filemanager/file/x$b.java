// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.x$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import ax.q7.o;
import ax.y6.t0;

class x$b extends o {

    Context h;
    c$a i;
    String j;
    String k;
    String l;
    x m;
    int n;
    t0 o;
    Activity p;
    String q;
    boolean r;
    boolean s;
    Exception t;

    public x$b(Context p0, Activity p1, Fragment p2, x p3, int p4, c$a p5) {
        super(o$e.X);
        this.h = p0;
        this.p = p1;
        this.m = p3;
        this.i = p5;
        this.n = p4;
        this.o = p2;
        SharedPreferences var8 = p0.getSharedPreferences("NextCloudPrefs", 0);
        g1 var9 = new g1(i.b1);
        int var10 = i.d("version_", p4, var8, 0);
        String var11 = d.q("access_token_", p4, var8, "");
        if (var10 != null && var10 != 0) {
            // jump to target [offset 5]
        }
        this.q = var11;
        int var16 = x.a1(var10);
        a var17 = a.a();
        String var18 = var17.b(i.b1);
        String var19 = var9.a(var16, var18, var11);
        this.q = var19;
        String var21 = x.Z0(var8, var9, p4);
        this.j = var21;
        if (var21 != null && var21 != 0) {
            // jump to target [offset 4]
        }
        this.j = "";
        StringBuilder var27 = new StringBuilder("ignorecert_");
        StringBuilder var28 = var27.append(p4);
        String var29 = var27.toString();
        boolean var30 = var8.getBoolean(var29, 0);
        this.r = var30;
        String var32 = d.q("server_address_", p4, var8, "");
        this.l = var32;
        String var34 = x.b1(var8, var9, p4);
        this.k = var34;
        if (var34 != null && var34 != 0) {
            // jump to target [offset 4]
        }
        this.k = "";
        if (var10 >= 4) {
            // jump to target [offset 89]
        }
        if (var10 == null || var10 == 0) {
            // jump to target [offset 10]
        }
        boolean var46 = v.j(var11, this.q);
        if (var46 != null && var46 != 0) {
            // jump to target [offset 79]
        }
        a var50 = a.a();
        String var51 = var50.b(i.b1);
        SharedPreferences$Editor var52 = var8.edit();
        StringBuilder var53 = new StringBuilder("version_");
        StringBuilder var54 = var53.append(p4);
        String var55 = var53.toString();
        SharedPreferences$Editor var56 = var52.putInt(var55, 4);
        String var57 = d.c(p4, "access_token_");
        String var58 = var9.e(var51, this.q);
        SharedPreferences$Editor var59 = var56.putString(var57, var58);
        String var60 = d.c(p4, "login_name_");
        String var61 = var9.e(var51, this.j);
        SharedPreferences$Editor var62 = var59.putString(var60, var61);
        String var63 = d.c(p4, "user_name_");
        String var64 = var9.e(var51, this.k);
        SharedPreferences$Editor var65 = var62.putString(var63, var64);
        var65.apply();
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
        if (this.i == null || this.i == 0) {
            // jump to target [offset 5]
        }
        this.i.H();
        return;
    }

    public Boolean w(Object[] p0) {
        l0.O0(this.h);
        a var2 = b.b(ServerType.TYPE_NEXTCLOUD, this.j, this.q, this.r, 15000L, r6);
        String var3 = x.c1(var2, this.l);
        boolean var4 = TextUtils.isEmpty(this.k);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 151]
        }
        n var8 = new n();
        i var9 = var8.a(var3);
        l var10 = var9.h();
        i var11 = var10.s("ocs");
        l var12 = var11.h();
        i var13 = var12.s("data");
        l var14 = var13.h();
        i var15 = var14.s("id");
        o var16 = var15.i();
        String var17 = var16.j();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 63]
        }
        this.k = var17;
        SharedPreferences var22 = this.h.getSharedPreferences("NextCloudPrefs", 0);
        g1 var23 = new g1(i.b1);
        SharedPreferences$Editor var24 = var22.edit();
        StringBuilder var25 = new StringBuilder("user_name_");
        StringBuilder var26 = var25.append(this.n);
        String var27 = var25.toString();
        a var28 = a.a();
        String var29 = var28.b(i.b1);
        String var30 = var23.e(var29, this.k);
        SharedPreferences$Editor var31 = var24.putString(var27, var30);
        var31.apply();
        b var33 = c.h();
        b var34 = var33.f();
        b var35 = var34.b("INVALID NEXT JSON FORMAT");
        var35.h();
        this.k = this.j;
        this.j.printStackTrace();
        this.k = this.j;
        String var40 = x.d1(this.l, this.k);
        if (this.m == null || this.m == 0) {
            // jump to target [offset 34]
        }
        Uri var44 = Uri.parse(var40);
        String var45 = var44.getPath();
        this.m.W0(var40, var45);
        this.m.U0(var2);
        x.e1(this.m, this.l);
        this.m.V0(ServerType.TYPE_NEXTCLOUD);
        return Boolean.TRUE;
        this.t = Boolean.TRUE;
        return Boolean.FALSE;
        this.t = Boolean.FALSE;
        Boolean.FALSE.printStackTrace();
        return Boolean.FALSE;
        this.t = Boolean.FALSE;
        int var57 = Boolean.FALSE.b();
        if (var57 != 401) {
            // jump to target [offset 5]
        }
        this.s = 1;
        Boolean.FALSE.printStackTrace();
        return Boolean.FALSE;
    }

    public void x(Boolean p0) {
        if (this.s == null || this.s == 0) {
            // jump to target [offset 31]
        }
        if (this.m == null || this.m == 0) {
            // jump to target [offset 18]
        }
        if (this.p == null || this.p == 0) {
            // jump to target [offset 14]
        }
        this.m.v1(this.p, this.o, this.l, this.n, this.i);
        return;
        this.i.W(0, this.t);
        return;
        if (this.i == null || this.i == 0) {
            // jump to target [offset 11]
        }
        boolean var17 = this.i.booleanValue();
        this.i.W(var17, this.t);
        return;
    }
}
