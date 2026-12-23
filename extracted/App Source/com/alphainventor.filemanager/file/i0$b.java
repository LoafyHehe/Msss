// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        g1 var3 = new g1(i.R0);
        this.b = var3;
        return;
    }

    private void s(SharedPreferences$Editor p0, int p1, String p2, String p3, String p4) {
        StringBuilder var1 = new StringBuilder("version_");
        StringBuilder var2 = var1.append(p1);
        String var3 = var1.toString();
        SharedPreferences$Editor var4 = p0.putInt(var3, 4);
        String var5 = d.c(p1, "username_");
        String var6 = this.b.e(p2, p3);
        SharedPreferences$Editor var7 = var4.putString(var5, var6);
        String var8 = d.c(p1, "password_");
        String var9 = this.b.e(p2, p4);
        SharedPreferences$Editor var10 = var7.putString(var8, var9);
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
        StringBuilder var16 = var15.append(p0);
        String var17 = var15.toString();
        SharedPreferences$Editor var18 = var14.remove(var17);
        boolean var19 = var18.commit();
        return;
    }

    public s i(int p0) {
        SharedPreferences var1 = this.a.getSharedPreferences("SMBPrefs", 0);
        int var2 = i.d("version_", p0, var1, 0);
        String var3 = d.q("name_", p0, var1, 0);
        String var4 = d.q("username_", p0, var1, "anonymous");
        String var5 = d.q("initialPath_", p0, var1, 0);
        long var6 = l.k("created_", p0, var1, 0L, r9);
        long var7 = l.k("sortindex_", p0, var1, 0L, r9);
        String var8 = d.q("host_", p0, var1, 0);
        if (var2 < 4) {
            // jump to target [offset 12]
        }
        int var12 = i0.n0(var2);
        String var13 = this.b.a(var12, var8, var4);
        s var14 = new s(i.R0, p0, var3, var13, var8, var5, var6, 0L, var7, var6);
        return var14;
    }

    public List j() {
        ArrayList var1 = new ArrayList();
        SharedPreferences var2 = this.a.getSharedPreferences("SMBPrefs", 0);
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
        SharedPreferences var1 = this.a.getSharedPreferences("SMBPrefs", 0);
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
        SharedPreferences var2 = this.a.getSharedPreferences("SMBPrefs", 0);
        int var3 = i.d("version_", p0, var2, 0);
        StringBuilder var4 = new StringBuilder("domain_");
        StringBuilder var5 = var4.append(p0);
        String var6 = var4.toString();
        String var7 = var2.getString(var6, "");
        var1.r(var7);
        String var9 = d.q("host_", p0, var2, "");
        String var10 = d.q("username_", p0, var2, "anonymous");
        String var11 = d.q("password_", p0, var2, "");
        int var12 = i0.n0(var3);
        if (var3 < 4) {
            // jump to target [offset 14]
        }
        String var16 = this.b.a(var12, var9, var10);
        String var17 = this.b.a(var12, var9, var11);
        String var18 = this.b.a(var12, var9, var11);
        boolean var19 = TextUtils.isEmpty(var11);
        if (var19 != null && var19 != 0) {
            // jump to target [offset 11]
        }
        boolean var23 = v.j(var11, var18);
        if (var23 != null && var23 != 0) {
            // jump to target [offset 3]
        }
        SharedPreferences$Editor var27 = var2.edit();
        this.s(var27, p0, var9, var16, var18);
        var27.apply();
        var1.s(var9);
        StringBuilder var31 = new StringBuilder("port_");
        StringBuilder var32 = var31.append(p0);
        String var33 = var31.toString();
        int var34 = var2.getInt(var33, 0);
        var1.z(var34);
        var1.D(var16);
        var1.y(var18);
        StringBuilder var38 = new StringBuilder("initialPath_");
        StringBuilder var39 = var38.append(p0);
        String var40 = var38.toString();
        String var41 = var2.getString(var40, 0);
        var1.v(var41);
        StringBuilder var43 = new StringBuilder("name_");
        StringBuilder var44 = var43.append(p0);
        String var45 = var43.toString();
        String var46 = var2.getString(var45, "");
        var1.q(var46);
        String var48 = d.c(p0, "protocol_");
        String var49 = var2.getString(var48, i0.n);
        var1.B(var49);
        return var1;
    }

    public void q(int p0, o p1, k p2, boolean p3) {
        if (p0 != -100) {
            // jump to target [offset 6]
        }
        int var4 = this.r();
        if (p3 == null || p3 == 0) {
            // jump to target [offset 21]
        }
        i0$b$a var8 = new i0$b$a(this, p2, var4, p1);
        i0$a var9 = new i0$a(this.a, p1, var8);
        o var10 = var9.i(new String[0]);
        return;
        this.t(new String[0], p1);
        p2.a(i.R0, new String[0]);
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
        if (p0 < var2) {
            // jump to target [offset 3]
        }
        SharedPreferences$Editor var6 = var1.edit();
        String var7 = p1.d();
        String var8 = p1.k();
        String var9 = p1.g();
        this.s(var6, p0, var7, var8, var9);
        String var11 = d.c(p0, "domain_");
        String var12 = p1.c();
        SharedPreferences$Editor var13 = var6.putString(var11, var12);
        String var14 = d.c(p0, "host_");
        String var15 = p1.d();
        SharedPreferences$Editor var16 = var13.putString(var14, var15);
        String var17 = d.c(p0, "initialPath_");
        String var18 = p1.f();
        SharedPreferences$Editor var19 = var16.putString(var17, var18);
        String var20 = d.c(p0, "protocol_");
        String var21 = p1.j();
        SharedPreferences$Editor var22 = var19.putString(var20, var21);
        String var23 = d.c(p0, "name_");
        String var24 = p1.b();
        SharedPreferences$Editor var25 = var22.putString(var23, var24);
        int var26 = p1.h();
        if (var26 <= 0) {
            // jump to target [offset 14]
        }
        String var30 = d.c(p0, "port_");
        int var31 = p1.h();
        SharedPreferences$Editor var32 = var6.putInt(var30, var31);
        StringBuilder var33 = new StringBuilder("port_");
        StringBuilder var34 = var33.append(p0);
        String var35 = var33.toString();
        SharedPreferences$Editor var36 = var6.remove(var35);
        if (1 == null || 1 == 0) {
            // jump to target [offset 36]
        }
        String var40 = d.c(p0, "created_");
        long var41 = System.currentTimeMillis();
        SharedPreferences$Editor var42 = var6.putLong(var40, var41, var8);
        StringBuilder var43 = new StringBuilder("sortindex_");
        StringBuilder var44 = var43.append(p0);
        String var45 = var43.toString();
        long var46 = System.currentTimeMillis();
        SharedPreferences$Editor var47 = var6.putLong(var45, var46, var8);
        if (1 == null || 1 == 0) {
            // jump to target [offset 7]
        }
        SharedPreferences$Editor var51 = var6.putInt("count", var45);
        boolean var52 = var6.commit();
        return;
    }
}
