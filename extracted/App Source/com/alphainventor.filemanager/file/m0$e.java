// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        var8.append(p0);
        String var9 = var8.toString();
        SharedPreferences$Editor var10 = var7.remove(var9);
        boolean var11 = var10.commit();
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
        s var9 = new s(i.Y0, p0, var6, var3, null, null, var7, r10, var8, r12, var3);
        return var9;
    }

    public List j() {
        ArrayList var1 = new ArrayList();
        SharedPreferences var2 = this.a.getSharedPreferences("YandexDiskPrefs", 0);
        int var3 = var2.getInt("count", 0);
        if (0 < var3) {
            String var4 = d.q("access_token_", 0, var2, null);
            if (var4 != null) {
                s var5 = this.i(0);
                boolean var6 = var1.add(var5);
            }
            continue;
        }
        return var1;
    }

    public void l(int p0, String p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("YandexDiskPrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        StringBuilder var3 = new StringBuilder("location_name_");
        var3.append(p0);
        String var4 = var3.toString();
        SharedPreferences$Editor var5 = var2.putString(var4, p1);
        boolean var6 = var2.commit();
        return;
    }

    public void o(int p0, long p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("YandexDiskPrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        StringBuilder var3 = new StringBuilder("sortindex_");
        var3.append(p0);
        String var4 = var3.toString();
        SharedPreferences$Editor var5 = var2.putLong(var4, p1, r6);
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
        if (p0 >= var2) {
        }
        g1 var3 = new g1(i.Y0);
        SharedPreferences$Editor var4 = var1.edit();
        a var5 = a.a();
        String var6 = var5.b(i.Y0);
        StringBuilder var7 = new StringBuilder("version_");
        var7.append(p0);
        String var8 = var7.toString();
        SharedPreferences$Editor var9 = var4.putInt(var8, 4);
        String var10 = d.c(p0, "access_token_");
        String var11 = var3.e(var6, p1);
        SharedPreferences$Editor var12 = var9.putString(var10, var11);
        String var13 = d.c(p0, "account_name_");
        String var14 = var3.e(var6, p2);
        SharedPreferences$Editor var15 = var12.putString(var13, var14);
        String var16 = d.c(p0, "location_name_");
        String var17 = i.Y0.E(this.a);
        SharedPreferences$Editor var18 = var15.putString(var16, var17);
        if (1 != 0) {
            String var19 = d.c(p0, "created_");
            long var20 = System.currentTimeMillis();
            SharedPreferences$Editor var21 = var4.putLong(var19, var20, var6);
            StringBuilder var22 = new StringBuilder("sortindex_");
            var22.append(p0);
            String var23 = var22.toString();
            long var24 = System.currentTimeMillis();
            SharedPreferences$Editor var25 = var4.putLong(var23, var24, var6);
        }
        if (1 != 0) {
            SharedPreferences$Editor var26 = var4.putInt("count", (p0 + 1));
        }
        boolean var27 = var4.commit();
        return;
    }
}
