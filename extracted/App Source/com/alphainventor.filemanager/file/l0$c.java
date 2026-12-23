// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        g1 var1 = new g1(i.S0);
        this.c = var1;
        return;
    }

    private void t(SharedPreferences$Editor p0, int p1, String p2, String p3, String p4) {
        StringBuilder var1 = new StringBuilder("version_");
        var1.append(p1);
        String var2 = var1.toString();
        SharedPreferences$Editor var3 = p0.putInt(var2, 4);
        String var4 = d.c(p1, "username_");
        String var5 = this.c.e(p2, p3);
        SharedPreferences$Editor var6 = var3.putString(var4, var5);
        String var7 = d.c(p1, "password_");
        String var8 = this.c.e(p2, p4);
        SharedPreferences$Editor var9 = var6.putString(var7, var8);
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
        var14.append(p0);
        String var15 = var14.toString();
        SharedPreferences$Editor var16 = var13.remove(var15);
        boolean var17 = var16.commit();
        return;
    }

    public s i(int p0) {
        SharedPreferences var1 = this.a.getSharedPreferences("WebDAVPrefs", 0);
        int var2 = i.d("version_", p0, var1, 0);
        String var3 = d.q("name_", p0, var1, null);
        String var4 = d.q("username_", p0, var1, "anonymous");
        long var5 = l.k("created_", p0, var1, 0L, r8);
        long var6 = l.k("sortindex_", p0, var1, 0L, r8);
        String var7 = d.q("host_", p0, var1, null);
        if (var2 >= 4) {
            int var8 = l0.n0(var2);
            String var9 = this.c.a(var8, var7, var4);
        }
        s var10 = new s(i.S0, p0, var3, var9, var7, null, var5, "host_", var6, r10);
        return var10;
    }

    public List j() {
        ArrayList var1 = new ArrayList();
        SharedPreferences var2 = this.a.getSharedPreferences("WebDAVPrefs", 0);
        int var3 = var2.getInt("count", 0);
        if (0 < var3) {
            String var4 = d.q("host_", 0, var2, null);
            if (var4 != null) {
                s var5 = this.i(0);
                boolean var6 = var1.add(var5);
            }
            continue;
        }
        return var1;
    }

    public void o(int p0, long p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("WebDAVPrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        StringBuilder var3 = new StringBuilder("sortindex_");
        var3.append(p0);
        String var4 = var3.toString();
        SharedPreferences$Editor var5 = var2.putLong(var4, p1, r6);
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
        if (var3 >= 4) {
            String var8 = this.c.a(var7, var4, var5);
            String var9 = this.c.a(var7, var4, var6);
        } else {
            String var10 = this.c.a(var7, var4, var6);
            boolean var11 = TextUtils.isEmpty(var6);
            if (!var11) {
                boolean var12 = v.j(var6, var10);
                if (!var12) {
                } else {
                }
            }
            SharedPreferences$Editor var13 = var2.edit();
            this.t(var13, p0, var4, var5, var10);
            var13.apply();
        }
        var1.s(var4);
        StringBuilder var14 = new StringBuilder("port_");
        var14.append(p0);
        String var15 = var14.toString();
        int var16 = var2.getInt(var15, 443);
        var1.z(var16);
        var1.D(var5);
        var1.y(var10);
        StringBuilder var17 = new StringBuilder("initialPath_");
        var17.append(p0);
        String var18 = var17.toString();
        String var19 = var2.getString(var18, null);
        var1.v(var19);
        StringBuilder var20 = new StringBuilder("encryption_");
        var20.append(p0);
        String var21 = var20.toString();
        int var22 = var2.getInt(var21, 1);
        if (var22 == 1) {
            var1.C(true);
        } else {
            var1.C(false);
        }
        StringBuilder var23 = new StringBuilder("ignorecert_");
        var23.append(p0);
        String var24 = var23.toString();
        boolean var25 = var2.getBoolean(var24, false);
        var1.u(var25);
        StringBuilder var26 = new StringBuilder("name_");
        var26.append(p0);
        String var27 = var26.toString();
        String var28 = var2.getString(var27, "");
        var1.q(var28);
        return var1;
    }

    public void q(int p0, o p1, k p2, boolean p3) {
        int var1 = this.r(p0);
        if (p3) {
            l0$c$a var2 = new l0$c$a(this, p2, var1, p1);
            l0$b var3 = new l0$b(this.a, p1, var2);
            this.b = var3;
            o var4 = var3.h(new Object[0]);
            return;
        }
        this.u(var1, p1);
        p2.a(i.S0, var1);
        return;
    }

    public int r(int p0) {
        if (p0 == -100) {
            int var1 = this.s();
        }
        return var1;
    }

    public int s() {
        SharedPreferences var1 = this.a.getSharedPreferences("WebDAVPrefs", 0);
        int var2 = var1.getInt("count", 0);
        return var2;
    }

    public void u(int p0, o p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("WebDAVPrefs", 0);
        int var2 = var1.getInt("count", 0);
        if (p0 >= var2) {
        }
        SharedPreferences$Editor var3 = var1.edit();
        String var4 = p1.d();
        String var5 = p1.k();
        String var6 = p1.g();
        this.t(var3, p0, var4, var5, var6);
        String var7 = d.c(p0, "host_");
        String var8 = p1.d();
        SharedPreferences$Editor var9 = var3.putString(var7, var8);
        String var10 = d.c(p0, "port_");
        int var11 = p1.h();
        SharedPreferences$Editor var12 = var9.putInt(var10, var11);
        String var13 = d.c(p0, "name_");
        String var14 = p1.b();
        SharedPreferences$Editor var15 = var12.putString(var13, var14);
        String var16 = d.c(p0, "initialPath_");
        String var17 = p1.f();
        SharedPreferences$Editor var18 = var15.putString(var16, var17);
        String var19 = d.c(p0, "encryption_");
        boolean var20 = p1.o();
        SharedPreferences$Editor var21 = var18.putInt(var19, var20);
        String var22 = d.c(p0, "ignorecert_");
        boolean var23 = p1.l();
        SharedPreferences$Editor var24 = var21.putBoolean(var22, var23);
        if (1 != 0) {
            String var25 = d.c(p0, "created_");
            long var26 = System.currentTimeMillis();
            SharedPreferences$Editor var27 = var3.putLong(var25, var26, var5);
            StringBuilder var28 = new StringBuilder("sortindex_");
            var28.append(p0);
            String var29 = var28.toString();
            long var30 = System.currentTimeMillis();
            SharedPreferences$Editor var31 = var3.putLong(var29, var30, var5);
        }
        if (1 != 0) {
            SharedPreferences$Editor var32 = var3.putInt("count", (var29 + p0));
        }
        boolean var33 = var3.commit();
        return;
    }
}
