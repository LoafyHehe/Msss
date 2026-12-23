// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.m0$d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import ax.q7.o;
import ax.y6.y1;

class m0$d extends o {

    Context h;
    c$a i;
    String j;
    String k;
    m0 l;
    boolean m;
    int n;
    y1 o;
    boolean p;
    Activity q;

    public m0$d(Context p0, Activity p1, Fragment p2, m0 p3, int p4, c$a p5) {
        super(o$e.X);
        this.h = p0;
        this.q = p1;
        this.l = p3;
        this.i = p5;
        this.n = p4;
        this.o = p2;
        SharedPreferences var8 = p0.getSharedPreferences("YandexDiskPrefs", 0);
        g1 var9 = new g1(i.Y0);
        int var10 = i.d("version_", p4, var8, 0);
        String var11 = d.q("access_token_", p4, var8, "");
        if (var10 != null && var10 != 0) {
            // jump to target [offset 5]
        }
        this.k = var11;
        int var16 = m0.r0(var10);
        a var17 = a.a();
        String var18 = var17.b(i.Y0);
        String var19 = var9.a(var16, var18, var11);
        this.k = var19;
        String var21 = m0.n0(var8, var9, p4);
        this.j = var21;
        if (var21 != null && var21 != 0) {
            // jump to target [offset 4]
        }
        this.j = "";
        if (var10 >= 4) {
            // jump to target [offset 73]
        }
        if (var10 == null || var10 == 0) {
            // jump to target [offset 10]
        }
        boolean var33 = v.j(var11, this.k);
        if (var33 != null && var33 != 0) {
            // jump to target [offset 63]
        }
        a var37 = a.a();
        String var38 = var37.b(i.Y0);
        SharedPreferences$Editor var39 = var8.edit();
        StringBuilder var40 = new StringBuilder("version_");
        StringBuilder var41 = var40.append(p4);
        String var42 = var40.toString();
        SharedPreferences$Editor var43 = var39.putInt(var42, 4);
        String var44 = d.c(p4, "access_token_");
        String var45 = var9.e(var38, this.k);
        SharedPreferences$Editor var46 = var43.putString(var44, var45);
        String var47 = d.c(p4, "account_name_");
        String var48 = var9.e(var38, this.j);
        SharedPreferences$Editor var49 = var46.putString(var47, var48);
        var49.apply();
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
        a var1 = new a(this.j, this.k);
        i var2 = new i(var1);
        b var3 = var2.c();
        boolean var4 = TextUtils.isEmpty(this.j);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 103]
        }
        b$a var8 = var3.c();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 97]
        }
        b$a var12 = var3.c();
        String var13 = var12.a();
        this.j = var13;
        boolean var15 = TextUtils.isEmpty(var13);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 17]
        }
        b$a var19 = var3.c();
        String var20 = var19.b();
        this.j = var20;
        boolean var22 = TextUtils.isEmpty(this.j);
        if (var22 != null && var22 != 0) {
            // jump to target [offset 58]
        }
        SharedPreferences var26 = this.h.getSharedPreferences("YandexDiskPrefs", 0);
        g1 var27 = new g1(i.Y0);
        SharedPreferences$Editor var28 = var26.edit();
        StringBuilder var29 = new StringBuilder("account_name_");
        StringBuilder var30 = var29.append(this.n);
        String var31 = var29.toString();
        a var32 = a.a();
        String var33 = var32.b(i.Y0);
        String var34 = var27.e(var33, this.j);
        SharedPreferences$Editor var35 = var28.putString(var31, var34);
        var35.apply();
        this.m = 1;
        if (this.l == null || this.l == 0) {
            // jump to target [offset 5]
        }
        m0.s0(this.l, var2);
        return Boolean.TRUE;
        Boolean.TRUE.printStackTrace();
        return Boolean.FALSE;
        int var45 = Boolean.FALSE.a();
        if (var45 != 401) {
            // jump to target [offset 3]
        }
        this.p = 0;
        return Boolean.FALSE;
    }

    public void x(Boolean p0) {
        if (this.m == null || this.m == 0) {
            // jump to target [offset 9]
        }
        if (this.o == null || this.o == 0) {
            // jump to target [offset 5]
        }
        this.o.kb();
        if (this.p == null || this.p == 0) {
            // jump to target [offset 31]
        }
        if (this.l == null || this.l == 0) {
            // jump to target [offset 18]
        }
        if (this.q == null || this.q == 0) {
            // jump to target [offset 14]
        }
        this.l.G0(this.q, this.o, this.j, this.n, this.i);
        return;
        if (this.i == null || this.i == 0) {
            // jump to target [offset 18]
        }
        this.i.W(0, 0);
        return;
        if (this.i == null || this.i == 0) {
            // jump to target [offset 9]
        }
        boolean var27 = this.i.booleanValue();
        this.i.W(var27, 0);
        return;
    }
}
