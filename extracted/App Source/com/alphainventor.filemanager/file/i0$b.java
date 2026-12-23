// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.i0$b (classes.dex)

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

public class i0$b extends k1 {

    Context a;
    g1 b;

    public i0$b(Context p0) {
        super();
        this.a = p0;
        g1 var1 = new g1(i.R0);
        this.b = var1;
        return;
    }

    private void s(SharedPreferences$Editor p0, int p1, String p2, String p3, String p4) {
        StringBuilder var1 = new StringBuilder("version_");
        var1.append(p1);
        String var2 = var1.toString();
        SharedPreferences$Editor var3 = p0.putInt(var2, 4);
        String var4 = d.c(p1, "username_");
        String var5 = this.b.e(p2, p3);
        SharedPreferences$Editor var6 = var3.putString(var4, var5);
        String var7 = d.c(p1, "password_");
        String var8 = this.b.e(p2, p4);
        SharedPreferences$Editor var9 = var6.putString(var7, var8);
        return;
    }

    public void c(int p0) {
        SharedPreferences var1 = this.a.getSharedPreferences("SMBPrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        SharedPreferences$Editor var3 = c.o("version_", p0, var2);
        SharedPreferences$Editor var4 = c.o("name_", p0, var3);
        SharedPreferences$Editor var5 = c.o("domain_", p0, var4);
        SharedPreferences$Editor var6 = c.o("host_", p0, var5);
        SharedPreferences$Editor var7 = c.o("port_", p0, var6);
        SharedPreferences$Editor var8 = c.o("username_", p0, var7);
        SharedPreferences$Editor var9 = c.o("password_", p0, var8);
        SharedPreferences$Editor var10 = c.o("initialPath_", p0, var9);
        SharedPreferences$Editor var11 = c.o("created_", p0, var10);
        SharedPreferences$Editor var12 = c.o("sortindex_", p0, var11);
        SharedPreferences$Editor var13 = c.o("protocol_", p0, var12);
        SharedPreferences$Editor var14 = c.o("lastResolvedIp_", p0, var13);
        StringBuilder var15 = new StringBuilder("hostConcatDomain_");
        var15.append(p0);
        String var16 = var15.toString();
        SharedPreferences$Editor var17 = var14.remove(var16);
        boolean var18 = var17.commit();
        return;
    }

    public s i(int p0) {
        SharedPreferences var1 = this.a.getSharedPreferences("SMBPrefs", 0);
        int var2 = i.d("version_", p0, var1, 0);
        String var3 = d.q("name_", p0, var1, null);
        String var4 = d.q("username_", p0, var1, "anonymous");
        String var5 = d.q("initialPath_", p0, var1, null);
        long var6 = l.k("created_", p0, var1, 0L, r9);
        long var7 = l.k("sortindex_", p0, var1, 0L, r9);
        String var8 = d.q("host_", p0, var1, null);
        if (var2 >= 4) {
            int var9 = i0.n0(var2);
            String var10 = this.b.a(var9, var8, var4);
        }
        s var11 = new s(i.R0, p0, var3, var10, var8, var5, var6, 0L, var7, var6);
        return var11;
    }

    public List j() {
        ArrayList var1 = new ArrayList();
        SharedPreferences var2 = this.a.getSharedPreferences("SMBPrefs", 0);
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
        SharedPreferences var1 = this.a.getSharedPreferences("SMBPrefs", 0);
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
        SharedPreferences var2 = this.a.getSharedPreferences("SMBPrefs", 0);
        int var3 = i.d("version_", p0, var2, 0);
        StringBuilder var4 = new StringBuilder("domain_");
        var4.append(p0);
        String var5 = var4.toString();
        String var6 = var2.getString(var5, "");
        var1.r(var6);
        String var7 = d.q("host_", p0, var2, "");
        String var8 = d.q("username_", p0, var2, "anonymous");
        String var9 = d.q("password_", p0, var2, "");
        int var10 = i0.n0(var3);
        if (var3 >= 4) {
            String var11 = this.b.a(var10, var7, var8);
            String var12 = this.b.a(var10, var7, var9);
        } else {
            String var13 = this.b.a(var10, var7, var9);
            boolean var14 = TextUtils.isEmpty(var9);
            if (!var14) {
                boolean var15 = v.j(var9, var13);
                if (!var15) {
                } else {
                }
            }
            SharedPreferences$Editor var16 = var2.edit();
            this.s(var16, p0, var7, var8, var13);
            var16.apply();
        }
        var1.s(var7);
        StringBuilder var17 = new StringBuilder("port_");
        var17.append(p0);
        String var18 = var17.toString();
        int var19 = var2.getInt(var18, 0);
        var1.z(var19);
        var1.D(var8);
        var1.y(var13);
        StringBuilder var20 = new StringBuilder("initialPath_");
        var20.append(p0);
        String var21 = var20.toString();
        String var22 = var2.getString(var21, null);
        var1.v(var22);
        StringBuilder var23 = new StringBuilder("name_");
        var23.append(p0);
        String var24 = var23.toString();
        String var25 = var2.getString(var24, "");
        var1.q(var25);
        String var26 = d.c(p0, "protocol_");
        String var27 = var2.getString(var26, i0.n);
        var1.B(var27);
        return var1;
    }

    public void q(int p0, o p1, k p2, boolean p3) {
        if (p0 == -100) {
            int var1 = this.r();
        }
        if (p3) {
            i0$b$a var2 = new i0$b$a(this, p2, var1, p1);
            i0$a var3 = new i0$a(this.a, p1, var2);
            o var4 = var3.i(new String[0]);
            return;
        }
        this.t(var1, p1);
        p2.a(i.R0, var1);
        return;
    }

    public int r() {
        SharedPreferences var1 = this.a.getSharedPreferences("SMBPrefs", 0);
        int var2 = var1.getInt("count", 0);
        return var2;
    }

    public void t(int p0, o p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("SMBPrefs", 0);
        int var2 = var1.getInt("count", 0);
        if (p0 >= var2) {
        }
        SharedPreferences$Editor var3 = var1.edit();
        String var4 = p1.d();
        String var5 = p1.k();
        String var6 = p1.g();
        this.s(var3, p0, var4, var5, var6);
        String var7 = d.c(p0, "domain_");
        String var8 = p1.c();
        SharedPreferences$Editor var9 = var3.putString(var7, var8);
        String var10 = d.c(p0, "host_");
        String var11 = p1.d();
        SharedPreferences$Editor var12 = var9.putString(var10, var11);
        String var13 = d.c(p0, "initialPath_");
        String var14 = p1.f();
        SharedPreferences$Editor var15 = var12.putString(var13, var14);
        String var16 = d.c(p0, "protocol_");
        String var17 = p1.j();
        SharedPreferences$Editor var18 = var15.putString(var16, var17);
        String var19 = d.c(p0, "name_");
        String var20 = p1.b();
        SharedPreferences$Editor var21 = var18.putString(var19, var20);
        int var22 = p1.h();
        if (var22 > 0) {
            String var23 = d.c(p0, "port_");
            int var24 = p1.h();
            SharedPreferences$Editor var25 = var3.putInt(var23, var24);
        } else {
            StringBuilder var26 = new StringBuilder("port_");
            var26.append(p0);
            String var27 = var26.toString();
            SharedPreferences$Editor var28 = var3.remove(var27);
        }
        if (1 != 0) {
            String var29 = d.c(p0, "created_");
            long var30 = System.currentTimeMillis();
            SharedPreferences$Editor var31 = var3.putLong(var29, var30, var5);
            StringBuilder var32 = new StringBuilder("sortindex_");
            var32.append(p0);
            String var33 = var32.toString();
            long var34 = System.currentTimeMillis();
            SharedPreferences$Editor var35 = var3.putLong(var33, var34, var5);
        }
        if (1 != 0) {
            SharedPreferences$Editor var36 = var3.putInt("count", (var33 + p0));
        }
        boolean var37 = var3.commit();
        return;
    }
}
