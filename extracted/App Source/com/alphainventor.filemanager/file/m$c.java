// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.m$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.content.Context;
import android.content.Intent;
import ax.c7.k;
import ax.u6.s;
import java.util.List;

public class m$c extends j0 {

    Context a;

    public m$c(Context p0) {
        super();
        this.a = p0;
        return;
    }

    public void c(int p0) {
        SharedPreferences var1 = this.a.getSharedPreferences("GoogleDrivePrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        SharedPreferences$Editor var3 = c.o("version_", p0, var2);
        SharedPreferences$Editor var4 = c.o("display_name_", p0, var3);
        SharedPreferences$Editor var5 = c.o("account_name_", p0, var4);
        SharedPreferences$Editor var6 = c.o("location_name_", p0, var5);
        SharedPreferences$Editor var7 = c.o("created_", p0, var6);
        StringBuilder var8 = new StringBuilder("sortindex_");
        StringBuilder var9 = var8.append(p0);
        String var10 = var8.toString();
        SharedPreferences$Editor var11 = var7.remove(var10);
        boolean var12 = var11.commit();
        return;
    }

    public s i(int p0) {
        g1 var1 = new g1(i.W0);
        SharedPreferences var2 = this.a.getSharedPreferences("GoogleDrivePrefs", 0);
        String var3 = m.s0(var2, var1, p0, "account_name_");
        String var4 = d.c(p0, "location_name_");
        String var5 = i.W0.E(this.a);
        String var6 = var2.getString(var4, var5);
        long var7 = l.k("created_", p0, var2, 0L, r7);
        long var8 = l.k("sortindex_", p0, var2, 0L, r7);
        s var9 = new s(i.W0, p0, var6, var3, 0, 0, var7, r9, var8, r11, var3);
        return var9;
    }

    public List j() {
        ArrayList var1 = new ArrayList();
        SharedPreferences var2 = this.a.getSharedPreferences("GoogleDrivePrefs", 0);
        int var3 = var2.getInt("count", 0);
        if (0 >= var3) {
            // jump to target [offset 21]
        }
        String var7 = d.q("account_name_", 0, var2, 0);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 9]
        }
        s var11 = this.i(0);
        boolean var12 = var1.add(var11);
        return var1;
    }

    public void l(int p0, String p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("GoogleDrivePrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        StringBuilder var3 = new StringBuilder("location_name_");
        StringBuilder var4 = var3.append(p0);
        String var5 = var3.toString();
        SharedPreferences$Editor var6 = var2.putString(var5, p1);
        boolean var7 = var2.commit();
        return;
    }

    public void o(int p0, long p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("GoogleDrivePrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        StringBuilder var3 = new StringBuilder("sortindex_");
        StringBuilder var4 = var3.append(p0);
        String var5 = var3.toString();
        SharedPreferences$Editor var6 = var2.putLong(var5, p1, r6);
        var2.apply();
        return;
    }

    public void p(String p0, k p1) {
        p1.b(i.W0);
        int var2 = this.r();
        int var3 = this.q(p0);
        if (var3 < 0) {
            // jump to target [offset 3]
        }
        this.t(var3, p0);
        p1.a(i.W0, var3);
        return;
    }

    public int q(String p0) {
        SharedPreferences var1 = this.a.getSharedPreferences("GoogleDrivePrefs", 0);
        int var2 = var1.getInt("count", 0);
        g1 var3 = new g1(i.W0);
        if (0 >= var2) {
            // jump to target [offset 18]
        }
        String var7 = m.s0(var1, var3, 0, "account_name_");
        boolean var8 = p0.equals(var7);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return -1;
    }

    public int r() {
        SharedPreferences var1 = this.a.getSharedPreferences("GoogleDrivePrefs", 0);
        int var2 = var1.getInt("count", 0);
        return var2;
    }

    public Intent s(String p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 18]
        }
        Account var4 = new Account(p0, "com.google");
        Intent var5 = a.a(var4, var4);
        return var5;
        ArrayList var7 = new ArrayList();
        boolean var8 = var7.add("https://www.googleapis.com/auth/drive");
        a var9 = a.e(this.a, var7);
        Intent var10 = var9.c();
        return var10;
    }

    public void t(int p0, String p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("GoogleDrivePrefs", 0);
        int var2 = var1.getInt("count", 0);
        if (p0 < var2) {
            // jump to target [offset 4]
        }
        SharedPreferences$Editor var6 = var1.edit();
        g1 var7 = new g1(i.W0);
        String var8 = m.t0(var7, p1);
        boolean var9 = p1.equals(var8);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 51]
        }
        StringBuilder var13 = new StringBuilder("version_");
        StringBuilder var14 = var13.append(p0);
        String var15 = var13.toString();
        SharedPreferences$Editor var16 = var6.putInt(var15, 4);
        StringBuilder var17 = new StringBuilder("account_name_");
        StringBuilder var18 = var17.append(p0);
        String var19 = var17.toString();
        SharedPreferences$Editor var20 = var16.putString(var19, var8);
        StringBuilder var21 = new StringBuilder("display_name_");
        StringBuilder var22 = var21.append(p0);
        String var23 = var21.toString();
        SharedPreferences$Editor var24 = var20.remove(var23);
        StringBuilder var25 = new StringBuilder("version_");
        StringBuilder var26 = var25.append(p0);
        String var27 = var25.toString();
        SharedPreferences$Editor var28 = var6.putInt(var27, var23);
        StringBuilder var29 = new StringBuilder("account_name_");
        StringBuilder var30 = var29.append(p0);
        String var31 = var29.toString();
        SharedPreferences$Editor var32 = var28.putString(var31, var20);
        StringBuilder var33 = new StringBuilder("display_name_");
        StringBuilder var34 = var33.append(p0);
        String var35 = var33.toString();
        SharedPreferences$Editor var36 = var32.remove(var35);
        String var37 = d.c(p0, "location_name_");
        String var38 = i.W0.E(this.a);
        SharedPreferences$Editor var39 = var6.putString(var37, var38);
        if (0 == null || 0 == 0) {
            // jump to target [offset 36]
        }
        String var43 = d.c(p0, "created_");
        long var44 = System.currentTimeMillis();
        SharedPreferences$Editor var45 = var6.putLong(var43, var44, i.W0);
        StringBuilder var46 = new StringBuilder("sortindex_");
        StringBuilder var47 = var46.append(p0);
        String var48 = var46.toString();
        long var49 = System.currentTimeMillis();
        SharedPreferences$Editor var50 = var6.putLong(var48, var49, i.W0);
        if (0 == null || 0 == 0) {
            // jump to target [offset 6]
        }
        SharedPreferences$Editor var54 = var6.putInt("count", p0);
        boolean var55 = var6.commit();
        return;
    }
}
