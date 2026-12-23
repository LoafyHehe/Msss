// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.f0$j (classes.dex)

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

public class f0$j extends k1 {

    Context a;
    g1 b;

    public f0$j(Context p0) {
        super();
        this.a = p0;
        g1 var3 = new g1(i.Q0);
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
        SharedPreferences var1 = this.a.getSharedPreferences("SFTPPrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        SharedPreferences$Editor var3 = c.o("version_", p0, var2);
        SharedPreferences$Editor var4 = c.o("name_", p0, var3);
        SharedPreferences$Editor var5 = c.o("host_", p0, var4);
        SharedPreferences$Editor var6 = c.o("port_", p0, var5);
        SharedPreferences$Editor var7 = c.o("username_", p0, var6);
        SharedPreferences$Editor var8 = c.o("password_", p0, var7);
        SharedPreferences$Editor var9 = c.o("initialPath_", p0, var8);
        SharedPreferences$Editor var10 = c.o("name_", p0, var9);
        SharedPreferences$Editor var11 = c.o("hostkey_", p0, var10);
        SharedPreferences$Editor var12 = c.o("created_", p0, var11);
        StringBuilder var13 = new StringBuilder("sortindex_");
        StringBuilder var14 = var13.append(p0);
        String var15 = var13.toString();
        SharedPreferences$Editor var16 = var12.remove(var15);
        boolean var17 = var16.commit();
        SharedPreferences var18 = this.a.getSharedPreferences("SFTPKeyPrefs", 0);
        SharedPreferences$Editor var19 = var18.edit();
        StringBuilder var20 = new StringBuilder("privateKey_");
        StringBuilder var21 = var20.append(p0);
        String var22 = var20.toString();
        SharedPreferences$Editor var23 = var19.remove(var22);
        boolean var24 = var23.commit();
        return;
    }

    public s i(int p0) {
        SharedPreferences var1 = this.a.getSharedPreferences("SFTPPrefs", 0);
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
        int var12 = f0.u0(var2);
        String var13 = this.b.a(var12, var8, var4);
        s var14 = new s(i.Q0, p0, var3, var13, var8, var5, var6, 0L, var7, var6);
        return var14;
    }

    public List j() {
        ArrayList var1 = new ArrayList();
        SharedPreferences var2 = this.a.getSharedPreferences("SFTPPrefs", 0);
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
        SharedPreferences var1 = this.a.getSharedPreferences("SFTPPrefs", 0);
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
        SharedPreferences var2 = this.a.getSharedPreferences("SFTPPrefs", 0);
        int var3 = i.d("version_", p0, var2, 0);
        String var4 = d.q("host_", p0, var2, "");
        String var5 = d.q("username_", p0, var2, "anonymous");
        String var6 = d.q("password_", p0, var2, "");
        int var7 = f0.u0(var3);
        if (var3 < 4) {
            // jump to target [offset 14]
        }
        String var11 = this.b.a(var7, var4, var5);
        String var12 = this.b.a(var7, var4, var6);
        String var13 = this.b.a(var7, var4, var6);
        boolean var14 = TextUtils.isEmpty(var6);
        if (var14 != null && var14 != 0) {
            // jump to target [offset 11]
        }
        boolean var18 = var6.equals(var13);
        if (var18 != null && var18 != 0) {
            // jump to target [offset 3]
        }
        SharedPreferences$Editor var22 = var2.edit();
        this.s(var22, p0, var4, var11, var13);
        var22.apply();
        var1.s(var4);
        StringBuilder var26 = new StringBuilder("port_");
        StringBuilder var27 = var26.append(p0);
        String var28 = var26.toString();
        int var29 = var2.getInt(var28, 22);
        var1.z(var29);
        var1.D(var11);
        var1.y(var13);
        StringBuilder var33 = new StringBuilder("initialPath_");
        StringBuilder var34 = var33.append(p0);
        String var35 = var33.toString();
        String var36 = var2.getString(var35, 0);
        var1.v(var36);
        StringBuilder var38 = new StringBuilder("name_");
        StringBuilder var39 = var38.append(p0);
        String var40 = var38.toString();
        String var41 = var2.getString(var40, "");
        var1.q(var41);
        StringBuilder var43 = new StringBuilder("hostkey_");
        StringBuilder var44 = var43.append(p0);
        String var45 = var43.toString();
        String var46 = var2.getString(var45, 0);
        var1.t(var46);
        SharedPreferences var48 = this.a.getSharedPreferences("SFTPKeyPrefs", 0);
        StringBuilder var49 = new StringBuilder("privateKey_");
        StringBuilder var50 = var49.append(p0);
        String var51 = var49.toString();
        String var52 = var48.getString(var51, 0);
        var1.A(var52);
        return var1;
    }

    public void q(int p0, o p1, k p2, boolean p3) {
        this.u(p0, p1, p2, p3, 0);
        return;
    }

    public int r() {
        SharedPreferences var1 = this.a.getSharedPreferences("SFTPPrefs", 0);
        int var2 = var1.getInt("count", 0);
        return var2;
    }

    public void t(int p0, o p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("SFTPPrefs", 0);
        int var2 = var1.getInt("count", 0);
        if (p0 < var2) {
            // jump to target [offset 4]
        }
        SharedPreferences$Editor var6 = var1.edit();
        String var7 = p1.d();
        String var8 = p1.k();
        String var9 = p1.g();
        this.s(var6, p0, var7, var8, var9);
        String var11 = d.c(p0, "host_");
        String var12 = p1.d();
        SharedPreferences$Editor var13 = var6.putString(var11, var12);
        String var14 = d.c(p0, "port_");
        int var15 = p1.h();
        SharedPreferences$Editor var16 = var13.putInt(var14, var15);
        String var17 = d.c(p0, "initialPath_");
        String var18 = p1.f();
        SharedPreferences$Editor var19 = var16.putString(var17, var18);
        String var20 = d.c(p0, "name_");
        String var21 = p1.b();
        SharedPreferences$Editor var22 = var19.putString(var20, var21);
        String var23 = p1.e();
        if (var23 == null || var23 == 0) {
            // jump to target [offset 15]
        }
        String var27 = d.c(p0, "hostkey_");
        String var28 = p1.e();
        SharedPreferences$Editor var29 = var6.putString(var27, var28);
        if (0 == null || 0 == 0) {
            // jump to target [offset 36]
        }
        String var33 = d.c(p0, "created_");
        long var34 = System.currentTimeMillis();
        SharedPreferences$Editor var35 = var6.putLong(var33, var34, var8);
        StringBuilder var36 = new StringBuilder("sortindex_");
        StringBuilder var37 = var36.append(p0);
        String var38 = var36.toString();
        long var39 = System.currentTimeMillis();
        SharedPreferences$Editor var40 = var6.putLong(var38, var39, var8);
        if (0 == null || 0 == 0) {
            // jump to target [offset 7]
        }
        SharedPreferences$Editor var44 = var6.putInt("count", var38);
        boolean var45 = var6.commit();
        SharedPreferences var46 = this.a.getSharedPreferences("SFTPKeyPrefs", 0);
        SharedPreferences$Editor var47 = var46.edit();
        String var48 = d.c(p0, "privateKey_");
        String var49 = p1.i();
        SharedPreferences$Editor var50 = var47.putString(var48, var49);
        boolean var51 = var47.commit();
        return;
    }

    public void u(int p0, o p1, k p2, boolean p3, e$a p4) {
        if (p0 != -100) {
            // jump to target [offset 6]
        }
        int var4 = this.r();
        if (p3 == null || p3 == 0) {
            // jump to target [offset 19]
        }
        f0$j$a var8 = new f0$j$a(this, p2, var4, p1);
        f0$d var9 = new f0$d(p1, var8, p4);
        o var10 = var9.h(new Object[0]);
        return;
        this.t(new Object[0], p1);
        p2.a(i.Q0, new Object[0]);
        return;
    }

    public void v(int p0, String p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("SFTPPrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        StringBuilder var3 = new StringBuilder("hostkey_");
        StringBuilder var4 = var3.append(p0);
        String var5 = var3.toString();
        SharedPreferences$Editor var6 = var2.putString(var5, p1);
        boolean var7 = var6.commit();
        return;
    }
}
