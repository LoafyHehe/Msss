// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        var8.append(p0);
        String var9 = var8.toString();
        SharedPreferences$Editor var10 = var7.remove(var9);
        boolean var11 = var10.commit();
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
        s var9 = new s(i.W0, p0, var6, var3, null, null, var7, r9, var8, r11, var3);
        return var9;
    }

    public List j() {
        ArrayList var1 = new ArrayList();
        SharedPreferences var2 = this.a.getSharedPreferences("GoogleDrivePrefs", 0);
        int var3 = var2.getInt("count", 0);
        if (0 < var3) {
            String var4 = d.q("account_name_", 0, var2, null);
            if (var4 != null) {
                s var5 = this.i(0);
                boolean var6 = var1.add(var5);
            }
            continue;
        }
        return var1;
    }

    public void l(int p0, String p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("GoogleDrivePrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        StringBuilder var3 = new StringBuilder("location_name_");
        var3.append(p0);
        String var4 = var3.toString();
        SharedPreferences$Editor var5 = var2.putString(var4, p1);
        boolean var6 = var2.commit();
        return;
    }

    public void o(int p0, long p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("GoogleDrivePrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        StringBuilder var3 = new StringBuilder("sortindex_");
        var3.append(p0);
        String var4 = var3.toString();
        SharedPreferences$Editor var5 = var2.putLong(var4, p1, r6);
        var2.apply();
        return;
    }

    public void p(String p0, k p1) {
        p1.b(i.W0);
        int var1 = this.r();
        int var2 = this.q(p0);
        if (var2 >= 0) {
        }
        this.t(var2, p0);
        p1.a(i.W0, var2);
        return;
    }

    public int q(String p0) {
        SharedPreferences var1 = this.a.getSharedPreferences("GoogleDrivePrefs", 0);
        int var2 = var1.getInt("count", 0);
        g1 var3 = new g1(i.W0);
        if (0 < var2) {
            String var4 = m.s0(var1, var3, 0, "account_name_");
            boolean var5 = p0.equals(var4);
            if (var5) {
                return 0;
            }
            continue;
        }
        return -1;
    }

    public int r() {
        SharedPreferences var1 = this.a.getSharedPreferences("GoogleDrivePrefs", 0);
        int var2 = var1.getInt("count", 0);
        return var2;
    }

    public Intent s(String p0) {
        if (p0 != null) {
            Account var1 = new Account(p0, "com.google");
            Intent var2 = a.a(var1, var1);
            return var2;
        }
        ArrayList var3 = new ArrayList();
        boolean var4 = var3.add("https://www.googleapis.com/auth/drive");
        a var5 = a.e(this.a, var3);
        Intent var6 = var5.c();
        return var6;
    }

    public void t(int p0, String p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("GoogleDrivePrefs", 0);
        int var2 = var1.getInt("count", 0);
        if (p0 >= var2) {
        } else {
        }
        SharedPreferences$Editor var3 = var1.edit();
        g1 var4 = new g1(i.W0);
        String var5 = m.t0(var4, p1);
        boolean var6 = p1.equals(var5);
        if (!var6) {
            StringBuilder var7 = new StringBuilder("version_");
            var7.append(p0);
            String var8 = var7.toString();
            SharedPreferences$Editor var9 = var3.putInt(var8, 4);
            StringBuilder var10 = new StringBuilder("account_name_");
            var10.append(p0);
            String var11 = var10.toString();
            SharedPreferences$Editor var12 = var9.putString(var11, var5);
            StringBuilder var13 = new StringBuilder("display_name_");
            var13.append(p0);
            String var14 = var13.toString();
            SharedPreferences$Editor var15 = var12.remove(var14);
        } else {
            StringBuilder var16 = new StringBuilder("version_");
            var16.append(p0);
            String var17 = var16.toString();
            SharedPreferences$Editor var18 = var3.putInt(var17, 0);
            StringBuilder var19 = new StringBuilder("account_name_");
            var19.append(p0);
            String var20 = var19.toString();
            SharedPreferences$Editor var21 = var18.putString(var20, p1);
            StringBuilder var22 = new StringBuilder("display_name_");
            var22.append(p0);
            String var23 = var22.toString();
            SharedPreferences$Editor var24 = var21.remove(var23);
        }
        String var25 = d.c(p0, "location_name_");
        String var26 = i.W0.E(this.a);
        SharedPreferences$Editor var27 = var3.putString(var25, var26);
        if (0 != 0) {
            String var28 = d.c(p0, "created_");
            long var29 = System.currentTimeMillis();
            SharedPreferences$Editor var30 = var3.putLong(var28, var29, i.W0);
            StringBuilder var31 = new StringBuilder("sortindex_");
            var31.append(p0);
            String var32 = var31.toString();
            long var33 = System.currentTimeMillis();
            SharedPreferences$Editor var34 = var3.putLong(var32, var33, i.W0);
        }
        if (0 != 0) {
            SharedPreferences$Editor var35 = var3.putInt("count", (p0 + 1));
        }
        boolean var36 = var3.commit();
        return;
    }
}
