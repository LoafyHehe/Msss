// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        SharedPreferences var1 = p0.getSharedPreferences("YandexDiskPrefs", 0);
        g1 var2 = new g1(i.Y0);
        int var3 = i.d("version_", p4, var1, 0);
        String var4 = d.q("access_token_", p4, var1, "");
        if (var3 == 0) {
            this.k = var4;
        } else {
            int var5 = m0.r0(var3);
            a var6 = a.a();
            String var7 = var6.b(i.Y0);
            String var8 = var2.a(var5, var7, var4);
            this.k = var8;
        }
        String var9 = m0.n0(var1, var2, p4);
        this.j = var9;
        if (var9 == null) {
            this.j = "";
        }
        if (var3 < 4) {
            if (var3 != 0) {
                boolean var10 = v.j(var4, this.k);
                if (var10) { break; }
            }
            a var11 = a.a();
            String var12 = var11.b(i.Y0);
            SharedPreferences$Editor var13 = var1.edit();
            StringBuilder var14 = new StringBuilder("version_");
            var14.append(p4);
            String var15 = var14.toString();
            SharedPreferences$Editor var16 = var13.putInt(var15, 4);
            String var17 = d.c(p4, "access_token_");
            String var18 = var2.e(var12, this.k);
            SharedPreferences$Editor var19 = var16.putString(var17, var18);
            String var20 = d.c(p4, "account_name_");
            String var21 = var2.e(var12, this.j);
            SharedPreferences$Editor var22 = var19.putString(var20, var21);
            var22.apply();
        }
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
        if (this.i != null) {
            this.i.H();
        }
        return;
    }

    public Boolean w(Object[] p0) {
        a var1 = new a(this.j, this.k);
        i var2 = new i(var1);
        b var3 = var2.c();
        boolean var4 = TextUtils.isEmpty(this.j);
        if (var4) {
            b$a var5 = var3.c();
            if (var5 != null) {
                b$a var6 = var3.c();
                String var7 = var6.a();
                this.j = var7;
                boolean var8 = TextUtils.isEmpty(var7);
                if (var8) {
                    b$a var9 = var3.c();
                    String var10 = var9.b();
                    this.j = var10;
                } else {
                    boolean var13 = TextUtils.isEmpty(this.j);
                    if (!var13) {
                        SharedPreferences var14 = this.h.getSharedPreferences("YandexDiskPrefs", 0);
                        g1 var15 = new g1(i.Y0);
                        SharedPreferences$Editor var16 = var14.edit();
                        StringBuilder var17 = new StringBuilder("account_name_");
                        var17.append(this.n);
                        String var18 = var17.toString();
                        a var19 = a.a();
                        String var20 = var19.b(i.Y0);
                        String var21 = var15.e(var20, this.j);
                        SharedPreferences$Editor var22 = var16.putString(var18, var21);
                        var22.apply();
                        this.m = true;
                    }
                    if (this.l != null) {
                        m0.s0(this.l, var2);
                    }
                    return Boolean.TRUE;
                    var11.printStackTrace();
                    return Boolean.FALSE;
                }
            }
        }
        int var23 = var12.a();
        if (var23 == 401) {
        } else {
        }
        this.p = false;
        return Boolean.FALSE;
    }

    public void x(Boolean p0) {
        if (this.m) {
            if (this.o != null) {
                this.o.kb();
            }
        }
        if (this.p) {
            if (this.l != null) {
                if (this.q != null) {
                    this.l.G0(this.q, this.o, this.j, this.n, this.i);
                    return;
                }
            }
            if (this.i == null) { break; }
            this.i.W(false, null);
            return;
        }
        if (this.i != null) {
            boolean var1 = p0.booleanValue();
            this.i.W(var1, null);
        }
        return;
    }
}
