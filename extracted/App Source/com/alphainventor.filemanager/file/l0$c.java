// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.l0$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.content.Context;
import ax.c7.k;
import ax.u6.o;
import ax.u6.s;
import ax.x6.g1;
import ax.x6.k1;
import java.util.List;

public class l0$c extends k1 {

    Context a;
    l0$b b;
    g1 c;

    public l0$c(Context p0) {
        super();
        this.a = p0;
        g1 var3 = new g1(i.S0);
        this.c = var3;
        return;
    }

    private void t(SharedPreferences$Editor p0, int p1, String p2, String p3, String p4) {
        StringBuilder var1 = new StringBuilder("version_");
        StringBuilder var2 = var1.append(p1);
        String var3 = var1.toString();
        SharedPreferences$Editor var4 = p0.putInt(var3, 4);
        String var5 = d.c(p1, "username_");
        String var6 = this.c.e(p2, p3);
        SharedPreferences$Editor var7 = var4.putString(var5, var6);
        String var8 = d.c(p1, "password_");
        String var9 = this.c.e(p2, p4);
        SharedPreferences$Editor var10 = var7.putString(var8, var9);
        return;
    }

    public void c(int p0) {
        SharedPreferences var1 = this.a.getSharedPreferences("WebDAVPrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        SharedPreferences$Editor var3 = c.o("version_", p0, var2);
        SharedPreferences$Editor var4 = c.o("name_", p0, var3);
        SharedPreferences$Editor var5 = c.o("host_", p0, var4);
        SharedPreferences$Editor var6 = c.o("port_", p0, var5);
        SharedPreferences$Editor var7 = c.o("username_", p0, var6);
        SharedPreferences$Editor var8 = c.o("password_", p0, var7);
        SharedPreferences$Editor var9 = c.o("initialPath_", p0, var8);
        SharedPreferences$Editor var10 = c.o("encryption_", p0, var9);
        SharedPreferences$Editor var11 = c.o("ignorecert_", p0, var10);
        SharedPreferences$Editor var12 = c.o("created_", p0, var11);
        SharedPreferences$Editor var13 = c.o("sortindex_", p0, var12);
        StringBuilder var14 = new StringBuilder("expectcontinue_");
        StringBuilder var15 = var14.append(p0);
        String var16 = var14.toString();
        SharedPreferences$Editor var17 = var13.remove(var16);
        boolean var18 = var17.commit();
        return;
    }

    public s i(int p0) {
        SharedPreferences var1 = this.a.getSharedPreferences("WebDAVPrefs", 0);
        int var2 = i.d("version_", p0, var1, 0);
        String var3 = d.q("name_", p0, var1, 0);
        String var4 = d.q("username_", p0, var1, "anonymous");
        long var5 = l.k("created_", p0, var1, 0L, r8);
        long var6 = l.k("sortindex_", p0, var1, 0L, r8);
        String var7 = d.q("host_", p0, var1, 0);
        if (var2 < 4) {
            // jump to target [offset 12]
        }
        int var11 = l0.n0(var2);
        String var12 = this.c.a(var11, var7, var4);
        s var13 = new s(i.S0, p0, var3, var12, var7, 0, var5, "host_", var6, r10);
        return var13;
    }

    public List j() {
        ArrayList var1 = new ArrayList();
        SharedPreferences var2 = this.a.getSharedPreferences("WebDAVPrefs", 0);
        int var3 = var2.getInt("count", 0);
        if (0 >= var3) {
            // jump to target [offset 21]
        }
        String var7 = d.q("host_", 0, var2, 0);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 9]
        }
        s var11 = this.i(0);
        boolean var12 = var1.add(var11);
        return var1;
    }

    public void o(int p0, long p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("WebDAVPrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        StringBuilder var3 = new StringBuilder("sortindex_");
        StringBuilder var4 = var3.append(p0);
        String var5 = var3.toString();
        SharedPreferences$Editor var6 = var2.putLong(var5, p1, r6);
        var2.apply();
        return;
    }

    public o p(int p0) {
        o var1 = new o();
        SharedPreferences var2 = this.a.getSharedPreferences("WebDAVPrefs", 0);
        int var3 = i.d("version_", p0, var2, 0);
        String var4 = d.q("host_", p0, var2, "");
        String var5 = d.q("username_", p0, var2, "anonymous");
        String var6 = d.q("password_", p0, var2, "");
        int var7 = l0.n0(var3);
        if (var3 < 4) {
            // jump to target [offset 14]
        }
        String var11 = this.c.a(var7, var4, var5);
        String var12 = this.c.a(var7, var4, var6);
        String var13 = this.c.a(var7, var4, var6);
        boolean var14 = TextUtils.isEmpty(var6);
        if (var14 != null && var14 != 0) {
            // jump to target [offset 11]
        }
        boolean var18 = v.j(var6, var13);
        if (var18 != null && var18 != 0) {
            // jump to target [offset 3]
        }
        SharedPreferences$Editor var22 = var2.edit();
        this.t(var22, p0, var4, var11, var13);
        var22.apply();
        var1.s(var4);
        StringBuilder var26 = new StringBuilder("port_");
        StringBuilder var27 = var26.append(p0);
        String var28 = var26.toString();
        int var29 = var2.getInt(var28, 443);
        var1.z(var29);
        var1.D(var11);
        var1.y(var13);
        StringBuilder var33 = new StringBuilder("initialPath_");
        StringBuilder var34 = var33.append(p0);
        String var35 = var33.toString();
        String var36 = var2.getString(var35, 0);
        var1.v(var36);
        StringBuilder var38 = new StringBuilder("encryption_");
        StringBuilder var39 = var38.append(p0);
        String var40 = var38.toString();
        int var41 = var2.getInt(var40, 1);
        if (var41 != 1) {
            // jump to target [offset 6]
        }
        var1.C(1);
        var1.C(0);
        StringBuilder var47 = new StringBuilder("ignorecert_");
        StringBuilder var48 = var47.append(p0);
        String var49 = var47.toString();
        boolean var50 = var2.getBoolean(var49, 0);
        var1.u(var50);
        StringBuilder var52 = new StringBuilder("name_");
        StringBuilder var53 = var52.append(p0);
        String var54 = var52.toString();
        String var55 = var2.getString(var54, "");
        var1.q(var55);
        return var1;
    }

    public void q(int p0, o p1, k p2, boolean p3) {
        int var1 = this.r(p0);
        if (p3 == null || p3 == 0) {
            // jump to target [offset 23]
        }
        l0$c$a var5 = new l0$c$a(this, p2, var1, p1);
        l0$b var6 = new l0$b(this.a, p1, var5);
        this.b = var6;
        o var8 = var6.h(new Object[0]);
        return;
        this.u(new Object[0], p1);
        p2.a(i.S0, new Object[0]);
        return;
    }

    public int r(int p0) {
        if (p0 != -100) {
            // jump to target [offset 6]
        }
        int var4 = this.s();
        return var4;
    }

    public int s() {
        SharedPreferences var1 = this.a.getSharedPreferences("WebDAVPrefs", 0);
        int var2 = var1.getInt("count", 0);
        return var2;
    }

    public void u(int p0, o p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("WebDAVPrefs", 0);
        int var2 = var1.getInt("count", 0);
        if (p0 < var2) {
            // jump to target [offset 3]
        }
        SharedPreferences$Editor var6 = var1.edit();
        String var7 = p1.d();
        String var8 = p1.k();
        String var9 = p1.g();
        this.t(var6, p0, var7, var8, var9);
        String var11 = d.c(p0, "host_");
        String var12 = p1.d();
        SharedPreferences$Editor var13 = var6.putString(var11, var12);
        String var14 = d.c(p0, "port_");
        int var15 = p1.h();
        SharedPreferences$Editor var16 = var13.putInt(var14, var15);
        String var17 = d.c(p0, "name_");
        String var18 = p1.b();
        SharedPreferences$Editor var19 = var16.putString(var17, var18);
        String var20 = d.c(p0, "initialPath_");
        String var21 = p1.f();
        SharedPreferences$Editor var22 = var19.putString(var20, var21);
        String var23 = d.c(p0, "encryption_");
        boolean var24 = p1.o();
        SharedPreferences$Editor var25 = var22.putInt(var23, var24);
        String var26 = d.c(p0, "ignorecert_");
        boolean var27 = p1.l();
        SharedPreferences$Editor var28 = var25.putBoolean(var26, var27);
        if (1 == null || 1 == 0) {
            // jump to target [offset 36]
        }
        String var32 = d.c(p0, "created_");
        long var33 = System.currentTimeMillis();
        SharedPreferences$Editor var34 = var6.putLong(var32, var33, var8);
        StringBuilder var35 = new StringBuilder("sortindex_");
        StringBuilder var36 = var35.append(p0);
        String var37 = var35.toString();
        long var38 = System.currentTimeMillis();
        SharedPreferences$Editor var39 = var6.putLong(var37, var38, var8);
        if (1 == null || 1 == 0) {
            // jump to target [offset 7]
        }
        SharedPreferences$Editor var43 = var6.putInt("count", var37);
        boolean var44 = var6.commit();
        return;
    }
}
