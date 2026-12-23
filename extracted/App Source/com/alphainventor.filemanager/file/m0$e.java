// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.m0$e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import android.content.Context;
import ax.c7.k;
import ax.u6.s;
import com.alphainventor.filemanager.activity.a;
import java.util.List;

public class m0$e extends j0 {

    Context a;

    public m0$e(Context p0) {
        super();
        this.a = p0;
        return;
    }

    private void s(Activity p0, k p1) {
        CookieSyncManager var1 = CookieSyncManager.createInstance(p0);
        m0$e$a var2 = new m0$e$a(this, p0, p1);
        v.Y(var2);
        return;
    }

    public void c(int p0) {
        SharedPreferences var1 = this.a.getSharedPreferences("YandexDiskPrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        SharedPreferences$Editor var3 = c.o("version_", p0, var2);
        SharedPreferences$Editor var4 = c.o("access_token_", p0, var3);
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
        SharedPreferences var1 = this.a.getSharedPreferences("YandexDiskPrefs", 0);
        g1 var2 = new g1(i.Y0);
        String var3 = m0.n0(var1, var2, p0);
        String var4 = d.c(p0, "location_name_");
        String var5 = i.Y0.E(this.a);
        String var6 = var1.getString(var4, var5);
        long var7 = l.k("created_", p0, var1, 0L, r8);
        long var8 = l.k("sortindex_", p0, var1, 0L, r8);
        s var9 = new s(i.Y0, p0, var6, var3, 0, 0, var7, r10, var8, r12, var3);
        return var9;
    }

    public List j() {
        ArrayList var1 = new ArrayList();
        SharedPreferences var2 = this.a.getSharedPreferences("YandexDiskPrefs", 0);
        int var3 = var2.getInt("count", 0);
        if (0 >= var3) {
            // jump to target [offset 21]
        }
        String var7 = d.q("access_token_", 0, var2, 0);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 9]
        }
        s var11 = this.i(0);
        boolean var12 = var1.add(var11);
        return var1;
    }

    public void l(int p0, String p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("YandexDiskPrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        StringBuilder var3 = new StringBuilder("location_name_");
        StringBuilder var4 = var3.append(p0);
        String var5 = var3.toString();
        SharedPreferences$Editor var6 = var2.putString(var5, p1);
        boolean var7 = var2.commit();
        return;
    }

    public void o(int p0, long p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("YandexDiskPrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        StringBuilder var3 = new StringBuilder("sortindex_");
        StringBuilder var4 = var3.append(p0);
        String var5 = var3.toString();
        SharedPreferences$Editor var6 = var2.putLong(var5, p1, r6);
        var2.apply();
        return;
    }

    public void p(a p0, k p1) {
        p1.b(i.Y0);
        this.s(p0, p1);
        return;
    }

    public int q() {
        SharedPreferences var1 = this.a.getSharedPreferences("YandexDiskPrefs", 0);
        int var2 = var1.getInt("count", 0);
        return var2;
    }

    public void r(int p0, String p1, String p2) {
        SharedPreferences var1 = this.a.getSharedPreferences("YandexDiskPrefs", 0);
        int var2 = var1.getInt("count", 0);
        if (p0 < var2) {
            // jump to target [offset 3]
        }
        g1 var6 = new g1(i.Y0);
        SharedPreferences$Editor var7 = var1.edit();
        a var8 = a.a();
        String var9 = var8.b(i.Y0);
        StringBuilder var10 = new StringBuilder("version_");
        StringBuilder var11 = var10.append(p0);
        String var12 = var10.toString();
        SharedPreferences$Editor var13 = var7.putInt(var12, 4);
        String var14 = d.c(p0, "access_token_");
        String var15 = var6.e(var9, p1);
        SharedPreferences$Editor var16 = var13.putString(var14, var15);
        String var17 = d.c(p0, "account_name_");
        String var18 = var6.e(var9, p2);
        SharedPreferences$Editor var19 = var16.putString(var17, var18);
        String var20 = d.c(p0, "location_name_");
        String var21 = i.Y0.E(this.a);
        SharedPreferences$Editor var22 = var19.putString(var20, var21);
        if (1 == null || 1 == 0) {
            // jump to target [offset 36]
        }
        String var26 = d.c(p0, "created_");
        long var27 = System.currentTimeMillis();
        SharedPreferences$Editor var28 = var7.putLong(var26, var27, var9);
        StringBuilder var29 = new StringBuilder("sortindex_");
        StringBuilder var30 = var29.append(p0);
        String var31 = var29.toString();
        long var32 = System.currentTimeMillis();
        SharedPreferences$Editor var33 = var7.putLong(var31, var32, var9);
        if (1 == null || 1 == 0) {
            // jump to target [offset 6]
        }
        SharedPreferences$Editor var37 = var7.putInt("count", p0);
        boolean var38 = var7.commit();
        return;
    }
}
