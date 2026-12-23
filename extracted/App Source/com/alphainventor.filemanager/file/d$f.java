// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.d$f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.content.Context;
import ax.c7.k;
import ax.u6.s;
import com.alphainventor.filemanager.activity.a;
import java.util.List;

public class d$f extends j0 {

    Context a;

    public d$f(Context p0) {
        super();
        this.a = p0;
        return;
    }

    public void c(int p0) {
        SharedPreferences var1 = this.a.getSharedPreferences("BoxCloudPrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        SharedPreferences$Editor var3 = c.o("accountid_", p0, var2);
        SharedPreferences$Editor var4 = c.o("email_", p0, var3);
        SharedPreferences$Editor var5 = c.o("display_name_", p0, var4);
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
        SharedPreferences var1 = this.a.getSharedPreferences("BoxCloudPrefs", 0);
        String var2 = d.q("email_", p0, var1, 0);
        String var3 = d.c(p0, "location_name_");
        String var4 = i.a1.E(this.a);
        String var5 = var1.getString(var3, var4);
        long var6 = l.k("created_", p0, var1, 0L, r7);
        long var7 = l.k("sortindex_", p0, var1, 0L, r7);
        s var8 = new s(i.a1, p0, var5, var2, 0, 0, var6, var6, var7, r10, var2);
        return var8;
    }

    public List j() {
        ArrayList var1 = new ArrayList();
        SharedPreferences var2 = this.a.getSharedPreferences("BoxCloudPrefs", 0);
        int var3 = var2.getInt("count", 0);
        if (0 >= var3) {
            // jump to target [offset 21]
        }
        String var7 = d.q("email_", 0, var2, 0);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 9]
        }
        s var11 = this.i(0);
        boolean var12 = var1.add(var11);
        return var1;
    }

    public void l(int p0, String p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("BoxCloudPrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        StringBuilder var3 = new StringBuilder("location_name_");
        StringBuilder var4 = var3.append(p0);
        String var5 = var3.toString();
        SharedPreferences$Editor var6 = var2.putString(var5, p1);
        boolean var7 = var2.commit();
        return;
    }

    public void o(int p0, long p1) {
        SharedPreferences var1 = this.a.getSharedPreferences("BoxCloudPrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        StringBuilder var3 = new StringBuilder("sortindex_");
        StringBuilder var4 = var3.append(p0);
        String var5 = var3.toString();
        SharedPreferences$Editor var6 = var2.putLong(var5, p1, r6);
        var2.apply();
        return;
    }

    public void p(a p0, k p1) {
        p1.b(i.a1);
        d.p0(p0);
        BoxSession var3 = new BoxSession(p0, 0);
        d$f$a var4 = new d$f$a(this, p1);
        var3.R(var4);
        h var6 = var3.k(p0);
        return;
    }

    public int q(String p0) {
        SharedPreferences var1 = this.a.getSharedPreferences("BoxCloudPrefs", 0);
        int var2 = var1.getInt("count", 0);
        if (0 >= var2) {
            // jump to target [offset 55]
        }
        StringBuilder var6 = new StringBuilder("accountid_");
        StringBuilder var7 = var6.append(0);
        String var8 = var6.toString();
        boolean var9 = var1.contains(var8);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 32]
        }
        boolean var13 = TextUtils.isEmpty(p0);
        if (var13 != null && var13 != 0) {
            // jump to target [offset 26]
        }
        StringBuilder var17 = new StringBuilder("accountid_");
        StringBuilder var18 = var17.append(0);
        String var19 = var17.toString();
        String var20 = var1.getString(var19, 0);
        boolean var21 = p0.equals(var20);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return -1;
    }

    public int r() {
        SharedPreferences var1 = this.a.getSharedPreferences("BoxCloudPrefs", 0);
        int var2 = var1.getInt("count", 0);
        return var2;
    }

    public void s(int p0, BoxAuthentication$BoxAuthenticationInfo p1) {
        BoxUser var1 = p1.K();
        String var2 = var1.I();
        String var3 = var1.G();
        String var4 = var1.J();
        SharedPreferences var5 = this.a.getSharedPreferences("BoxCloudPrefs", 0);
        int var6 = var5.getInt("count", 0);
        if (p0 < var6) {
            // jump to target [offset 3]
        }
        SharedPreferences$Editor var10 = var5.edit();
        StringBuilder var11 = new StringBuilder("accountid_");
        StringBuilder var12 = var11.append(p0);
        String var13 = var11.toString();
        SharedPreferences$Editor var14 = var10.putString(var13, var3);
        StringBuilder var15 = new StringBuilder("display_name_");
        StringBuilder var16 = var15.append(p0);
        String var17 = var15.toString();
        SharedPreferences$Editor var18 = var14.putString(var17, var2);
        StringBuilder var19 = new StringBuilder("email_");
        StringBuilder var20 = var19.append(p0);
        String var21 = var19.toString();
        SharedPreferences$Editor var22 = var18.putString(var21, var4);
        String var23 = d.c(p0, "location_name_");
        String var24 = i.a1.E(this.a);
        SharedPreferences$Editor var25 = var22.putString(var23, var24);
        if (1 == null || 1 == 0) {
            // jump to target [offset 36]
        }
        String var29 = d.c(p0, "created_");
        long var30 = System.currentTimeMillis();
        SharedPreferences$Editor var31 = var10.putLong(var29, var30, var24);
        StringBuilder var32 = new StringBuilder("sortindex_");
        StringBuilder var33 = var32.append(p0);
        String var34 = var32.toString();
        long var35 = System.currentTimeMillis();
        SharedPreferences$Editor var36 = var10.putLong(var34, var35, var24);
        if (1 == null || 1 == 0) {
            // jump to target [offset 6]
        }
        SharedPreferences$Editor var40 = var10.putInt("count", p0);
        boolean var41 = var10.commit();
        return;
    }
}
