// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.OneDriveFileHelper$j (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import android.content.Context;
import ax.c7.k;
import ax.u6.s;
import ax.x6.g1;
import java.util.List;

public class OneDriveFileHelper$j extends j0 {

    private Context a;
    g1 b;

    public OneDriveFileHelper$j(Context p0) {
        super();
        this.a = p0;
        g1 var3 = new g1(i.X0);
        this.b = var3;
        return;
    }

    public void c(int p0) {
        SharedPreferences var1 = this.a.getSharedPreferences("OneDrivePrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        SharedPreferences$Editor var3 = c.o("version_", p0, var2);
        SharedPreferences$Editor var4 = c.o("refresh_token_", p0, var3);
        SharedPreferences$Editor var5 = c.o("display_name_", p0, var4);
        SharedPreferences$Editor var6 = c.o("location_name_", p0, var5);
        SharedPreferences$Editor var7 = c.o("created_", p0, var6);
        SharedPreferences$Editor var8 = c.o("sortindex_", p0, var7);
        StringBuilder var9 = new StringBuilder("email_");
        StringBuilder var10 = var9.append(p0);
        String var11 = var9.toString();
        SharedPreferences$Editor var12 = var8.remove(var11);
        boolean var13 = var12.commit();
        return;
    }

    public s i(int p0) {
        SharedPreferences var1 = this.a.getSharedPreferences("OneDrivePrefs", 0);
        String var2 = d.q("display_name_", p0, var1, 0);
        String var3 = OneDriveFileHelper.o0(var1, this.b, p0);
        boolean var4 = TextUtils.isEmpty(var3);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 4]
        }
        String var8 = d.c(p0, "location_name_");
        String var9 = i.X0.E(this.a);
        String var10 = var1.getString(var8, var9);
        long var11 = l.k("created_", p0, var1, 0L, r7);
        long var12 = l.k("sortindex_", p0, var1, 0L, r7);
        s var13 = new s(i.X0, p0, var10, var3, 0, 0, var11, var11, var12, r10, var3);
        return var13;
    }

    public List j() {
        ArrayList var1 = new ArrayList();
        SharedPreferences var2 = this.a.getSharedPreferences("OneDrivePrefs", 0);
        int var3 = var2.getInt("count", 0);
        if (0 >= var3) {
            // jump to target [offset 21]
        }
        String var7 = d.q("refresh_token_", 0, var2, 0);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 9]
        }
        s var11 = this.i(0);
        boolean var12 = var1.add(var11);
        return var1;
    }

    public void l(int p0, String p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("OneDrivePrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        StringBuilder var3 = new StringBuilder("location_name_");
        StringBuilder var4 = var3.append(p0);
        String var5 = var3.toString();
        SharedPreferences$Editor var6 = var2.putString(var5, p1);
        boolean var7 = var2.commit();
        return;
    }

    public void o(int p0, long p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("OneDrivePrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        StringBuilder var3 = new StringBuilder("sortindex_");
        StringBuilder var4 = var3.append(p0);
        String var5 = var3.toString();
        SharedPreferences$Editor var6 = var2.putLong(var5, p1, r6);
        var2.apply();
        return;
    }

    public void p(Activity p0, k p1) {
        p1.b(i.X0);
        OneDriveFileHelper.t0(this.a);
        OneDriveFileHelper$j$a var3 = new OneDriveFileHelper$j$a(this, p1);
        OneDriveFileHelper.v0(this.a, p0, 0, var3);
        return;
    }

    public int q() {
        SharedPreferences var1 = this.a.getSharedPreferences("OneDrivePrefs", 0);
        int var2 = var1.getInt("count", 0);
        return var2;
    }

    public void r(int p0, String p1, String p2, String p3) {
        SharedPreferences var1 = this.a.getSharedPreferences("OneDrivePrefs", 0);
        int var2 = var1.getInt("count", 0);
        if (p0 < var2) {
            // jump to target [offset 3]
        }
        SharedPreferences$Editor var6 = var1.edit();
        OneDriveFileHelper.w0(var6, this.b, p0, p1, p3);
        StringBuilder var8 = new StringBuilder("display_name_");
        StringBuilder var9 = var8.append(p0);
        String var10 = var8.toString();
        SharedPreferences$Editor var11 = var6.putString(var10, p2);
        String var12 = d.c(p0, "location_name_");
        String var13 = i.X0.E(this.a);
        SharedPreferences$Editor var14 = var11.putString(var12, var13);
        if (1 == null || 1 == 0) {
            // jump to target [offset 36]
        }
        String var18 = d.c(p0, "created_");
        long var19 = System.currentTimeMillis();
        SharedPreferences$Editor var20 = var6.putLong(var18, var19, var13);
        StringBuilder var21 = new StringBuilder("sortindex_");
        StringBuilder var22 = var21.append(p0);
        String var23 = var21.toString();
        long var24 = System.currentTimeMillis();
        SharedPreferences$Editor var25 = var6.putLong(var23, var24, var13);
        if (1 == null || 1 == 0) {
            // jump to target [offset 6]
        }
        SharedPreferences$Editor var29 = var6.putInt("count", p0);
        boolean var30 = var6.commit();
        return;
    }
}
