// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        g1 var1 = new g1(i.Q0);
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
        var13.append(p0);
        String var14 = var13.toString();
        SharedPreferences$Editor var15 = var12.remove(var14);
        boolean var16 = var15.commit();
        SharedPreferences var17 = this.a.getSharedPreferences("SFTPKeyPrefs", 0);
        SharedPreferences$Editor var18 = var17.edit();
        StringBuilder var19 = new StringBuilder("privateKey_");
        var19.append(p0);
        String var20 = var19.toString();
        SharedPreferences$Editor var21 = var18.remove(var20);
        boolean var22 = var21.commit();
        return;
    }

    public s i(int p0) {
        SharedPreferences var1 = this.a.getSharedPreferences("SFTPPrefs", 0);
        int var2 = i.d("version_", p0, var1, 0);
        String var3 = d.q("name_", p0, var1, null);
        String var4 = d.q("username_", p0, var1, "anonymous");
        String var5 = d.q("initialPath_", p0, var1, null);
        long var6 = l.k("created_", p0, var1, 0L, r9);
        long var7 = l.k("sortindex_", p0, var1, 0L, r9);
        String var8 = d.q("host_", p0, var1, null);
        if (var2 >= 4) {
            int var9 = f0.u0(var2);
            String var10 = this.b.a(var9, var8, var4);
        }
        s var11 = new s(i.Q0, p0, var3, var10, var8, var5, var6, 0L, var7, var6);
        return var11;
    }

    public List j() {
        ArrayList var1 = new ArrayList();
        SharedPreferences var2 = this.a.getSharedPreferences("SFTPPrefs", 0);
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
        SharedPreferences var1 = this.a.getSharedPreferences("SFTPPrefs", 0);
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
        SharedPreferences var2 = this.a.getSharedPreferences("SFTPPrefs", 0);
        int var3 = i.d("version_", p0, var2, 0);
        String var4 = d.q("host_", p0, var2, "");
        String var5 = d.q("username_", p0, var2, "anonymous");
        String var6 = d.q("password_", p0, var2, "");
        int var7 = f0.u0(var3);
        if (var3 >= 4) {
            String var8 = this.b.a(var7, var4, var5);
            String var9 = this.b.a(var7, var4, var6);
        } else {
            String var10 = this.b.a(var7, var4, var6);
            boolean var11 = TextUtils.isEmpty(var6);
            if (!var11) {
                boolean var12 = var6.equals(var10);
                if (!var12) {
                } else {
                }
            }
            SharedPreferences$Editor var13 = var2.edit();
            this.s(var13, p0, var4, var5, var10);
            var13.apply();
        }
        var1.s(var4);
        StringBuilder var14 = new StringBuilder("port_");
        var14.append(p0);
        String var15 = var14.toString();
        int var16 = var2.getInt(var15, 22);
        var1.z(var16);
        var1.D(var5);
        var1.y(var10);
        StringBuilder var17 = new StringBuilder("initialPath_");
        var17.append(p0);
        String var18 = var17.toString();
        String var19 = var2.getString(var18, null);
        var1.v(var19);
        StringBuilder var20 = new StringBuilder("name_");
        var20.append(p0);
        String var21 = var20.toString();
        String var22 = var2.getString(var21, "");
        var1.q(var22);
        StringBuilder var23 = new StringBuilder("hostkey_");
        var23.append(p0);
        String var24 = var23.toString();
        String var25 = var2.getString(var24, null);
        var1.t(var25);
        SharedPreferences var26 = this.a.getSharedPreferences("SFTPKeyPrefs", 0);
        StringBuilder var27 = new StringBuilder("privateKey_");
        var27.append(p0);
        String var28 = var27.toString();
        String var29 = var26.getString(var28, null);
        var1.A(var29);
        return var1;
    }

    public void q(int p0, o p1, k p2, boolean p3) {
        this.u(p0, p1, p2, p3, null);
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
        if (p0 >= var2) {
        } else {
        }
        SharedPreferences$Editor var3 = var1.edit();
        String var4 = p1.d();
        String var5 = p1.k();
        String var6 = p1.g();
        this.s(var3, p0, var4, var5, var6);
        String var7 = d.c(p0, "host_");
        String var8 = p1.d();
        SharedPreferences$Editor var9 = var3.putString(var7, var8);
        String var10 = d.c(p0, "port_");
        int var11 = p1.h();
        SharedPreferences$Editor var12 = var9.putInt(var10, var11);
        String var13 = d.c(p0, "initialPath_");
        String var14 = p1.f();
        SharedPreferences$Editor var15 = var12.putString(var13, var14);
        String var16 = d.c(p0, "name_");
        String var17 = p1.b();
        SharedPreferences$Editor var18 = var15.putString(var16, var17);
        String var19 = p1.e();
        if (var19 != null) {
            String var20 = d.c(p0, "hostkey_");
            String var21 = p1.e();
            SharedPreferences$Editor var22 = var3.putString(var20, var21);
        }
        if (0 != 0) {
            String var23 = d.c(p0, "created_");
            long var24 = System.currentTimeMillis();
            SharedPreferences$Editor var25 = var3.putLong(var23, var24, var5);
            StringBuilder var26 = new StringBuilder("sortindex_");
            var26.append(p0);
            String var27 = var26.toString();
            long var28 = System.currentTimeMillis();
            SharedPreferences$Editor var29 = var3.putLong(var27, var28, var5);
        }
        if (0 != 0) {
            SharedPreferences$Editor var30 = var3.putInt("count", (var27 + p0));
        }
        boolean var31 = var3.commit();
        SharedPreferences var32 = this.a.getSharedPreferences("SFTPKeyPrefs", 0);
        SharedPreferences$Editor var33 = var32.edit();
        String var34 = d.c(p0, "privateKey_");
        String var35 = p1.i();
        SharedPreferences$Editor var36 = var33.putString(var34, var35);
        boolean var37 = var33.commit();
        return;
    }

    public void u(int p0, o p1, k p2, boolean p3, e$a p4) {
        if (p0 == -100) {
            int var1 = this.r();
        }
        if (p3) {
            f0$j$a var2 = new f0$j$a(this, p2, var1, p1);
            f0$d var3 = new f0$d(p1, var2, p4);
            o var4 = var3.h(new Object[0]);
            return;
        }
        this.t(var1, p1);
        p2.a(i.Q0, var1);
        return;
    }

    public void v(int p0, String p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("SFTPPrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        StringBuilder var3 = new StringBuilder("hostkey_");
        var3.append(p0);
        String var4 = var3.toString();
        SharedPreferences$Editor var5 = var2.putString(var4, p1);
        boolean var6 = var5.commit();
        return;
    }
}
