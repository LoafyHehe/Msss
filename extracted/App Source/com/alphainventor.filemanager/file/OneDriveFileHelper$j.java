// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        g1 var1 = new g1(i.X0);
        this.b = var1;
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
        var9.append(p0);
        String var10 = var9.toString();
        SharedPreferences$Editor var11 = var8.remove(var10);
        boolean var12 = var11.commit();
        return;
    }

    public s i(int p0) {
        SharedPreferences var1 = this.a.getSharedPreferences("OneDrivePrefs", 0);
        String var2 = d.q("display_name_", p0, var1, null);
        String var3 = OneDriveFileHelper.o0(var1, this.b, p0);
        boolean var4 = TextUtils.isEmpty(var3);
        if (var4) {
        } else {
        }
        String var5 = d.c(p0, "location_name_");
        String var6 = i.X0.E(this.a);
        String var7 = var1.getString(var5, var6);
        long var8 = l.k("created_", p0, var1, 0L, r7);
        long var9 = l.k("sortindex_", p0, var1, 0L, r7);
        s var10 = new s(i.X0, p0, var7, var3, null, null, var8, var8, var9, r10, var3);
        return var10;
    }

    public List j() {
        ArrayList var1 = new ArrayList();
        SharedPreferences var2 = this.a.getSharedPreferences("OneDrivePrefs", 0);
        int var3 = var2.getInt("count", 0);
        if (0 < var3) {
            String var4 = d.q("refresh_token_", 0, var2, null);
            if (var4 != null) {
                s var5 = this.i(0);
                boolean var6 = var1.add(var5);
            }
            continue;
        }
        return var1;
    }

    public void l(int p0, String p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("OneDrivePrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        StringBuilder var3 = new StringBuilder("location_name_");
        var3.append(p0);
        String var4 = var3.toString();
        SharedPreferences$Editor var5 = var2.putString(var4, p1);
        boolean var6 = var2.commit();
        return;
    }

    public void o(int p0, long p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("OneDrivePrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        StringBuilder var3 = new StringBuilder("sortindex_");
        var3.append(p0);
        String var4 = var3.toString();
        SharedPreferences$Editor var5 = var2.putLong(var4, p1, r6);
        var2.apply();
        return;
    }

    public void p(Activity p0, k p1) {
        p1.b(i.X0);
        OneDriveFileHelper.t0(this.a);
        OneDriveFileHelper$j$a var1 = new OneDriveFileHelper$j$a(this, p1);
        OneDriveFileHelper.v0(this.a, p0, null, var1);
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
        if (p0 >= var2) {
        }
        SharedPreferences$Editor var3 = var1.edit();
        OneDriveFileHelper.w0(var3, this.b, p0, p1, p3);
        StringBuilder var4 = new StringBuilder("display_name_");
        var4.append(p0);
        String var5 = var4.toString();
        SharedPreferences$Editor var6 = var3.putString(var5, p2);
        String var7 = d.c(p0, "location_name_");
        String var8 = i.X0.E(this.a);
        SharedPreferences$Editor var9 = var6.putString(var7, var8);
        if (1 != 0) {
            String var10 = d.c(p0, "created_");
            long var11 = System.currentTimeMillis();
            SharedPreferences$Editor var12 = var3.putLong(var10, var11, var8);
            StringBuilder var13 = new StringBuilder("sortindex_");
            var13.append(p0);
            String var14 = var13.toString();
            long var15 = System.currentTimeMillis();
            SharedPreferences$Editor var16 = var3.putLong(var14, var15, var8);
        }
        if (1 != 0) {
            SharedPreferences$Editor var17 = var3.putInt("count", (p0 + 1));
        }
        boolean var18 = var3.commit();
        return;
    }
}
